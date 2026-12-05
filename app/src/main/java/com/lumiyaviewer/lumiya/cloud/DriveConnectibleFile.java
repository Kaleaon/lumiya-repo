package com.lumiyaviewer.lumiya.cloud;

import android.content.Context;
import android.support.annotation.NonNull;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.drive.DriveFolder;
import com.google.android.gms.drive.Metadata;
import com.google.android.gms.drive.MetadataChangeSet;

/* JADX INFO: loaded from: classes3.dex */
class DriveConnectibleFile extends DriveConnectibleResource {
    private final ResultCallback<? super DriveFolder.DriveFileResult> fileCreatedCallback;

    @NonNull
    private final String mimeType;

    DriveConnectibleFile(@NonNull Context context, @NonNull DriveSynchronizer synchronizer, DriveConnectibleResource parentFolder, @NonNull GoogleApiClient googleApiClient, @NonNull String resourceName, @NonNull String mimeType) {
        super(context, synchronizer, null, parentFolder, googleApiClient, resourceName);
        this.fileCreatedCallback = new ResultCallback<DriveFolder.DriveFileResult>() { // from class: com.lumiyaviewer.lumiya.cloud.DriveConnectibleFile.1
            @Override // com.google.android.gms.common.api.ResultCallback
            public void onResult(@NonNull DriveFolder.DriveFileResult driveFileResult) {
                Status status = driveFileResult.getStatus();
                if (status.isSuccess()) {
                    DriveConnectibleFile.this.onResourceCreated(driveFileResult.getDriveFile());
                    return;
                }
                if (status.hasResolution()) {
                    ErrorResolutionTracker errorResolutionTracker = ErrorResolutionTracker.getInstance();
                    if (errorResolutionTracker != null) {
                        errorResolutionTracker.addResolvableError(new ErrorResolutionTracker.ResolvableError(DriveConnectibleFile.this.resourceName, status, new ErrorResolutionTracker.RestartableOperation() { // from class: com.lumiyaviewer.lumiya.cloud.DriveConnectibleFile.1.1
                            @Override // com.lumiyaviewer.lumiya.cloud.ErrorResolutionTracker.RestartableOperation
                            public void tryRestartingOperation() {
                                DriveConnectibleFile.this.startCreatingResource();
                            }
                        }));
                        return;
                    }
                    return;
                }
                DriveConnectibleFile.this.onResourceCreationFailed(status.getStatusMessage());
            }
        };
        this.mimeType = mimeType;
    }

    @Override // com.lumiyaviewer.lumiya.cloud.DriveConnectibleResource
    protected void createResource(@NonNull DriveFolder parentFolder) {
        MetadataChangeSet changeSet = new MetadataChangeSet.Builder().setTitle(this.resourceName).setMimeType(this.mimeType).build();
        parentFolder.createFile(this.googleApiClient, changeSet, null).setResultCallback(this.fileCreatedCallback);
    }

    @Override // com.lumiyaviewer.lumiya.cloud.DriveConnectibleResource
    protected boolean isMetadataOk(@NonNull Metadata metadata) {
        return (metadata.isTrashed() || metadata.isExplicitlyTrashed() || metadata.isFolder()) ? false : true;
    }

    @Override // com.lumiyaviewer.lumiya.cloud.DriveConnectibleResource
    @NonNull
    protected String getMimeType() {
        return this.mimeType;
    }
}
