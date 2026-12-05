package com.lumiyaviewer.lumiya.cloud;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.support.v4.app.NotificationCompat;
import com.google.android.gms.common.api.Status;
import com.google.common.base.Strings;
import com.lumiyaviewer.lumiya.slproto.avatar.SLMoveEvents;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
class ErrorResolutionTracker {
    static final String DELETE_RESOLVABLE_ERROR_TAG = "deleteResolvableError";
    private static ErrorResolutionTracker instance = null;
    private final Context context;
    private final Map<UUID, ResolvableError> resolvableErrors = new HashMap();
    private boolean notificationDisplayed = false;

    interface RestartableOperation {
        void tryRestartingOperation();
    }

    static class ResolvableError {
        final RestartableOperation operation;

        @Nullable
        final String resourceName;
        final Status status;

        ResolvableError(@Nullable String resourceName, Status status, RestartableOperation operation) {
            this.resourceName = resourceName;
            this.status = status;
            this.operation = operation;
        }
    }

    static ErrorResolutionTracker getInstance() {
        return instance;
    }

    ErrorResolutionTracker(Context context) {
        this.context = context;
        instance = this;
    }

    void addResolvableError(ResolvableError error) {
        Debug.Printf("LumiyaCloud: new error: %s", error.status.getStatusMessage());
        this.resolvableErrors.put(UUID.randomUUID(), error);
        showMoreErrors();
    }

    private void showMoreErrors() {
        if (!this.notificationDisplayed) {
            Iterator<UUID> iterator = this.resolvableErrors.keySet().iterator();
            if (iterator.hasNext()) {
                UUID uuid = iterator.next();
                ResolvableError showError = this.resolvableErrors.get(uuid);
                String message = showError.status.getStatusMessage();
                if (Strings.isNullOrEmpty(message)) {
                    message = this.context.getString(R.string.tap_to_resolve);
                }
                if (showError.resourceName != null) {
                    message = showError.resourceName + ": " + message;
                }
                Intent intent = ConnectionResolutionActivity.getResolvableErrorIntent(this.context, uuid);
                showSyncingError(uuid, this.context.getString(R.string.syncing_error_title), message, intent);
            }
        }
    }

    private void showSyncingError(UUID errorUUID, String title, String message, Intent intent) {
        Intent deleteIntent = new Intent(this.context, (Class<?>) DriveSyncService.class);
        deleteIntent.putExtra(DELETE_RESOLVABLE_ERROR_TAG, errorUUID.toString());
        this.notificationDisplayed = true;
        NotificationCompat.Builder notification = new NotificationCompat.Builder(this.context);
        notification.setSmallIcon(com.lumiyaviewer.lumiya.R.drawable.design_password_eye).setContentTitle(title).setContentText(message).setDefaults(0).setOngoing(false).setAutoCancel(true).setDeleteIntent(PendingIntent.getService(this.context, 0, deleteIntent, SLMoveEvents.AGENT_CONTROL_AWAY)).setContentIntent(PendingIntent.getActivity(this.context, 0, intent, SLMoveEvents.AGENT_CONTROL_AWAY)).setOnlyAlertOnce(true);
        NotificationManager mNotificationManager = (NotificationManager) this.context.getSystemService("notification");
        mNotificationManager.notify(2131427332, notification.build());
    }

    ResolvableError getError(UUID uuid) {
        return this.resolvableErrors.get(uuid);
    }

    void clearNotification() {
        Debug.Printf("LumiyaCloud: error notification cleared", new Object[0]);
        this.notificationDisplayed = false;
        showMoreErrors();
    }

    void clearError(UUID uuid, boolean resolved) {
        ResolvableError error = this.resolvableErrors.remove(uuid);
        Object[] objArr = new Object[2];
        objArr[0] = Boolean.valueOf(resolved);
        objArr[1] = error != null ? error.status.getStatusMessage() : null;
        Debug.Printf("LumiyaCloud: clearing error (resolved: %b): %s", objArr);
        if (error != null && resolved && error.operation != null) {
            error.operation.tryRestartingOperation();
        }
        showMoreErrors();
    }
}
