package com.google.android.gms.drive.metadata;

import android.os.Bundle;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zza<T> implements MetadataField<T> {
    private final String Lq;
    private final Set<String> Lr;
    private final Set<String> Ls;
    private final int Lt;

    protected zza(String str, int i) {
        this.Lq = (String) zzac.zzb(str, "fieldName");
        this.Lr = Collections.singleton(str);
        this.Ls = Collections.emptySet();
        this.Lt = i;
    }

    protected zza(String str, Collection<String> collection, Collection<String> collection2, int i) {
        this.Lq = (String) zzac.zzb(str, "fieldName");
        this.Lr = Collections.unmodifiableSet(new HashSet(collection));
        this.Ls = Collections.unmodifiableSet(new HashSet(collection2));
        this.Lt = i;
    }

    @Override // com.google.android.gms.drive.metadata.MetadataField
    public final String getName() {
        return this.Lq;
    }

    public String toString() {
        return this.Lq;
    }

    @Override // com.google.android.gms.drive.metadata.MetadataField
    public final T zza(DataHolder dataHolder, int i, int i2) {
        if (zzb(dataHolder, i, i2)) {
            return zzc(dataHolder, i, i2);
        }
        return null;
    }

    protected abstract void zza(Bundle bundle, T t);

    @Override // com.google.android.gms.drive.metadata.MetadataField
    public final void zza(DataHolder dataHolder, MetadataBundle metadataBundle, int i, int i2) {
        zzac.zzb(dataHolder, "dataHolder");
        zzac.zzb(metadataBundle, "bundle");
        if (zzb(dataHolder, i, i2)) {
            metadataBundle.zzc(this, zzc(dataHolder, i, i2));
        }
    }

    @Override // com.google.android.gms.drive.metadata.MetadataField
    public final void zza(T t, Bundle bundle) {
        zzac.zzb(bundle, "bundle");
        if (t == null) {
            bundle.putString(getName(), null);
        } else {
            zza(bundle, t);
        }
    }

    protected boolean zzb(DataHolder dataHolder, int i, int i2) {
        for (String str : this.Lr) {
            if (!dataHolder.zzhm(str) || dataHolder.zzi(str, i, i2)) {
                return false;
            }
        }
        return true;
    }

    public final Collection<String> zzbcx() {
        return this.Lr;
    }

    protected abstract T zzc(DataHolder dataHolder, int i, int i2);

    @Override // com.google.android.gms.drive.metadata.MetadataField
    public final T zzr(Bundle bundle) {
        zzac.zzb(bundle, "bundle");
        if (bundle.get(getName()) != null) {
            return zzs(bundle);
        }
        return null;
    }

    protected abstract T zzs(Bundle bundle);
}
