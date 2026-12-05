package com.lumiyaviewer.lumiya.cloud;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.drive.Drive;
import com.google.android.gms.drive.DriveApi;
import com.google.android.gms.drive.DriveFolder;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.DriveResource;
import com.google.android.gms.drive.Metadata;
import com.google.android.gms.drive.MetadataBuffer;
import com.google.android.gms.drive.metadata.SearchableMetadataField;
import com.google.android.gms.drive.query.Filters;
import com.google.android.gms.drive.query.Query;
import com.google.android.gms.drive.query.SearchableField;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
abstract class DriveConnectibleResource {

    @Nonnull
    private final Context context;

    @Nullable
    private DriveResource driveResource;

    @Nullable
    private String errorMessage;

    @Nonnull
    final GoogleApiClient googleApiClient;

    @Nullable
    private final DriveConnectibleResource parentFolder;

    @Nullable
    private final String preferencesKey;

    @Nonnull
    final String resourceName;

    @Nonnull
    private final DriveSynchronizer synchronizer;
    private boolean needInvalidate = false;
    private boolean needRecreate = false;
    private boolean requestedParentInvalidate = false;
    private final Set<OnResourceReadyListener> listeners = new HashSet();

    @Nonnull
    private State state = State.Idle;
    private final DriveSynchronizer.OnSyncCompletedListener onSyncCompleted = new DriveSynchronizer.OnSyncCompletedListener() { // from class: com.lumiyaviewer.lumiya.cloud.DriveConnectibleResource.1
        @Override // com.lumiyaviewer.lumiya.cloud.DriveSynchronizer.OnSyncCompletedListener
        public void onSyncCompleted() {
            String storedDriveId;
            Debug.Printf("LumiyaCloud: '%s': sync completed", DriveConnectibleResource.this.resourceName);
            if (DriveConnectibleResource.this.needInvalidate && DriveConnectibleResource.this.needRecreate) {
                Debug.Printf("LumiyaCloud: '%s': re-creating because requested", DriveConnectibleResource.this.resourceName);
                DriveConnectibleResource.this.needInvalidate = false;
                DriveConnectibleResource.this.needRecreate = false;
                DriveConnectibleResource.this.startCreatingResource();
                return;
            }
            boolean driveIdKnown = false;
            Debug.Printf("LumiyaCloud: '%s': key %s, needInvalidate %b", DriveConnectibleResource.this.resourceName, DriveConnectibleResource.this.preferencesKey, Boolean.valueOf(DriveConnectibleResource.this.needInvalidate));
            if (DriveConnectibleResource.this.preferencesKey != null && !DriveConnectibleResource.this.needInvalidate) {
                SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(DriveConnectibleResource.this.context);
                if (prefs.contains(DriveConnectibleResource.this.preferencesKey) && (storedDriveId = prefs.getString(DriveConnectibleResource.this.preferencesKey, null)) != null) {
                    Debug.Printf("Resource '%s': has stored DriveId: %s", DriveConnectibleResource.this.resourceName, storedDriveId);
                    try {
                        DriveId driveId = DriveId.decodeFromString(storedDriveId);
                        DriveFolder driveFolder = driveId.asDriveFolder();
                        driveFolder.getMetadata(DriveConnectibleResource.this.googleApiClient).setResultCallback(DriveConnectibleResource.this.onFolderMetadata);
                        driveIdKnown = true;
                    } catch (IllegalArgumentException e) {
                        Debug.Warning(e);
                    }
                }
            }
            DriveConnectibleResource.this.needInvalidate = false;
            if (!driveIdKnown) {
                if (DriveConnectibleResource.this.parentFolder != null) {
                    Debug.Printf("Resource '%s': need parent folder to search in", DriveConnectibleResource.this.resourceName);
                    DriveConnectibleResource.this.parentFolder.getResource(DriveConnectibleResource.this.onParentFolderReadyForSearch);
                } else {
                    Debug.Printf("LumiyaCloud: '%s': searching root folder", DriveConnectibleResource.this.resourceName);
                    DriveFolder rootFolder = Drive.DriveApi.getRootFolder(DriveConnectibleResource.this.googleApiClient);
                    DriveConnectibleResource.this.startSearching(rootFolder);
                }
            }
        }
    };
    private final OnResourceReadyListener onParentFolderReadyForSearch = new OnResourceReadyListener() { // from class: com.lumiyaviewer.lumiya.cloud.DriveConnectibleResource.2
        @Override // com.lumiyaviewer.lumiya.cloud.DriveConnectibleResource.OnResourceReadyListener
        public void onResourceReady(@Nullable DriveResource resource, @Nullable String errorMessage) {
            if (resource == null || !(resource instanceof DriveFolder)) {
                DriveConnectibleResource.this.invokeListeners(null, errorMessage);
            } else {
                DriveFolder folder = (DriveFolder) resource;
                DriveConnectibleResource.this.startSearching(folder);
            }
        }
    };
    private final ResultCallback<? super DriveApi.MetadataBufferResult> onQueryResults = new ResultCallback<DriveApi.MetadataBufferResult>() { // from class: com.lumiyaviewer.lumiya.cloud.DriveConnectibleResource.3
        @Override // com.google.android.gms.common.api.ResultCallback
        public void onResult(@Nonnull DriveApi.MetadataBufferResult metadataBufferResult) {
            MetadataBuffer metadataBuffer = metadataBufferResult.getMetadataBuffer();
            Debug.Printf("Resource '%s': got %d results.", DriveConnectibleResource.this.resourceName, Integer.valueOf(metadataBuffer.getCount()));
            boolean found = false;
            for (Metadata metadata : metadataBuffer) {
                if (DriveConnectibleResource.this.isMetadataOk(metadata)) {
                    found = true;
                    Debug.Printf("Resource '%s': found good one.", DriveConnectibleResource.this.resourceName);
                    DriveConnectibleResource.this.invokeListeners(metadata.getDriveId().asDriveResource(), null);
                    break;
                }
            }
            metadataBuffer.release();
            if (!found) {
                Debug.Printf("Resource '%s': not found good one.", DriveConnectibleResource.this.resourceName);
                DriveConnectibleResource.this.startCreatingResource();
            }
        }
    };
    private final ResultCallback<? super DriveResource.MetadataResult> onFolderMetadata = new ResultCallback<DriveResource.MetadataResult>() { // from class: com.lumiyaviewer.lumiya.cloud.DriveConnectibleResource.4
        @Override // com.google.android.gms.common.api.ResultCallback
        public void onResult(@Nonnull DriveResource.MetadataResult metadataResult) {
            Status status = metadataResult.getStatus();
            Debug.Printf("Resource '%s': metadata received, success %b", DriveConnectibleResource.this.resourceName, Boolean.valueOf(status.isSuccess()));
            if (status.isSuccess()) {
                if (!DriveConnectibleResource.this.isMetadataOk(metadataResult.getMetadata())) {
                    Debug.Printf("Resource '%s': metadata is not ok.", DriveConnectibleResource.this.resourceName);
                    DriveConnectibleResource.this.startCreatingResource();
                    return;
                } else {
                    Debug.Printf("Resource '%s': metadata is ok.", DriveConnectibleResource.this.resourceName);
                    DriveConnectibleResource.this.invokeListeners(metadataResult.getMetadata().getDriveId().asDriveResource(), null);
                    return;
                }
            }
            if (status.hasResolution()) {
                ErrorResolutionTracker errorResolutionTracker = ErrorResolutionTracker.getInstance();
                if (errorResolutionTracker != null) {
                    errorResolutionTracker.addResolvableError(new ErrorResolutionTracker.ResolvableError(DriveConnectibleResource.this.resourceName, status, new ErrorResolutionTracker.RestartableOperation() { // from class: com.lumiyaviewer.lumiya.cloud.DriveConnectibleResource.4.1
                        @Override // com.lumiyaviewer.lumiya.cloud.ErrorResolutionTracker.RestartableOperation
                        public void tryRestartingOperation() {
                            DriveConnectibleResource.this.startRequestingResource();
                        }
                    }));
                    return;
                }
                return;
            }
            Debug.Printf("Resource '%s': no metadata, resource will have to be created.", DriveConnectibleResource.this.resourceName);
            DriveConnectibleResource.this.startCreatingResource();
        }
    };
    private final OnResourceReadyListener onParentFolderReady = new OnResourceReadyListener() { // from class: com.lumiyaviewer.lumiya.cloud.DriveConnectibleResource.5
        @Override // com.lumiyaviewer.lumiya.cloud.DriveConnectibleResource.OnResourceReadyListener
        public void onResourceReady(@Nullable DriveResource resource, @Nullable String errorMessage) {
            Debug.Printf("Resource '%s': parent folder ready: %s", DriveConnectibleResource.this.resourceName, resource);
            if (resource == null || !(resource instanceof DriveFolder)) {
                DriveConnectibleResource.this.invokeListeners(null, errorMessage);
            } else {
                DriveFolder folder = (DriveFolder) resource;
                DriveConnectibleResource.this.createResource(folder);
            }
        }
    };

    interface OnResourceReadyListener {
        void onResourceReady(@Nullable DriveResource driveResource, @Nullable String str);
    }

    private enum State {
        Idle,
        Working,
        Error
    }

    protected abstract void createResource(@Nonnull DriveFolder driveFolder);

    @Nonnull
    protected abstract String getMimeType();

    protected abstract boolean isMetadataOk(@Nonnull Metadata metadata);

    DriveConnectibleResource(@Nonnull Context context, @Nonnull DriveSynchronizer synchronizer, @Nullable String preferencesKey, @Nullable DriveConnectibleResource parentFolder, @Nonnull GoogleApiClient googleApiClient, @Nonnull String resourceName) {
        this.context = context;
        this.synchronizer = synchronizer;
        this.preferencesKey = preferencesKey;
        this.parentFolder = parentFolder;
        this.googleApiClient = googleApiClient;
        this.resourceName = resourceName;
    }

    void getResource(OnResourceReadyListener listener) {
        Debug.Printf("Asked for resource '%s', state %s", this.resourceName, this.state);
        if (this.driveResource != null) {
            if (listener != null) {
                listener.onResourceReady(this.driveResource, null);
            }
        } else if (this.state == State.Error) {
            if (listener != null) {
                listener.onResourceReady(null, this.errorMessage);
            }
        } else {
            if (listener != null) {
                this.listeners.add(listener);
            }
            if (this.state == State.Idle) {
                startRequestingResource();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startRequestingResource() {
        Debug.Printf("Resource '%s': starting work.", this.resourceName);
        this.state = State.Working;
        if (this.needInvalidate) {
            this.synchronizer.invalidateSync();
        }
        this.synchronizer.requestSync(this.onSyncCompleted);
    }

    void requestInvalidate(boolean alsoRecreate, boolean invalidateParents) {
        Debug.Printf("LumiyaCloud: invalidate requested for '%s', recreate %b, parents %b", this.resourceName, Boolean.valueOf(alsoRecreate), Boolean.valueOf(invalidateParents));
        this.needInvalidate = true;
        this.needRecreate |= alsoRecreate;
        if (this.state == State.Error) {
            this.state = State.Idle;
        }
        if (this.state == State.Idle) {
            this.driveResource = null;
        }
        if (invalidateParents && this.parentFolder != null) {
            this.parentFolder.requestInvalidate(false, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startSearching(DriveFolder folder) {
        Debug.Printf("Resource '%s': starting to search", this.resourceName);
        Query query = new Query.Builder().addFilter(Filters.and(Filters.eq(SearchableField.TITLE, this.resourceName), Filters.eq((SearchableMetadataField<boolean>) SearchableField.TRASHED, false), Filters.eq(SearchableField.MIME_TYPE, getMimeType()))).build();
        folder.queryChildren(this.googleApiClient, query).setResultCallback(this.onQueryResults);
    }

    void startCreatingResource() {
        if (this.parentFolder != null) {
            Debug.Printf("Resource '%s': asking for parent folder", this.resourceName);
            this.parentFolder.getResource(this.onParentFolderReady);
        } else {
            Debug.Printf("Resource '%s': creating resource in root folder.", this.resourceName);
            DriveFolder rootFolder = Drive.DriveApi.getRootFolder(this.googleApiClient);
            createResource(rootFolder);
        }
    }

    void onResourceCreationFailed(String statusMessage) {
        Debug.Printf("Resource '%s': creation failed, requestedParentInvalidate %b.", this.resourceName, Boolean.valueOf(this.requestedParentInvalidate));
        if (!this.requestedParentInvalidate) {
            this.requestedParentInvalidate = true;
            Debug.Printf("Resource '%s': requesting invalidate.", this.resourceName);
            requestInvalidate(false, true);
            startRequestingResource();
            return;
        }
        Debug.Printf("Resource '%s': creation failed completely.", this.resourceName);
        invokeListeners(null, statusMessage);
        this.state = State.Error;
        this.errorMessage = statusMessage;
    }

    void onResourceCreated(DriveResource resource) {
        Debug.Printf("Resource '%s': created.", this.resourceName);
        if (this.preferencesKey != null) {
            SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(this.context);
            SharedPreferences.Editor editor = prefs.edit();
            editor.putString(this.preferencesKey, resource.getDriveId().encodeToString());
            editor.apply();
        }
        invokeListeners(resource, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void invokeListeners(DriveResource resource, String errorMessage) {
        Debug.Printf("Resource '%s': calling listeners, resource %s, message %s.", this.resourceName, resource, errorMessage);
        if (resource != null) {
            this.requestedParentInvalidate = false;
        }
        this.driveResource = resource;
        this.errorMessage = errorMessage;
        if (this.driveResource != null) {
            this.state = State.Idle;
        } else {
            this.state = State.Error;
        }
        ImmutableList<OnResourceReadyListener> listeners = ImmutableList.copyOf((Collection) this.listeners);
        this.listeners.clear();
        UnmodifiableIterator<OnResourceReadyListener> it = listeners.iterator();
        while (it.hasNext()) {
            OnResourceReadyListener listener = it.next();
            listener.onResourceReady(resource, errorMessage);
        }
    }
}
