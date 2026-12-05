package com.google.android.gms.internal;

import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes3.dex */
final class zzapv<T> extends zzaot<T> {
    private final zzaot<T> bkU;
    private final zzaob bmQ;
    private final Type bmR;

    zzapv(zzaob zzaobVar, zzaot<T> zzaotVar, Type type) {
        this.bmQ = zzaobVar;
        this.bkU = zzaotVar;
        this.bmR = type;
    }

    private Type zzb(Type type, Object obj) {
        if (obj != null) {
            return (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) ? obj.getClass() : type;
        }
        return type;
    }

    @Override // com.google.android.gms.internal.zzaot
    public void zza(zzaqa zzaqaVar, T t) throws IOException {
        zzaot<T> zzaotVarZza = this.bkU;
        Type typeZzb = zzb(this.bmR, t);
        if (typeZzb != this.bmR) {
            zzaotVarZza = this.bmQ.zza(zzapx.zzl(typeZzb));
            if ((zzaotVarZza instanceof zzaps.zza) && !(this.bkU instanceof zzaps.zza)) {
                zzaotVarZza = this.bkU;
            }
        }
        zzaotVarZza.zza(zzaqaVar, t);
    }

    @Override // com.google.android.gms.internal.zzaot
    public T zzb(zzapy zzapyVar) throws IOException {
        return this.bkU.zzb(zzapyVar);
    }
}
