package com.lumiyaviewer.lumiya.cloud;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class DriveLogEntry {
    public final long messageID;

    @Nullable
    public final MessageSyncBatch syncBatch;

    @NonNull
    public final String text;

    public DriveLogEntry(@NonNull String text, @Nullable MessageSyncBatch syncBatch, long messageID) {
        this.text = text;
        this.syncBatch = syncBatch;
        this.messageID = messageID;
    }
}
