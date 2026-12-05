package com.google.android.gms.drive.metadata.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zzab;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.drive.metadata.CustomPropertyKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class AppVisibleCustomProperties extends AbstractSafeParcelable implements ReflectedParcelable, Iterable<CustomProperty> {
    public static final Parcelable.Creator<AppVisibleCustomProperties> CREATOR = new com.google.android.gms.drive.metadata.internal.zza();
    public static final AppVisibleCustomProperties Lv = new zza().zzbcz();
    final List<CustomProperty> Lw;
    final int mVersionCode;

    public static class zza {
        private final Map<CustomPropertyKey, CustomProperty> Lx = new HashMap();

        public zza zza(CustomPropertyKey customPropertyKey, String str) {
            zzac.zzb(customPropertyKey, "key");
            this.Lx.put(customPropertyKey, new CustomProperty(customPropertyKey, str));
            return this;
        }

        public zza zza(CustomProperty customProperty) {
            zzac.zzb(customProperty, "property");
            this.Lx.put(customProperty.zzbda(), customProperty);
            return this;
        }

        public AppVisibleCustomProperties zzbcz() {
            return new AppVisibleCustomProperties(this.Lx.values());
        }
    }

    AppVisibleCustomProperties(int i, Collection<CustomProperty> collection) {
        this.mVersionCode = i;
        zzac.zzy(collection);
        this.Lw = new ArrayList(collection);
    }

    private AppVisibleCustomProperties(Collection<CustomProperty> collection) {
        this(1, collection);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        return zzbcy().equals(((AppVisibleCustomProperties) obj).zzbcy());
    }

    public int hashCode() {
        return zzab.hashCode(this.Lw);
    }

    @Override // java.lang.Iterable
    public Iterator<CustomProperty> iterator() {
        return this.Lw.iterator();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        com.google.android.gms.drive.metadata.internal.zza.zza(this, parcel, i);
    }

    public Map<CustomPropertyKey, String> zzbcy() {
        HashMap map = new HashMap(this.Lw.size());
        for (CustomProperty customProperty : this.Lw) {
            map.put(customProperty.zzbda(), customProperty.getValue());
        }
        return Collections.unmodifiableMap(map);
    }
}
