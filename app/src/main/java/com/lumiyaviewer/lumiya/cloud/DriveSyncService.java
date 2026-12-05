package com.lumiyaviewer.lumiya.cloud;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.drive.Drive;
import com.google.common.base.Strings;
import com.google.common.collect.UnmodifiableIterator;
import com.lumiyaviewer.lumiya.cloud.common.CloudSyncMessenger;
import com.lumiyaviewer.lumiya.cloud.common.LogChatMessage;
import com.lumiyaviewer.lumiya.cloud.common.LogFlushMessages;
import com.lumiyaviewer.lumiya.cloud.common.LogMessageBatch;
import com.lumiyaviewer.lumiya.cloud.common.LogMessagesCompleted;
import com.lumiyaviewer.lumiya.cloud.common.LogSyncStart;
import com.lumiyaviewer.lumiya.cloud.common.LogSyncStatus;
import com.lumiyaviewer.lumiya.cloud.common.MessageType;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class DriveSyncService extends Service implements LogWriteTracker.OnLoggingDoneListener {
    private static final long PERIODIC_SYNC_INTERVAL = 30000;
    private static final int REQUIRED_APP_VERSION = 58;
    private GoogleApiClient mGoogleApiClient = null;
    private GoogleApiState googleApiState = GoogleApiState.Idle;
    private boolean isServiceBound = false;
    private DriveSynchronizer synchronizer = null;
    private final Set<Messenger> syncRequestSources = new HashSet();
    private final AgentSyncConnections agentSyncConnections = new AgentSyncConnections();
    private final ErrorResolutionTracker errorResolutionTracker = new ErrorResolutionTracker(this);
    private boolean periodicSyncEnabled = false;
    private final Handler periodicSyncHandler = new Handler();
    private final Messenger mMessenger = new Messenger(new IncomingHandler());
    private final GoogleApiClient.ConnectionCallbacks connectionCallbacks = new GoogleApiClient.ConnectionCallbacks() { // from class: com.lumiyaviewer.lumiya.cloud.DriveSyncService.2
        @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
        public void onConnected(@Nullable Bundle bundle) {
            Debug.Printf("LumiyaCloud: connected.", new Object[0]);
            if (DriveSyncService.this.synchronizer == null) {
                DriveSyncService.this.googleApiState = GoogleApiState.Connected;
                DriveSyncService.this.synchronizer = new DriveSynchronizer(DriveSyncService.this, DriveSyncService.this.mGoogleApiClient, DriveSyncService.this);
            } else {
                Debug.Printf("LumiyaCloud: resuming sync.", new Object[0]);
                DriveSyncService.this.synchronizer.resumeSyncing();
            }
            DriveSyncService.this.periodicSyncHandler.removeCallbacks(DriveSyncService.this.periodicSync);
            DriveSyncService.this.periodicSyncHandler.postDelayed(DriveSyncService.this.periodicSync, DriveSyncService.PERIODIC_SYNC_INTERVAL);
            DriveSyncService.this.periodicSyncEnabled = true;
            DriveSyncService.this.processSyncReady();
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
        public void onConnectionSuspended(int cause) {
            Debug.Printf("LumiyaCloud: connection suspended (%d)", Integer.valueOf(cause));
            if (DriveSyncService.this.synchronizer != null) {
                DriveSyncService.this.synchronizer.suspendSyncing();
            }
            DriveSyncService.this.periodicSyncHandler.removeCallbacks(DriveSyncService.this.periodicSync);
            DriveSyncService.this.periodicSyncEnabled = false;
        }
    };
    private final Runnable periodicSync = new Runnable() { // from class: com.lumiyaviewer.lumiya.cloud.DriveSyncService.3
        @Override // java.lang.Runnable
        public void run() {
            if (DriveSyncService.this.synchronizer != null) {
                Debug.Printf("FlushFiles: checking for files to flush", new Object[0]);
                long now = System.currentTimeMillis();
                DriveSyncService.this.synchronizer.flushOpenFiles(false, now);
                DriveSyncService.this.periodicSyncHandler.removeCallbacks(DriveSyncService.this.periodicSync);
                DriveSyncService.this.periodicSyncEnabled = false;
                if (!DriveSyncService.this.synchronizer.isLoggingDone()) {
                    DriveSyncService.this.periodicSyncHandler.postDelayed(DriveSyncService.this.periodicSync, DriveSyncService.PERIODIC_SYNC_INTERVAL);
                    DriveSyncService.this.periodicSyncEnabled = true;
                }
            }
        }
    };
    private final GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener = new GoogleApiClient.OnConnectionFailedListener() { // from class: com.lumiyaviewer.lumiya.cloud.DriveSyncService.4
        @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
        public void onConnectionFailed(@Nonnull ConnectionResult connectionResult) {
            Debug.Printf("LumiyaCloud: connection failed, has resolution: %b", Boolean.valueOf(connectionResult.hasResolution()));
            if (connectionResult.hasResolution()) {
                ConnectionResolutionActivity.startForConnectionResolution(DriveSyncService.this, connectionResult);
                return;
            }
            Debug.Printf("LumiyaCloud: no resolution at all (%d), error message %s", Integer.valueOf(connectionResult.getErrorCode()), connectionResult.getErrorMessage());
            String errorMessage = connectionResult.getErrorMessage();
            if (Strings.isNullOrEmpty(errorMessage)) {
                errorMessage = DriveSyncService.this.getString(R.string.error_code_message, new Object[]{Integer.valueOf(connectionResult.getErrorCode())});
            }
            DriveSyncService.this.notifyError(errorMessage);
        }
    };

    private enum GoogleApiState {
        Idle,
        Connecting,
        Connected
    }

    @SuppressLint({"HandlerLeak"})
    private class IncomingHandler extends Handler {
        private IncomingHandler() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what == 100 && (msg.obj instanceof Bundle)) {
                Bundle bundle = (Bundle) msg.obj;
                if (bundle.containsKey("message") && bundle.containsKey("messageType")) {
                    try {
                        MessageType type = MessageType.valueOf(bundle.getString("messageType"));
                        switch (type) {
                            case LogSyncStart:
                                DriveSyncService.this.onLogSyncStart(new LogSyncStart(bundle.getBundle("message")), msg.replyTo);
                                break;
                            case LogMessageBatch:
                                DriveSyncService.this.onLogMessageBatch(new LogMessageBatch(bundle.getBundle("message")), msg.replyTo);
                                break;
                            case LogFlushMessages:
                                DriveSyncService.this.onFlushMessages(new LogFlushMessages(bundle.getBundle("message")));
                                break;
                        }
                        return;
                    } catch (Exception e) {
                        Debug.Warning(e);
                        return;
                    }
                }
                return;
            }
            if (msg.what == 101) {
                if (DriveSyncService.this.mGoogleApiClient != null) {
                    DriveSyncService.this.mGoogleApiClient.connect();
                }
            } else if (msg.what == 102) {
                DriveSyncService.this.notifyError(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLogSyncStart(LogSyncStart message, Messenger replyTo) {
        try {
            if (message.appVersionCode < 58) {
                PackageInfo pInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
                CloudSyncMessenger.sendMessage(replyTo, MessageType.LogSyncStatus, new LogSyncStatus(pInfo.versionCode, LogSyncStatus.Status.AppVersionRejected, null), null);
            } else {
                this.syncRequestSources.add(replyTo);
                this.agentSyncConnections.addSyncConnection(message.agentUUID, replyTo);
                updateGoogleApiConnection();
                processSyncReady();
            }
        } catch (PackageManager.NameNotFoundException e) {
            Debug.Warning(e);
        }
    }

    private void updateGoogleApiConnection() {
        switch (this.googleApiState) {
            case Idle:
                if (!this.syncRequestSources.isEmpty()) {
                    this.googleApiState = GoogleApiState.Connecting;
                    Debug.Printf("Starting service.", new Object[0]);
                    startService(new Intent(this, (Class<?>) DriveSyncService.class));
                    if (this.mGoogleApiClient == null) {
                        this.mGoogleApiClient = new GoogleApiClient.Builder(this).addApi(Drive.API).addScope(Drive.SCOPE_FILE).addConnectionCallbacks(this.connectionCallbacks).addOnConnectionFailedListener(this.onConnectionFailedListener).build();
                        this.mGoogleApiClient.connect();
                    }
                }
                break;
            case Connecting:
            case Connected:
                if (this.syncRequestSources.isEmpty() && !this.isServiceBound) {
                    if (this.synchronizer == null || this.synchronizer.isLoggingDone()) {
                        this.googleApiState = GoogleApiState.Idle;
                        this.periodicSyncHandler.removeCallbacks(this.periodicSync);
                        this.periodicSyncEnabled = false;
                        if (this.mGoogleApiClient != null) {
                            this.mGoogleApiClient.disconnect();
                            this.mGoogleApiClient = null;
                            this.synchronizer = null;
                        }
                        stopSelf();
                    }
                    break;
                }
                break;
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        Debug.Printf("Service started.", new Object[0]);
        if (intent.hasExtra("deleteResolvableError")) {
            UUID errorUUID = UUID.fromString(intent.getStringExtra("deleteResolvableError"));
            this.errorResolutionTracker.clearError(errorUUID, false);
            this.errorResolutionTracker.clearNotification();
            return 2;
        }
        return 2;
    }

    private String logFileNameForChatter(String chatterName) {
        return chatterName.replaceAll("[/.:*\\\\]", "_").trim() + ".txt";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFlushMessages(LogFlushMessages message) {
        if (message.agentName != null && message.chatterName != null) {
            if (this.synchronizer != null) {
                this.synchronizer.flushFile(this.agentSyncConnections, message.agentUUID, message.agentName, logFileNameForChatter(message.chatterName));
                return;
            }
            return;
        }
        this.synchronizer.flushOpenFiles(true, System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLogMessageBatch(final LogMessageBatch message, final Messenger replyTo) {
        if (this.synchronizer != null && message != null && message.agentName != null) {
            MessageSyncBatch syncBatch = new MessageSyncBatch(message, new MessageSyncBatch.OnMessageBatchSyncedListener() { // from class: com.lumiyaviewer.lumiya.cloud.DriveSyncService.1
                @Override // com.lumiyaviewer.lumiya.cloud.MessageSyncBatch.OnMessageBatchSyncedListener
                public void onMessageBatchSynced(MessageSyncBatch batch) {
                    CloudSyncMessenger.sendMessage(replyTo, MessageType.LogMessagesCompleted, new LogMessagesCompleted(message.agentUUID, message.lastMessageID), null);
                }
            });
            UnmodifiableIterator<LogChatMessage> it = message.messages.iterator();
            while (it.hasNext()) {
                LogChatMessage logChatMessage = it.next();
                if (logChatMessage != null && logChatMessage.chatterName != null && logChatMessage.messageText != null) {
                    this.synchronizer.logString(this.agentSyncConnections, message.agentUUID, message.agentName, logFileNameForChatter(logChatMessage.chatterName), new DriveLogEntry(logChatMessage.messageText, syncBatch, logChatMessage.messageID));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processSyncReady() {
        try {
            PackageInfo pInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
            if (this.synchronizer != null) {
                for (Messenger syncRequester : this.syncRequestSources) {
                    CloudSyncMessenger.sendMessage(syncRequester, MessageType.LogSyncStatus, new LogSyncStatus(pInfo.versionCode, LogSyncStatus.Status.Ready, null), null);
                }
                this.syncRequestSources.clear();
            }
        } catch (PackageManager.NameNotFoundException e) {
            Debug.Warning(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyError(@Nullable String errorMessage) {
        try {
            PackageInfo pInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
            for (Messenger syncRequestor : this.syncRequestSources) {
                CloudSyncMessenger.sendMessage(syncRequestor, MessageType.LogSyncStatus, new LogSyncStatus(pInfo.versionCode, LogSyncStatus.Status.GoogleDriveError, errorMessage), null);
            }
            this.syncRequestSources.clear();
        } catch (PackageManager.NameNotFoundException e) {
            Debug.Warning(e);
        }
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        Debug.Printf("DriveSyncService is bound", new Object[0]);
        this.isServiceBound = true;
        return this.mMessenger.getBinder();
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        Debug.Printf("DriveSyncService is unbound", new Object[0]);
        this.isServiceBound = false;
        if (this.synchronizer != null) {
            this.synchronizer.flushOpenFiles(true, System.currentTimeMillis());
        }
        updateGoogleApiConnection();
        return super.onUnbind(intent);
    }

    @Override // com.lumiyaviewer.lumiya.cloud.LogWriteTracker.OnLoggingDoneListener
    public void onLoggingNeeded() {
        if (!this.periodicSyncEnabled) {
            this.periodicSyncEnabled = true;
            this.periodicSyncHandler.postDelayed(this.periodicSync, PERIODIC_SYNC_INTERVAL);
        }
    }

    @Override // com.lumiyaviewer.lumiya.cloud.LogWriteTracker.OnLoggingDoneListener
    public void onLoggingDone() {
        updateGoogleApiConnection();
    }

    @Override // android.app.Service
    public void onDestroy() {
        Debug.Printf("Service destroyed", new Object[0]);
        super.onDestroy();
    }
}
