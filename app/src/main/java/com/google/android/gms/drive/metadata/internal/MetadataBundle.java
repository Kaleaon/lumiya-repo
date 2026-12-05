package com.google.android.gms.drive.metadata.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.BitmapTeleporter;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zzab;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.drive.internal.zzz;
import com.google.android.gms.drive.metadata.MetadataField;
import com.google.android.gms.internal.zzsp;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class MetadataBundle extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<MetadataBundle> CREATOR = new zzh();
    final Bundle LB;
    final int mVersionCode;

    MetadataBundle(int i, Bundle bundle) {
        this.mVersionCode = i;
        this.LB = (Bundle) zzac.zzy(bundle);
        this.LB.setClassLoader(getClass().getClassLoader());
        ArrayList arrayList = new ArrayList();
        for (String str : this.LB.keySet()) {
            if (zze.zzit(str) == null) {
                arrayList.add(str);
                String strValueOf = String.valueOf(str);
                zzz.zzaf("MetadataBundle", strValueOf.length() != 0 ? "Ignored unknown metadata field in bundle: ".concat(strValueOf) : new String("Ignored unknown metadata field in bundle: "));
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.LB.remove((String) it.next());
        }
    }

    private MetadataBundle(Bundle bundle) {
        this(1, bundle);
    }

    public static <T> MetadataBundle zzb(MetadataField<T> metadataField, T t) {
        MetadataBundle metadataBundleZzbdd = zzbdd();
        metadataBundleZzbdd.zzc(metadataField, t);
        return metadataBundleZzbdd;
    }

    public static MetadataBundle zzbdd() {
        return new MetadataBundle(new Bundle());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MetadataBundle)) {
            return false;
        }
        MetadataBundle metadataBundle = (MetadataBundle) obj;
        Set<String> setKeySet = this.LB.keySet();
        if (!setKeySet.equals(metadataBundle.LB.keySet())) {
            return false;
        }
        for (String str : setKeySet) {
            if (!zzab.equal(this.LB.get(str), metadataBundle.LB.get(str))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = 1;
        Iterator<String> it = this.LB.keySet().iterator();
        while (true) {
            int i = iHashCode;
            if (!it.hasNext()) {
                return i;
            }
            iHashCode = this.LB.get(it.next()).hashCode() + (i * 31);
        }
    }

    public void setContext(Context context) {
        BitmapTeleporter bitmapTeleporter = (BitmapTeleporter) zza(zzsp.Mk);
        if (bitmapTeleporter != null) {
            bitmapTeleporter.zzd(context.getCacheDir());
        }
    }

    public String toString() {
        String strValueOf = String.valueOf(this.LB);
        return new StringBuilder(String.valueOf(strValueOf).length() + 24).append("MetadataBundle [values=").append(strValueOf).append("]").toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzh.zza(this, parcel, i);
    }

    public <T> T zza(MetadataField<T> metadataField) {
        return metadataField.zzr(this.LB);
    }

    public MetadataBundle zzbde() {
        return new MetadataBundle(new Bundle(this.LB));
    }

    public Set<MetadataField<?>> zzbdf() {
        HashSet hashSet = new HashSet();
        Iterator<String> it = this.LB.keySet().iterator();
        while (it.hasNext()) {
            hashSet.add(zze.zzit(it.next()));
        }
        return hashSet;
    }

    public <T> void zzc(MetadataField<T> metadataField, T t) {
        if (zze.zzit(metadataField.getName()) == null) {
            String strValueOf = String.valueOf(metadataField.getName());
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Unregistered field: ".concat(strValueOf) : new String("Unregistered field: "));
        }
        metadataField.zza(t, this.LB);
    }

    public boolean zzc(MetadataField<?> metadataField) {
        return this.LB.containsKey(metadataField.getName());
    }
}
