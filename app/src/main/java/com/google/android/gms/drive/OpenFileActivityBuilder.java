package com.google.android.gms.drive;

import android.content.IntentSender;
import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.drive.internal.OpenFileIntentSenderRequest;
import com.google.android.gms.drive.internal.zzu;
import com.google.android.gms.drive.query.Filter;
import com.google.android.gms.drive.query.internal.FilterHolder;

/* JADX INFO: loaded from: classes3.dex */
public class OpenFileActivityBuilder {
    public static final String EXTRA_RESPONSE_DRIVE_ID = "response_drive_id";
    private String HP;
    private String[] HQ;
    private Filter HR;
    private DriveId HS;

    public IntentSender build(GoogleApiClient googleApiClient) {
        zzac.zza(googleApiClient.isConnected(), "Client must be connected");
        if (this.HQ == null) {
            this.HQ = new String[0];
        }
        if (this.HQ.length > 0 && this.HR != null) {
            throw new IllegalStateException("Cannot use a selection filter and set mimetypes simultaneously");
        }
        try {
            return ((zzu) googleApiClient.zza(Drive.fa)).zzbcd().zza(new OpenFileIntentSenderRequest(this.HP, this.HQ, this.HS, this.HR == null ? null : new FilterHolder(this.HR)));
        } catch (RemoteException e) {
            throw new RuntimeException("Unable to connect Drive Play Service", e);
        }
    }

    public OpenFileActivityBuilder setActivityStartFolder(DriveId driveId) {
        this.HS = (DriveId) zzac.zzy(driveId);
        return this;
    }

    public OpenFileActivityBuilder setActivityTitle(String str) {
        this.HP = (String) zzac.zzy(str);
        return this;
    }

    public OpenFileActivityBuilder setMimeType(String[] strArr) {
        zzac.zzb(strArr != null, "mimeTypes may not be null");
        this.HQ = strArr;
        return this;
    }

    public OpenFileActivityBuilder setSelectionFilter(Filter filter) {
        zzac.zzb(filter != null, "filter may not be null");
        zzac.zzb(com.google.android.gms.drive.query.internal.zzg.zza(filter) ? false : true, "FullTextSearchFilter cannot be used as a selection filter");
        this.HR = filter;
        return this;
    }
}
