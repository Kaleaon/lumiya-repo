package com.lumiyaviewer.lumiya.cloud;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.google.android.gms.common.ConnectionResult;
import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class ConnectionResolutionActivity extends Activity {
    private static final String CONNECTION_RESULT_TAG = "connectionResult";
    private static final String RESOLVABLE_ERROR_TAG = "resolvableError";
    private static final int RESOLVE_CONNECTION_REQUEST_CODE = 1;
    private static final int RESOLVE_RESOLVABLE_REQUEST_CODE = 2;

    @Nullable
    private Messenger serviceMessenger = null;
    private final ServiceConnection serviceConnection = new ServiceConnection() { // from class: com.lumiyaviewer.lumiya.cloud.ConnectionResolutionActivity.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Debug.Printf("LumiyaCloud: bound to local service", new Object[0]);
            ConnectionResolutionActivity.this.serviceMessenger = new Messenger(iBinder);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            ConnectionResolutionActivity.this.serviceMessenger = null;
        }
    };

    static void startForConnectionResolution(Context context, @Nonnull ConnectionResult connectionResult) {
        Intent intent = new Intent(context, (Class<?>) ConnectionResolutionActivity.class);
        intent.putExtra(CONNECTION_RESULT_TAG, connectionResult);
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    static Intent getResolvableErrorIntent(Context context, @Nonnull UUID errorUUID) {
        Intent intent = new Intent(context, (Class<?>) ConnectionResolutionActivity.class);
        intent.putExtra(RESOLVABLE_ERROR_TAG, errorUUID.toString());
        intent.setFlags(268435456);
        return intent;
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        if (intent.hasExtra(CONNECTION_RESULT_TAG)) {
            Debug.Printf("LumiyaCloud: binding to local service", new Object[0]);
            if (this.serviceMessenger == null) {
                boolean rc = bindService(new Intent(this, (Class<?>) DriveSyncService.class), this.serviceConnection, 0);
                if (!rc) {
                    finish();
                    return;
                }
            }
            ConnectionResult connectionResult = (ConnectionResult) intent.getParcelableExtra(CONNECTION_RESULT_TAG);
            try {
                connectionResult.startResolutionForResult(this, 1);
                return;
            } catch (IntentSender.SendIntentException e) {
                Debug.Printf("ahhhh on connection failed completely %s", e.getMessage());
                Debug.Warning(e);
                return;
            }
        }
        if (intent.hasExtra(RESOLVABLE_ERROR_TAG)) {
            UUID errorUUID = UUID.fromString(intent.getStringExtra(RESOLVABLE_ERROR_TAG));
            ErrorResolutionTracker resolutionTracker = ErrorResolutionTracker.getInstance();
            ErrorResolutionTracker.ResolvableError error = resolutionTracker != null ? resolutionTracker.getError(errorUUID) : null;
            if (error != null) {
                if (error.status.hasResolution()) {
                    try {
                        error.status.startResolutionForResult(this, 2);
                        return;
                    } catch (IntentSender.SendIntentException e2) {
                        Debug.Warning(e2);
                        finish();
                        return;
                    }
                }
                resolutionTracker.clearError(errorUUID, true);
                resolutionTracker.clearNotification();
                finish();
                return;
            }
            return;
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        Debug.Printf("LumiyaCloud: got result code: %d", Integer.valueOf(resultCode));
        switch (requestCode) {
            case 1:
                if (this.serviceMessenger != null) {
                    if (resultCode == -1) {
                        try {
                            this.serviceMessenger.send(Message.obtain((Handler) null, 101));
                        } catch (RemoteException e) {
                            Debug.Warning(e);
                        }
                    } else {
                        try {
                            this.serviceMessenger.send(Message.obtain((Handler) null, 102));
                        } catch (RemoteException e2) {
                            Debug.Warning(e2);
                        }
                    }
                    Debug.Printf("LumiyaCloud: unbinding from local service", new Object[0]);
                    this.serviceMessenger = null;
                    unbindService(this.serviceConnection);
                }
                finish();
                break;
            case 2:
                Intent intent = getIntent();
                UUID errorUUID = UUID.fromString(intent.getStringExtra(RESOLVABLE_ERROR_TAG));
                ErrorResolutionTracker resolutionTracker = ErrorResolutionTracker.getInstance();
                ErrorResolutionTracker.ResolvableError error = resolutionTracker != null ? resolutionTracker.getError(errorUUID) : null;
                if (error != null) {
                    resolutionTracker.clearError(errorUUID, resultCode == -1);
                }
                if (resolutionTracker != null) {
                    resolutionTracker.clearNotification();
                }
                finish();
                break;
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Debug.Printf("LumiyaCloud: destroyed resolution activity", new Object[0]);
        if (this.serviceMessenger != null) {
            Debug.Printf("LumiyaCloud: unbinding from local service", new Object[0]);
            this.serviceMessenger = null;
            unbindService(this.serviceConnection);
        }
        super.onDestroy();
    }
}
