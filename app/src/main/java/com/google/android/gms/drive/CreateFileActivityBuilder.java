package com.google.android.gms.drive;

import android.content.IntentSender;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.drive.internal.zzv;

/* JADX INFO: loaded from: classes3.dex */
public class CreateFileActivityBuilder {
    public static final String EXTRA_RESPONSE_DRIVE_ID = "response_drive_id";
    private final com.google.android.gms.drive.internal.zzl Hk = new com.google.android.gms.drive.internal.zzl(0);
    private DriveContents Hl;
    private boolean Hm;

    public IntentSender build(GoogleApiClient googleApiClient) {
        zzac.zzb(Boolean.valueOf(this.Hm), "Must call setInitialDriveContents to CreateFileActivityBuilder.");
        zzac.zza(googleApiClient.isConnected(), "Client must be connected");
        if (this.Hl != null) {
            this.Hl.zzbax();
        }
        return this.Hk.build(googleApiClient);
    }

    public CreateFileActivityBuilder setActivityStartFolder(DriveId driveId) {
        this.Hk.zza(driveId);
        return this;
    }

    public CreateFileActivityBuilder setActivityTitle(String str) {
        this.Hk.zzis(str);
        return this;
    }

    public CreateFileActivityBuilder setInitialDriveContents(DriveContents driveContents) {
        if (driveContents == null) {
            this.Hk.zzke(1);
        } else {
            if (!(driveContents instanceof zzv)) {
                throw new IllegalArgumentException("Only DriveContents obtained from the Drive API are accepted.");
            }
            if (driveContents.getDriveId() != null) {
                throw new IllegalArgumentException("Only DriveContents obtained through DriveApi.newDriveContents are accepted for file creation.");
            }
            if (driveContents.zzbay()) {
                throw new IllegalArgumentException("DriveContents are already closed.");
            }
            this.Hk.zzke(driveContents.zzbaw().getRequestId());
            this.Hl = driveContents;
        }
        this.Hm = true;
        return this;
    }

    public CreateFileActivityBuilder setInitialMetadata(MetadataChangeSet metadataChangeSet) {
        this.Hk.zza(metadataChangeSet);
        return this;
    }
}
