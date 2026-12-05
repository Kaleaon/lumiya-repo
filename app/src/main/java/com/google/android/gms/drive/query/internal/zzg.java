package com.google.android.gms.drive.query.internal;

import com.google.android.gms.drive.metadata.MetadataField;
import com.google.android.gms.drive.query.Filter;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class zzg implements zzf<Boolean> {
    private Boolean Ne = false;

    private zzg() {
    }

    public static boolean zza(Filter filter) {
        if (filter == null) {
            return false;
        }
        return ((Boolean) filter.zza(new zzg())).booleanValue();
    }

    @Override // com.google.android.gms.drive.query.internal.zzf
    public /* synthetic */ Boolean zzb(com.google.android.gms.drive.metadata.zzb zzbVar, Object obj) {
        return zzc((com.google.android.gms.drive.metadata.zzb<Object>) zzbVar, obj);
    }

    @Override // com.google.android.gms.drive.query.internal.zzf
    /* JADX INFO: renamed from: zzbdq, reason: merged with bridge method [inline-methods] */
    public Boolean zzbdp() {
        return this.Ne;
    }

    @Override // com.google.android.gms.drive.query.internal.zzf
    /* JADX INFO: renamed from: zzbdr, reason: merged with bridge method [inline-methods] */
    public Boolean zzbdo() {
        return this.Ne;
    }

    public <T> Boolean zzc(com.google.android.gms.drive.metadata.zzb<T> zzbVar, T t) {
        return this.Ne;
    }

    @Override // com.google.android.gms.drive.query.internal.zzf
    /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public <T> Boolean zzb(Operator operator, MetadataField<T> metadataField, T t) {
        return this.Ne;
    }

    @Override // com.google.android.gms.drive.query.internal.zzf
    /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public Boolean zzb(Operator operator, List<Boolean> list) {
        return this.Ne;
    }

    @Override // com.google.android.gms.drive.query.internal.zzf
    /* JADX INFO: renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public Boolean zzab(Boolean bool) {
        return this.Ne;
    }

    @Override // com.google.android.gms.drive.query.internal.zzf
    /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public Boolean zze(MetadataField<?> metadataField) {
        return this.Ne;
    }

    @Override // com.google.android.gms.drive.query.internal.zzf
    /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public <T> Boolean zze(MetadataField<T> metadataField, T t) {
        return this.Ne;
    }

    @Override // com.google.android.gms.drive.query.internal.zzf
    /* JADX INFO: renamed from: zzjb, reason: merged with bridge method [inline-methods] */
    public Boolean zzja(String str) {
        if (!str.isEmpty()) {
            this.Ne = true;
        }
        return this.Ne;
    }
}
