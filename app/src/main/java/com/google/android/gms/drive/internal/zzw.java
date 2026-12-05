package com.google.android.gms.drive.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.drive.DriveApi;
import com.google.android.gms.drive.DriveFile;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.internal.zzrd;

/* JADX INFO: loaded from: classes3.dex */
public class zzw extends zzab implements DriveFile {

    private static class zza implements DriveFile.DownloadProgressListener {
        private final zzrd<DriveFile.DownloadProgressListener> JT;

        public zza(zzrd<DriveFile.DownloadProgressListener> zzrdVar) {
            this.JT = zzrdVar;
        }

        @Override // com.google.android.gms.drive.DriveFile.DownloadProgressListener
        public void onProgress(final long j, final long j2) {
            this.JT.zza(new zzrd.zzc<DriveFile.DownloadProgressListener>() { // from class: com.google.android.gms.drive.internal.zzw.zza.1
                @Override // com.google.android.gms.internal.zzrd.zzc
                /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
                public void zzt(DriveFile.DownloadProgressListener downloadProgressListener) {
                    downloadProgressListener.onProgress(j, j2);
                }

                @Override // com.google.android.gms.internal.zzrd.zzc
                public void zzarg() {
                }
            });
        }
    }

    public zzw(DriveId driveId) {
        super(driveId);
    }

    private static DriveFile.DownloadProgressListener zza(GoogleApiClient googleApiClient, DriveFile.DownloadProgressListener downloadProgressListener) {
        if (downloadProgressListener == null) {
            return null;
        }
        return new zza(googleApiClient.zzs(downloadProgressListener));
    }

    @Override // com.google.android.gms.drive.DriveFile
    public PendingResult<DriveApi.DriveContentsResult> open(GoogleApiClient googleApiClient, final int i, DriveFile.DownloadProgressListener downloadProgressListener) {
        if (i != 268435456 && i != 536870912 && i != 805306368) {
            throw new IllegalArgumentException("Invalid mode provided.");
        }
        final DriveFile.DownloadProgressListener downloadProgressListenerZza = zza(googleApiClient, downloadProgressListener);
        return googleApiClient.zzc(new zzs.zzc(googleApiClient) { // from class: com.google.android.gms.drive.internal.zzw.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.internal.zzqc.zza
            public void zza(zzu zzuVar) throws RemoteException {
                zza(zzuVar.zzbcd().zza(new OpenContentsRequest(zzw.this.getDriveId(), i, 0), new zzbi(this, downloadProgressListenerZza)).zzbci());
            }
        });
    }
}
