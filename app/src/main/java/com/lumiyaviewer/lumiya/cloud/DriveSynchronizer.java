package com.lumiyaviewer.lumiya.cloud;

import android.content.Context;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.drive.Drive;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
class DriveSynchronizer {
    private static final long FLUSH_INTERVAL = 300000;
    private final DriveConnectibleFolder chatLogsFolder;

    @Nonnull
    private final Context context;

    @Nonnull
    private final GoogleApiClient googleApiClient;
    private final LogWriteTracker logWriteTracker;
    private final DriveConnectibleFolder lumiyaFolder;
    private final Map<String, DriveChatLogFolder> chatLogFolders = new HashMap();
    private boolean syncCompleted = false;
    private boolean isSyncing = false;
    private final Set<OnSyncCompletedListener> waitingForSyncComplete = new HashSet();
    private final ResultCallback<? super Status> onRequestSyncResult = new ResultCallback<Status>() { // from class: com.lumiyaviewer.lumiya.cloud.DriveSynchronizer.1
        @Override // com.google.android.gms.common.api.ResultCallback
        public void onResult(@Nonnull Status status) {
            Debug.Printf("LumiyaCloud: drive sync done, success: %b.", Boolean.valueOf(status.isSuccess()));
            DriveSynchronizer.this.isSyncing = false;
            DriveSynchronizer.this.syncCompleted = true;
            ImmutableList<OnSyncCompletedListener> listeners = ImmutableList.copyOf((Collection) DriveSynchronizer.this.waitingForSyncComplete);
            DriveSynchronizer.this.waitingForSyncComplete.clear();
            UnmodifiableIterator<OnSyncCompletedListener> it = listeners.iterator();
            while (it.hasNext()) {
                OnSyncCompletedListener onSyncCompletedListener = it.next();
                onSyncCompletedListener.onSyncCompleted();
            }
        }
    };

    interface OnSyncCompletedListener {
        void onSyncCompleted();
    }

    DriveSynchronizer(@Nonnull Context context, @Nonnull GoogleApiClient googleApiClient, LogWriteTracker.OnLoggingDoneListener onLoggingDoneListener) {
        this.context = context;
        this.googleApiClient = googleApiClient;
        this.logWriteTracker = new LogWriteTracker(onLoggingDoneListener);
        this.lumiyaFolder = new DriveConnectibleFolder(context, this, "LumiyaFolderId", null, googleApiClient, "Lumiya");
        this.chatLogsFolder = new DriveConnectibleFolder(context, this, "ChatLogsFolderId", this.lumiyaFolder, googleApiClient, "Chat Logs");
    }

    void invalidateSync() {
        this.syncCompleted = false;
    }

    void requestSync(OnSyncCompletedListener onSyncCompleted) {
        if (this.syncCompleted) {
            onSyncCompleted.onSyncCompleted();
            return;
        }
        this.waitingForSyncComplete.add(onSyncCompleted);
        if (!this.isSyncing) {
            Debug.Printf("LumiyaCloud: requesting drive sync.", new Object[0]);
            this.isSyncing = true;
            Drive.DriveApi.requestSync(this.googleApiClient).setResultCallback(this.onRequestSyncResult);
        }
    }

    @Nullable
    private DriveChatLogFolder getChatLogFolder(@Nonnull String folderName, boolean createNew) {
        DriveChatLogFolder folder = this.chatLogFolders.get(folderName);
        if (folder == null && createNew) {
            DriveChatLogFolder folder2 = new DriveChatLogFolder(this.context, this, null, this.chatLogsFolder, this.googleApiClient, folderName);
            this.chatLogFolders.put(folderName, folder2);
            return folder2;
        }
        return folder;
    }

    @Nullable
    private DriveTextFile getChatLogFile(AgentSyncConnections connections, UUID agentUUID, @Nonnull String folderName, @Nonnull String fileName, boolean createNew) {
        DriveChatLogFolder chatLogFolder = getChatLogFolder(folderName, createNew);
        if (chatLogFolder != null) {
            return chatLogFolder.getChatLogFile(connections, agentUUID, fileName, this.logWriteTracker, createNew);
        }
        return null;
    }

    void logString(AgentSyncConnections connections, UUID agentUUID, @Nonnull String folderName, @Nonnull String fileName, @Nonnull DriveLogEntry logEntry) {
        DriveTextFile chatLogFile = getChatLogFile(connections, agentUUID, folderName, fileName, true);
        if (chatLogFile != null) {
            chatLogFile.appendString(logEntry);
        }
    }

    void flushFile(AgentSyncConnections connections, UUID agentUUID, @Nonnull String folderName, @Nonnull String fileName) {
        DriveTextFile chatLogFile = getChatLogFile(connections, agentUUID, folderName, fileName, false);
        if (chatLogFile != null) {
            chatLogFile.flush();
        }
    }

    void flushOpenFiles(boolean flushAll, long currentTimeMillis) {
        List<DriveTextFile> filesToCheck = this.logWriteTracker.getOpenedFiles();
        for (DriveTextFile file : filesToCheck) {
            Debug.Printf("FlushOpenFiles: file opened for %d millis", Long.valueOf(file.getOpenedTimeMillis(currentTimeMillis)));
            if (flushAll || file.getOpenedTimeMillis(currentTimeMillis) >= FLUSH_INTERVAL) {
                file.flush();
            }
        }
    }

    boolean isLoggingDone() {
        return (this.logWriteTracker.hasOpenedFiles() || this.logWriteTracker.hasPendingLogEntries()) ? false : true;
    }

    void suspendSyncing() {
        if (!this.logWriteTracker.isLoggingSuspended()) {
            this.logWriteTracker.markLoggingSuspended(true);
            for (Map.Entry<String, DriveChatLogFolder> chatLogFolderEntry : this.chatLogFolders.entrySet()) {
                chatLogFolderEntry.getValue().suspend();
            }
        }
    }

    void resumeSyncing() {
        if (this.logWriteTracker.isLoggingSuspended()) {
            this.logWriteTracker.markLoggingSuspended(false);
            for (Map.Entry<String, DriveChatLogFolder> chatLogFolderEntry : this.chatLogFolders.entrySet()) {
                chatLogFolderEntry.getValue().resume();
            }
        }
    }
}
