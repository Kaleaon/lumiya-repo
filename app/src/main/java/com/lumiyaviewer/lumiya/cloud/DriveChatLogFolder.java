package com.lumiyaviewer.lumiya.cloud;

import android.content.Context;
import com.google.android.gms.common.api.GoogleApiClient;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
class DriveChatLogFolder {

    @Nonnull
    private final Context context;
    private final Map<String, DriveTextFile> files = new HashMap();

    @Nonnull
    private final DriveConnectibleFolder folder;

    @Nonnull
    private final GoogleApiClient googleApiClient;

    @Nonnull
    private final DriveSynchronizer synchronizer;

    DriveChatLogFolder(@Nonnull Context context, @Nonnull DriveSynchronizer synchronizer, @Nullable String preferencesKey, DriveConnectibleResource parentFolder, @Nonnull GoogleApiClient googleApiClient, @Nonnull String resourceName) {
        this.context = context;
        this.googleApiClient = googleApiClient;
        this.synchronizer = synchronizer;
        this.folder = new DriveConnectibleFolder(context, synchronizer, preferencesKey, parentFolder, googleApiClient, resourceName);
    }

    @Nullable
    DriveTextFile getChatLogFile(AgentSyncConnections connections, UUID agentUUID, @Nonnull String fileName, @Nonnull LogWriteTracker logWriteTracker, boolean createNew) {
        DriveTextFile file = this.files.get(fileName);
        if (file == null && createNew) {
            DriveTextFile file2 = new DriveTextFile(this.context, this.synchronizer, connections, agentUUID, this.folder, this.googleApiClient, fileName, logWriteTracker);
            this.files.put(fileName, file2);
            return file2;
        }
        return file;
    }

    void suspend() {
        for (DriveTextFile file : this.files.values()) {
            file.suspend();
        }
    }

    void resume() {
        for (DriveTextFile file : this.files.values()) {
            file.resume();
        }
    }
}
