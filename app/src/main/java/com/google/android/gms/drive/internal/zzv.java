package com.google.android.gms.drive.internal;

import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.drive.Contents;
import com.google.android.gms.drive.DriveApi;
import com.google.android.gms.drive.DriveContents;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.ExecutionOptions;
import com.google.android.gms.drive.MetadataChangeSet;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public class zzv implements DriveContents {
    private final Contents JL;
    private boolean mClosed = false;
    private boolean JM = false;
    private boolean JN = false;

    public zzv(Contents contents) {
        this.JL = (Contents) com.google.android.gms.common.internal.zzac.zzy(contents);
    }

    @Override // com.google.android.gms.drive.DriveContents
    public PendingResult<Status> commit(GoogleApiClient googleApiClient, MetadataChangeSet metadataChangeSet) {
        return zza(googleApiClient, metadataChangeSet, null);
    }

    @Override // com.google.android.gms.drive.DriveContents
    public PendingResult<Status> commit(GoogleApiClient googleApiClient, MetadataChangeSet metadataChangeSet, ExecutionOptions executionOptions) {
        return zza(googleApiClient, metadataChangeSet, executionOptions == null ? null : com.google.android.gms.drive.zzi.zzb(executionOptions));
    }

    @Override // com.google.android.gms.drive.DriveContents
    public void discard(GoogleApiClient googleApiClient) {
        if (zzbay()) {
            throw new IllegalStateException("DriveContents already closed.");
        }
        zzbax();
        ((AnonymousClass4) googleApiClient.zzd(new zzt.zza(googleApiClient) { // from class: com.google.android.gms.drive.internal.zzv.4
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.internal.zzqc.zza
            public void zza(zzu zzuVar) throws RemoteException {
                zzuVar.zzbcd().zza(new CloseContentsRequest(zzv.this.JL.getRequestId(), false), new zzbr(this));
            }
        })).setResultCallback(new ResultCallback<Status>() { // from class: com.google.android.gms.drive.internal.zzv.3
            @Override // com.google.android.gms.common.api.ResultCallback
            /* JADX INFO: renamed from: zzp, reason: merged with bridge method [inline-methods] */
            public void onResult(Status status) {
                if (status.isSuccess()) {
                    zzz.zzae("DriveContentsImpl", "Contents discarded");
                } else {
                    zzz.zzag("DriveContentsImpl", "Error discarding contents");
                }
            }
        });
    }

    @Override // com.google.android.gms.drive.DriveContents
    public DriveId getDriveId() {
        return this.JL.getDriveId();
    }

    @Override // com.google.android.gms.drive.DriveContents
    public InputStream getInputStream() {
        if (zzbay()) {
            throw new IllegalStateException("Contents have been closed, cannot access the input stream.");
        }
        if (this.JL.getMode() != 268435456) {
            throw new IllegalStateException("getInputStream() can only be used with contents opened with MODE_READ_ONLY.");
        }
        if (this.JM) {
            throw new IllegalStateException("getInputStream() can only be called once per Contents instance.");
        }
        this.JM = true;
        return this.JL.getInputStream();
    }

    @Override // com.google.android.gms.drive.DriveContents
    public int getMode() {
        return this.JL.getMode();
    }

    @Override // com.google.android.gms.drive.DriveContents
    public OutputStream getOutputStream() {
        if (zzbay()) {
            throw new IllegalStateException("Contents have been closed, cannot access the output stream.");
        }
        if (this.JL.getMode() != 536870912) {
            throw new IllegalStateException("getOutputStream() can only be used with contents opened with MODE_WRITE_ONLY.");
        }
        if (this.JN) {
            throw new IllegalStateException("getOutputStream() can only be called once per Contents instance.");
        }
        this.JN = true;
        return this.JL.getOutputStream();
    }

    @Override // com.google.android.gms.drive.DriveContents
    public ParcelFileDescriptor getParcelFileDescriptor() {
        if (zzbay()) {
            throw new IllegalStateException("Contents have been closed, cannot access the output stream.");
        }
        return this.JL.getParcelFileDescriptor();
    }

    @Override // com.google.android.gms.drive.DriveContents
    public PendingResult<DriveApi.DriveContentsResult> reopenForWrite(GoogleApiClient googleApiClient) {
        if (zzbay()) {
            throw new IllegalStateException("DriveContents already closed.");
        }
        if (this.JL.getMode() != 268435456) {
            throw new IllegalStateException("reopenForWrite can only be used with DriveContents opened with MODE_READ_ONLY.");
        }
        zzbax();
        return googleApiClient.zzc(new zzs.zzc(googleApiClient) { // from class: com.google.android.gms.drive.internal.zzv.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.internal.zzqc.zza
            public void zza(zzu zzuVar) throws RemoteException {
                zzuVar.zzbcd().zza(new OpenContentsRequest(zzv.this.getDriveId(), 536870912, zzv.this.JL.getRequestId()), new zzbi(this, null));
            }
        });
    }

    public PendingResult<Status> zza(GoogleApiClient googleApiClient, final MetadataChangeSet metadataChangeSet, com.google.android.gms.drive.zzi zziVar) {
        final com.google.android.gms.drive.zzi zziVar2 = zziVar == null ? (com.google.android.gms.drive.zzi) new com.google.android.gms.drive.zzi.zza().build() : zziVar;
        if (this.JL.getMode() == 268435456) {
            throw new IllegalStateException("Cannot commit contents opened with MODE_READ_ONLY");
        }
        if (ExecutionOptions.zzja(zziVar2.zzbbc()) && !this.JL.zzbau()) {
            throw new IllegalStateException("DriveContents must be valid for conflict detection.");
        }
        zziVar2.zzh(googleApiClient);
        if (zzbay()) {
            throw new IllegalStateException("DriveContents already closed.");
        }
        if (getDriveId() == null) {
            throw new IllegalStateException("Only DriveContents obtained through DriveFile.open can be committed.");
        }
        if (metadataChangeSet == null) {
            metadataChangeSet = MetadataChangeSet.HM;
        }
        zzbax();
        return googleApiClient.zzd(new zzt.zza(googleApiClient) { // from class: com.google.android.gms.drive.internal.zzv.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.internal.zzqc.zza
            public void zza(zzu zzuVar) throws RemoteException {
                metadataChangeSet.zzbbk().setContext(zzuVar.getContext());
                zzuVar.zzbcd().zza(new CloseContentsAndUpdateMetadataRequest(zzv.this.JL.getDriveId(), metadataChangeSet.zzbbk(), zzv.this.JL.getRequestId(), zzv.this.JL.zzbau(), zziVar2), new zzbr(this));
            }
        });
    }

    @Override // com.google.android.gms.drive.DriveContents
    public Contents zzbaw() {
        return this.JL;
    }

    @Override // com.google.android.gms.drive.DriveContents
    public void zzbax() {
        com.google.android.gms.common.util.zzo.zza(this.JL.getParcelFileDescriptor());
        this.mClosed = true;
    }

    @Override // com.google.android.gms.drive.DriveContents
    public boolean zzbay() {
        return this.mClosed;
    }
}
