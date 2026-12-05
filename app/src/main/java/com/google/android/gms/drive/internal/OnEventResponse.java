package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.events.ChangeEvent;
import com.google.android.gms.drive.events.ChangesAvailableEvent;
import com.google.android.gms.drive.events.CompletionEvent;
import com.google.android.gms.drive.events.DriveEvent;
import com.google.android.gms.drive.events.QueryResultEventParcelable;
import com.google.android.gms.drive.events.TransferProgressEvent;
import com.google.android.gms.drive.events.TransferStateEvent;

/* JADX INFO: loaded from: classes3.dex */
public class OnEventResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<OnEventResponse> CREATOR = new zzax();
    final int DN;
    final ChangeEvent KQ;
    final CompletionEvent KR;
    final QueryResultEventParcelable KS;
    final ChangesAvailableEvent KT;
    final TransferStateEvent KU;
    final TransferProgressEvent KV;
    final int mVersionCode;

    OnEventResponse(int i, int i2, ChangeEvent changeEvent, CompletionEvent completionEvent, QueryResultEventParcelable queryResultEventParcelable, ChangesAvailableEvent changesAvailableEvent, TransferStateEvent transferStateEvent, TransferProgressEvent transferProgressEvent) {
        this.mVersionCode = i;
        this.DN = i2;
        this.KQ = changeEvent;
        this.KR = completionEvent;
        this.KS = queryResultEventParcelable;
        this.KT = changesAvailableEvent;
        this.KU = transferStateEvent;
        this.KV = transferProgressEvent;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzax.zza(this, parcel, i);
    }

    public DriveEvent zzbco() {
        switch (this.DN) {
            case 1:
                return this.KQ;
            case 2:
                return this.KR;
            case 3:
                return this.KS;
            case 4:
                return this.KT;
            case 5:
            case 6:
            default:
                throw new IllegalStateException(new StringBuilder(33).append("Unexpected event type ").append(this.DN).toString());
            case 7:
                return this.KU;
            case 8:
                return this.KV;
        }
    }
}
