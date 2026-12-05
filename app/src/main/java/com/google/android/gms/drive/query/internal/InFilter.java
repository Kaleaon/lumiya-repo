package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import com.google.android.gms.drive.metadata.SearchableCollectionMetadataField;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public class InFilter<T> extends AbstractFilter {
    public static final zzj CREATOR = new zzj();
    final MetadataBundle MS;
    private final com.google.android.gms.drive.metadata.zzb<T> Nf;
    final int mVersionCode;

    InFilter(int i, MetadataBundle metadataBundle) {
        this.mVersionCode = i;
        this.MS = metadataBundle;
        this.Nf = (com.google.android.gms.drive.metadata.zzb) zze.zza(metadataBundle);
    }

    public InFilter(SearchableCollectionMetadataField<T> searchableCollectionMetadataField, T t) {
        this(1, MetadataBundle.zzb(searchableCollectionMetadataField, Collections.singleton(t)));
    }

    public T getValue() {
        return (T) ((Collection) this.MS.zza(this.Nf)).iterator().next();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzj.zza(this, parcel, i);
    }

    @Override // com.google.android.gms.drive.query.Filter
    public <F> F zza(zzf<F> zzfVar) {
        return zzfVar.zzb(this.Nf, getValue());
    }
}
