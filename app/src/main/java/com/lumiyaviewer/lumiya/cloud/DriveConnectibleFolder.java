package com.lumiyaviewer.lumiya.cloud;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.drive.DriveFolder;
import com.google.android.gms.drive.Metadata;
import com.google.android.gms.drive.MetadataChangeSet;

/* JADX INFO: loaded from: classes3.dex */
class DriveConnectibleFolder extends DriveConnectibleResource {
    private final ResultCallback<? super DriveFolder.DriveFolderResult> folderCreatedCallback;

    DriveConnectibleFolder(@NonNull Context context, @NonNull DriveSynchronizer synchronizer, @Nullable String preferencesKey, DriveConnectibleResource parentFolder, @NonNull GoogleApiClient googleApiClient, @NonNull String resourceName) {
        super(context, synchronizer, preferencesKey, parentFolder, googleApiClient, resourceName);
        this.folderCreatedCallback = new ResultCallback<DriveFolder.DriveFolderResult>() { // from class: com.lumiyaviewer.lumiya.cloud.DriveConnectibleFolder.1
            @Override // com.google.android.gms.common.api.ResultCallback
            public void onResult(@NonNull DriveFolder.DriveFolderResult driveFolderResult) {
                Status status = driveFolderResult.getStatus();
                if (status.isSuccess()) {
                    DriveConnectibleFolder.this.onResourceCreated(driveFolderResult.getDriveFolder());
                    return;
                }
                if (status.hasResolution()) {
                    ErrorResolutionTracker errorResolutionTracker = ErrorResolutionTracker.getInstance();
                    if (errorResolutionTracker != null) {
                        errorResolutionTracker.addResolvableError(new ErrorResolutionTracker.ResolvableError(DriveConnectibleFolder.this.resourceName, status, new ErrorResolutionTracker.RestartableOperation() { // from class: com.lumiyaviewer.lumiya.cloud.DriveConnectibleFolder.1.1
                            @Override // com.lumiyaviewer.lumiya.cloud.ErrorResolutionTracker.RestartableOperation
                            public void tryRestartingOperation() {
                                DriveConnectibleFolder.this.startCreatingResource();
                            }
                        }));
                        return;
                    }
                    return;
                }
                DriveConnectibleFolder.this.onResourceCreationFailed(status.getStatusMessage());
            }
        };
    }

    @Override // com.lumiyaviewer.lumiya.cloud.DriveConnectibleResource
    protected void createResource(@NonNull DriveFolder parentFolder) {
        MetadataChangeSet changeSet = new MetadataChangeSet.Builder().setTitle(this.resourceName).build();
        parentFolder.createFolder(this.googleApiClient, changeSet).setResultCallback(this.folderCreatedCallback);
    }

    @Override // com.lumiyaviewer.lumiya.cloud.DriveConnectibleResource
    protected boolean isMetadataOk(@NonNull Metadata metadata) {
        return (metadata.isTrashed() || metadata.isExplicitlyTrashed() || !metadata.isFolder()) ? false : true;
    }

    @Override // com.lumiyaviewer.lumiya.cloud.DriveConnectibleResource
    @NonNull
    protected String getMimeType() {
        return DriveFolder.MIME_TYPE;
    }
}
