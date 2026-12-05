package com.lumiyaviewer.lumiya.cloud;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
class LogWriteTracker {
    private final OnLoggingDoneListener onLoggingDone;
    private final Set<DriveLogEntry> pendingLogEntries = new HashSet();
    private final Set<DriveTextFile> openedFiles = new HashSet();
    private boolean isLoggingSuspended = false;

    interface OnLoggingDoneListener {
        void onLoggingDone();

        void onLoggingNeeded();
    }

    LogWriteTracker(OnLoggingDoneListener onLoggingDone) {
        this.onLoggingDone = onLoggingDone;
    }

    void markFileOpened(DriveTextFile file) {
        this.openedFiles.add(file);
        if (this.onLoggingDone != null) {
            this.onLoggingDone.onLoggingNeeded();
        }
    }

    void markFileClosed(DriveTextFile file) {
        this.openedFiles.remove(file);
        if (this.openedFiles.isEmpty() && this.pendingLogEntries.isEmpty() && this.onLoggingDone != null) {
            this.onLoggingDone.onLoggingDone();
        }
    }

    boolean hasOpenedFiles() {
        return !this.openedFiles.isEmpty();
    }

    ImmutableList<DriveTextFile> getOpenedFiles() {
        return ImmutableList.copyOf((Collection) this.openedFiles);
    }

    void addPendingLogEntry(DriveLogEntry entry) {
        this.pendingLogEntries.add(entry);
        if (this.onLoggingDone != null) {
            this.onLoggingDone.onLoggingNeeded();
        }
    }

    void removePendingLogEntry(DriveLogEntry entry) {
        this.pendingLogEntries.remove(entry);
        if (this.openedFiles.isEmpty() && this.pendingLogEntries.isEmpty() && this.onLoggingDone != null) {
            this.onLoggingDone.onLoggingDone();
        }
    }

    boolean hasPendingLogEntries() {
        return !this.pendingLogEntries.isEmpty();
    }

    void markLoggingSuspended(boolean suspend) {
        this.isLoggingSuspended = suspend;
    }

    boolean isLoggingSuspended() {
        return this.isLoggingSuspended;
    }
}
