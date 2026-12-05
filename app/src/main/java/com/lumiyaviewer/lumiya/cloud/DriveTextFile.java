package com.lumiyaviewer.lumiya.cloud;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.drive.DriveApi;
import com.google.android.gms.drive.DriveContents;
import com.google.android.gms.drive.DriveFile;
import com.google.android.gms.drive.DriveResource;
import com.google.android.gms.drive.ExecutionOptions;
import com.lumiyaviewer.lumiya.cloud.common.LogMessagesFlushed;
import com.lumiyaviewer.lumiya.cloud.common.MessageType;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
class DriveTextFile {
    private static final int MAX_WRITTEN_STRINGS = 10000;

    @Nonnull
    private final AgentSyncConnections agentSyncConnections;

    @Nonnull
    private final UUID agentUUID;

    @Nonnull
    private final DriveConnectibleFile connectibleFile;

    @Nullable
    private DriveContents driveContents;

    @Nonnull
    private final String fileName;

    @Nullable
    private FileOutputStream fileOutputStream;

    @Nonnull
    private final GoogleApiClient googleApiClient;

    @Nonnull
    private final LogWriteTracker logWriteTracker;
    private final Charset charset = Charset.forName("UTF-8");
    private final Queue<DriveLogEntry> appendStrings = new LinkedList();
    private final Set<Long> writtenIDs = new HashSet();
    private final Queue<DriveLogEntry> writtenStrings = new LinkedList();

    @Nullable
    private DriveFile driveFile = null;
    private boolean needsFlushing = false;
    private long openSinceMillis = 0;
    private boolean attemptedRecreate = false;
    private boolean attemptedReopen = false;
    private boolean attemptedInvalidateParents = false;

    @Nonnull
    private State state = State.Idle;
    private ResultCallback<? super Status> onFileFlushed = new ResultCallback<Status>() { // from class: com.lumiyaviewer.lumiya.cloud.DriveTextFile.1
        @Override // com.google.android.gms.common.api.ResultCallback
        public void onResult(@Nonnull final Status status) {
            Debug.Printf("Flushed file: '%s', success %b", DriveTextFile.this.fileName, Boolean.valueOf(status.isSuccess()));
            if (status.isSuccess()) {
                DriveTextFile.this.onSuccessfulFlush();
                DriveTextFile.this.state = State.Idle;
                DriveTextFile.this.logWriteTracker.markFileClosed(DriveTextFile.this);
                if (!DriveTextFile.this.writtenIDs.isEmpty()) {
                    LogMessagesFlushed message = new LogMessagesFlushed(DriveTextFile.this.agentUUID, DriveTextFile.this.writtenIDs);
                    DriveTextFile.this.writtenIDs.clear();
                    DriveTextFile.this.agentSyncConnections.sendMessage(DriveTextFile.this.agentUUID, MessageType.LogMessagesFlushed, message, null);
                }
                DriveTextFile.this.writtenStrings.clear();
                DriveTextFile.this.handlePendingStrings();
                return;
            }
            if (status.hasResolution()) {
                Debug.Printf("LumiyaCloud: File flush error, has resolution (%s)", status.getStatusMessage());
                ErrorResolutionTracker errorResolutionTracker = ErrorResolutionTracker.getInstance();
                if (errorResolutionTracker != null) {
                    errorResolutionTracker.addResolvableError(new ErrorResolutionTracker.ResolvableError(DriveTextFile.this.fileName, status, new ErrorResolutionTracker.RestartableOperation() { // from class: com.lumiyaviewer.lumiya.cloud.DriveTextFile.1.1
                        @Override // com.lumiyaviewer.lumiya.cloud.ErrorResolutionTracker.RestartableOperation
                        public void tryRestartingOperation() {
                            DriveTextFile.this.attemptReopen(status);
                        }
                    }));
                    return;
                }
                return;
            }
            Debug.Printf("LumiyaCloud: File flush error, no resolution (%s)", status.getStatusMessage());
            DriveTextFile.this.attemptReopen(status);
        }
    };
    private final DriveConnectibleResource.OnResourceReadyListener onFileReadyListener = new DriveConnectibleResource.OnResourceReadyListener() { // from class: com.lumiyaviewer.lumiya.cloud.DriveTextFile.2
        @Override // com.lumiyaviewer.lumiya.cloud.DriveConnectibleResource.OnResourceReadyListener
        public void onResourceReady(@Nullable DriveResource resource, @Nullable String errorMessage) {
            if (resource == null || !(resource instanceof DriveFile)) {
                DriveTextFile.this.state = State.Error;
                return;
            }
            Debug.Printf("Connected to file: '%s', opening it", DriveTextFile.this.fileName);
            DriveTextFile.this.driveFile = (DriveFile) resource;
            DriveTextFile.this.driveFile.open(DriveTextFile.this.googleApiClient, DriveFile.MODE_READ_WRITE, null).setResultCallback(DriveTextFile.this.onFileOpened);
        }
    };
    private final ResultCallback<? super DriveApi.DriveContentsResult> onFileOpened = new ResultCallback<DriveApi.DriveContentsResult>() { // from class: com.lumiyaviewer.lumiya.cloud.DriveTextFile.3
        @Override // com.google.android.gms.common.api.ResultCallback
        public void onResult(@Nonnull DriveApi.DriveContentsResult driveContentsResult) {
            final Status status = driveContentsResult.getStatus();
            Debug.Printf("Opened file '%s', success %b", DriveTextFile.this.fileName, Boolean.valueOf(status.isSuccess()));
            if (status.isSuccess()) {
                DriveTextFile.this.logWriteTracker.markFileOpened(DriveTextFile.this);
                DriveTextFile.this.openSinceMillis = System.currentTimeMillis();
                DriveTextFile.this.driveContents = driveContentsResult.getDriveContents();
                ParcelFileDescriptor parcelFileDescriptor = DriveTextFile.this.driveContents.getParcelFileDescriptor();
                FileDescriptor fileDescriptor = parcelFileDescriptor.getFileDescriptor();
                FileInputStream fileInputStream = new FileInputStream(fileDescriptor);
                try {
                    fileInputStream.skip(fileInputStream.available());
                } catch (IOException e) {
                    Debug.Warning(e);
                }
                DriveTextFile.this.fileOutputStream = new FileOutputStream(fileDescriptor);
                DriveTextFile.this.state = State.Idle;
                DriveTextFile.this.flushWrittenStrings();
                DriveTextFile.this.flushAppendStrings();
                return;
            }
            if (status.hasResolution()) {
                Debug.Printf("Opening file '%s': has resolution, code %d, message %s", DriveTextFile.this.fileName, Integer.valueOf(status.getStatusCode()), status.getStatusMessage());
                ErrorResolutionTracker errorResolutionTracker = ErrorResolutionTracker.getInstance();
                if (errorResolutionTracker != null) {
                    errorResolutionTracker.addResolvableError(new ErrorResolutionTracker.ResolvableError(DriveTextFile.this.fileName, status, new ErrorResolutionTracker.RestartableOperation() { // from class: com.lumiyaviewer.lumiya.cloud.DriveTextFile.3.1
                        @Override // com.lumiyaviewer.lumiya.cloud.ErrorResolutionTracker.RestartableOperation
                        public void tryRestartingOperation() {
                            DriveTextFile.this.attemptReopen(status);
                        }
                    }));
                    return;
                }
                return;
            }
            Debug.Printf("Opening file '%s': no resolution, code %d, message %s", DriveTextFile.this.fileName, Integer.valueOf(status.getStatusCode()), status.getStatusMessage());
            DriveTextFile.this.attemptReopen(status);
        }
    };

    private enum State {
        Idle,
        Working,
        Error
    }

    DriveTextFile(@Nonnull Context context, @Nonnull DriveSynchronizer synchronizer, @Nonnull AgentSyncConnections agentSyncConnections, @Nonnull UUID agentUUID, DriveConnectibleResource parentFolder, @Nonnull GoogleApiClient googleApiClient, @Nonnull String fileName, @Nonnull LogWriteTracker logWriteTracker) {
        this.agentSyncConnections = agentSyncConnections;
        this.agentUUID = agentUUID;
        this.googleApiClient = googleApiClient;
        this.fileName = fileName;
        this.logWriteTracker = logWriteTracker;
        this.connectibleFile = new DriveConnectibleFile(context, synchronizer, parentFolder, googleApiClient, fileName, "text/plain");
    }

    void appendString(DriveLogEntry logEntry) {
        if (logEntry != null) {
            this.logWriteTracker.addPendingLogEntry(logEntry);
            this.appendStrings.add(logEntry);
            Debug.Printf("File '%s': requested append '%s'", this.fileName, logEntry.text);
        }
        if (this.state == State.Idle && !this.logWriteTracker.isLoggingSuspended()) {
            handlePendingStrings();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePendingStrings() {
        if (this.fileOutputStream != null) {
            flushAppendStrings();
            return;
        }
        if (!this.appendStrings.isEmpty() || !this.writtenStrings.isEmpty()) {
            if (this.driveFile != null) {
                Debug.Printf("Opening file: '%s'", this.fileName);
                this.state = State.Working;
                this.driveFile.open(this.googleApiClient, DriveFile.MODE_READ_WRITE, null).setResultCallback(this.onFileOpened);
            } else {
                Debug.Printf("Connecting to file: '%s'", this.fileName);
                this.state = State.Working;
                this.connectibleFile.getResource(this.onFileReadyListener);
            }
        }
    }

    void flush() {
        this.needsFlushing = true;
        if (this.driveContents != null && this.state != State.Working && !this.logWriteTracker.isLoggingSuspended()) {
            flushAppendStrings();
        }
    }

    private void startClosingFile() {
        if (this.driveContents != null && this.state != State.Working) {
            Debug.Printf("Flushing file: '%s'", this.fileName);
            this.needsFlushing = false;
            this.state = State.Working;
            this.fileOutputStream = null;
            ExecutionOptions executionOptions = new ExecutionOptions.Builder().setConflictStrategy(0).build();
            this.driveContents.commit(this.googleApiClient, null, executionOptions).setResultCallback(this.onFileFlushed);
            this.driveContents = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSuccessfulFlush() {
        this.attemptedReopen = false;
        this.attemptedRecreate = false;
        this.attemptedInvalidateParents = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void attemptReopen(Status status) {
        if (!this.attemptedReopen) {
            this.state = State.Working;
            this.attemptedReopen = true;
            Debug.Printf("File '%s': attempting to re-open", this.fileName);
            this.connectibleFile.requestInvalidate(false, false);
            this.connectibleFile.getResource(this.onFileReadyListener);
            return;
        }
        if (!this.attemptedRecreate) {
            this.state = State.Working;
            this.attemptedRecreate = true;
            Debug.Printf("File '%s': attempting to re-create", this.fileName);
            this.connectibleFile.requestInvalidate(true, false);
            this.connectibleFile.getResource(this.onFileReadyListener);
            return;
        }
        if (!this.attemptedInvalidateParents) {
            this.state = State.Working;
            this.attemptedInvalidateParents = true;
            Debug.Printf("File '%s': attempting to invalidate parents", this.fileName);
            this.connectibleFile.requestInvalidate(false, true);
            this.connectibleFile.getResource(this.onFileReadyListener);
            return;
        }
        Debug.Printf("Re-creation failed", new Object[0]);
        this.state = State.Error;
        ErrorResolutionTracker errorResolutionTracker = ErrorResolutionTracker.getInstance();
        if (errorResolutionTracker != null) {
            errorResolutionTracker.addResolvableError(new ErrorResolutionTracker.ResolvableError(this.fileName, status, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void flushWrittenStrings() {
        if (this.fileOutputStream != null) {
            try {
                for (DriveLogEntry entry : this.writtenStrings) {
                    String s = entry.text + "\n";
                    Debug.Printf("File '%s': (old) written '%s'", this.fileName, entry.text);
                    this.fileOutputStream.write(s.getBytes(this.charset));
                }
            } catch (IOException e) {
                Debug.Warning(e);
                this.state = State.Error;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void flushAppendStrings() {
        if (this.fileOutputStream != null) {
            while (true) {
                try {
                    DriveLogEntry entry = this.appendStrings.poll();
                    if (entry == null) {
                        break;
                    }
                    String s = entry.text + "\n";
                    Debug.Printf("File '%s': written '%s'", this.fileName, entry.text);
                    this.fileOutputStream.write(s.getBytes(this.charset));
                    this.writtenIDs.add(Long.valueOf(entry.messageID));
                    this.writtenStrings.add(entry);
                    this.logWriteTracker.removePendingLogEntry(entry);
                    if (entry.syncBatch != null) {
                        entry.syncBatch.onMessageSynced(entry.messageID);
                    }
                } catch (IOException e) {
                    Debug.Warning(e);
                    this.state = State.Error;
                    return;
                }
            }
            if (this.writtenStrings.size() >= 10000) {
                this.needsFlushing = true;
            }
            if (this.needsFlushing) {
                this.needsFlushing = false;
                startClosingFile();
            }
        }
    }

    long getOpenedTimeMillis(long now) {
        return now - this.openSinceMillis;
    }

    void suspend() {
        if (this.fileOutputStream != null) {
            try {
                this.fileOutputStream.close();
            } catch (IOException e) {
                Debug.Warning(e);
            }
        }
        this.fileOutputStream = null;
        this.driveFile = null;
        this.driveContents = null;
        this.state = State.Idle;
    }

    void resume() {
        handlePendingStrings();
    }
}
