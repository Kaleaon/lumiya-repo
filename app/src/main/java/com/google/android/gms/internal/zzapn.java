package com.google.android.gms.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzapn implements zzaou {
    private final zzapb bkM;

    public zzapn(zzapb zzapbVar) {
        this.bkM = zzapbVar;
    }

    static zzaot<?> zza(zzapb zzapbVar, zzaob zzaobVar, zzapx<?> zzapxVar, zzaov zzaovVar) {
        Class<?> clsValue = zzaovVar.value();
        if (zzaot.class.isAssignableFrom(clsValue)) {
            return (zzaot) zzapbVar.zzb(zzapx.zzr(clsValue)).bg();
        }
        if (zzaou.class.isAssignableFrom(clsValue)) {
            return ((zzaou) zzapbVar.zzb(zzapx.zzr(clsValue)).bg()).zza(zzaobVar, zzapxVar);
        }
        throw new IllegalArgumentException("@JsonAdapter value must be TypeAdapter or TypeAdapterFactory reference.");
    }

    @Override // com.google.android.gms.internal.zzaou
    public <T> zzaot<T> zza(zzaob zzaobVar, zzapx<T> zzapxVar) {
        zzaov zzaovVar = (zzaov) zzapxVar.by().getAnnotation(zzaov.class);
        if (zzaovVar == null) {
            return null;
        }
        return (zzaot<T>) zza(this.bkM, zzaobVar, zzapxVar, zzaovVar);
    }
}
