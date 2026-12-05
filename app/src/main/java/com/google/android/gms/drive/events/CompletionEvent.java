package com.google.android.gms.drive.events;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.data.BitmapTeleporter;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.MetadataChangeSet;
import com.google.android.gms.drive.internal.zzap;
import com.google.android.gms.drive.internal.zzz;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;
import com.google.android.gms.internal.zzsp;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class CompletionEvent extends AbstractSafeParcelable implements ResourceEvent {
    public static final Parcelable.Creator<CompletionEvent> CREATOR = new zze();
    public static final int STATUS_CANCELED = 3;
    public static final int STATUS_CONFLICT = 2;
    public static final int STATUS_FAILURE = 1;
    public static final int STATUS_SUCCESS = 0;
    final DriveId Hi;
    final ParcelFileDescriptor Im;
    final ParcelFileDescriptor In;
    final MetadataBundle Io;
    final List<String> Ip;
    final IBinder Iq;
    private boolean Ir = false;
    private boolean Is = false;
    private boolean It = false;
    final String fs;
    final int mVersionCode;
    final int zzbqm;

    CompletionEvent(int i, DriveId driveId, String str, ParcelFileDescriptor parcelFileDescriptor, ParcelFileDescriptor parcelFileDescriptor2, MetadataBundle metadataBundle, List<String> list, int i2, IBinder iBinder) {
        this.mVersionCode = i;
        this.Hi = driveId;
        this.fs = str;
        this.Im = parcelFileDescriptor;
        this.In = parcelFileDescriptor2;
        this.Io = metadataBundle;
        this.Ip = list;
        this.zzbqm = i2;
        this.Iq = iBinder;
    }

    private void zzbbt() {
        if (this.It) {
            throw new IllegalStateException("Event has already been dismissed or snoozed.");
        }
    }

    private void zzz(boolean z) {
        zzbbt();
        this.It = true;
        com.google.android.gms.common.util.zzo.zza(this.Im);
        com.google.android.gms.common.util.zzo.zza(this.In);
        if (this.Io != null && this.Io.zzc(zzsp.Mk)) {
            ((BitmapTeleporter) this.Io.zza(zzsp.Mk)).release();
        }
        if (this.Iq == null) {
            String strValueOf = String.valueOf(z ? "snooze" : "dismiss");
            zzz.zzag("CompletionEvent", strValueOf.length() != 0 ? "No callback on ".concat(strValueOf) : new String("No callback on "));
            return;
        }
        try {
            zzap.zza.zzep(this.Iq).zzz(z);
        } catch (RemoteException e) {
            String str = z ? "snooze" : "dismiss";
            String strValueOf2 = String.valueOf(e);
            zzz.zzag("CompletionEvent", new StringBuilder(String.valueOf(str).length() + 21 + String.valueOf(strValueOf2).length()).append("RemoteException on ").append(str).append(": ").append(strValueOf2).toString());
        }
    }

    public void dismiss() {
        zzz(false);
    }

    public String getAccountName() {
        zzbbt();
        return this.fs;
    }

    public InputStream getBaseContentsInputStream() {
        zzbbt();
        if (this.Im == null) {
            return null;
        }
        if (this.Ir) {
            throw new IllegalStateException("getBaseInputStream() can only be called once per CompletionEvent instance.");
        }
        this.Ir = true;
        return new FileInputStream(this.Im.getFileDescriptor());
    }

    @Override // com.google.android.gms.drive.events.ResourceEvent
    public DriveId getDriveId() {
        zzbbt();
        return this.Hi;
    }

    public InputStream getModifiedContentsInputStream() {
        zzbbt();
        if (this.In == null) {
            return null;
        }
        if (this.Is) {
            throw new IllegalStateException("getModifiedInputStream() can only be called once per CompletionEvent instance.");
        }
        this.Is = true;
        return new FileInputStream(this.In.getFileDescriptor());
    }

    public MetadataChangeSet getModifiedMetadataChangeSet() {
        zzbbt();
        if (this.Io != null) {
            return new MetadataChangeSet(this.Io);
        }
        return null;
    }

    public int getStatus() {
        zzbbt();
        return this.zzbqm;
    }

    public List<String> getTrackingTags() {
        zzbbt();
        return new ArrayList(this.Ip);
    }

    @Override // com.google.android.gms.drive.events.DriveEvent
    public int getType() {
        return 2;
    }

    public void snooze() {
        zzz(true);
    }

    public String toString() {
        String string;
        if (this.Ip == null) {
            string = "<null>";
        } else {
            String strValueOf = String.valueOf(TextUtils.join("','", this.Ip));
            string = new StringBuilder(String.valueOf(strValueOf).length() + 2).append("'").append(strValueOf).append("'").toString();
        }
        return String.format(Locale.US, "CompletionEvent [id=%s, status=%s, trackingTag=%s]", this.Hi, Integer.valueOf(this.zzbqm), string);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zze.zza(this, parcel, i | 1);
    }
}
