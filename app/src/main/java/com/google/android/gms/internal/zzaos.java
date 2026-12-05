package com.google.android.gms.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzaos<T> extends zzaot<T> {
    private zzaot<T> bkU;
    private final zzaop<T> blj;
    private final zzaog<T> blk;
    private final zzaob bll;
    private final zzapx<T> blm;
    private final zzaou bln;

    private static class zza implements zzaou {
        private final zzaop<?> blj;
        private final zzaog<?> blk;
        private final zzapx<?> blo;
        private final boolean blp;
        private final Class<?> blq;

        private zza(Object obj, zzapx<?> zzapxVar, boolean z, Class<?> cls) {
            this.blj = obj instanceof zzaop ? (zzaop) obj : null;
            this.blk = obj instanceof zzaog ? (zzaog) obj : null;
            zzaoz.zzbs((this.blj == null && this.blk == null) ? false : true);
            this.blo = zzapxVar;
            this.blp = z;
            this.blq = cls;
        }

        @Override // com.google.android.gms.internal.zzaou
        public <T> zzaot<T> zza(zzaob zzaobVar, zzapx<T> zzapxVar) {
            boolean zIsAssignableFrom;
            if (this.blo != null) {
                zIsAssignableFrom = this.blo.equals(zzapxVar) || (this.blp && this.blo.bz() == zzapxVar.by());
            } else {
                zIsAssignableFrom = this.blq.isAssignableFrom(zzapxVar.by());
            }
            if (zIsAssignableFrom) {
                return new zzaos(this.blj, this.blk, zzaobVar, zzapxVar, this);
            }
            return null;
        }
    }

    private zzaos(zzaop<T> zzaopVar, zzaog<T> zzaogVar, zzaob zzaobVar, zzapx<T> zzapxVar, zzaou zzaouVar) {
        this.blj = zzaopVar;
        this.blk = zzaogVar;
        this.bll = zzaobVar;
        this.blm = zzapxVar;
        this.bln = zzaouVar;
    }

    private zzaot<T> bd() {
        zzaot<T> zzaotVar = this.bkU;
        if (zzaotVar != null) {
            return zzaotVar;
        }
        zzaot<T> zzaotVarZza = this.bll.zza(this.bln, this.blm);
        this.bkU = zzaotVarZza;
        return zzaotVarZza;
    }

    public static zzaou zza(zzapx<?> zzapxVar, Object obj) {
        return new zza(obj, zzapxVar, false, null);
    }

    public static zzaou zzb(zzapx<?> zzapxVar, Object obj) {
        return new zza(obj, zzapxVar, zzapxVar.bz() == zzapxVar.by(), null);
    }

    @Override // com.google.android.gms.internal.zzaot
    public void zza(zzaqa zzaqaVar, T t) throws IOException {
        if (this.blj == null) {
            bd().zza(zzaqaVar, t);
        } else if (t == null) {
            zzaqaVar.bx();
        } else {
            zzapi.zzb(this.blj.zza(t, this.blm.bz(), this.bll.bkS), zzaqaVar);
        }
    }

    @Override // com.google.android.gms.internal.zzaot
    public T zzb(zzapy zzapyVar) throws IOException {
        if (this.blk == null) {
            return bd().zzb(zzapyVar);
        }
        zzaoh zzaohVarZzh = zzapi.zzh(zzapyVar);
        if (zzaohVarZzh.aV()) {
            return null;
        }
        try {
            return this.blk.zzb(zzaohVarZzh, this.blm.bz(), this.bll.bkR);
        } catch (zzaol e) {
            throw e;
        } catch (Exception e2) {
            throw new zzaol(e2);
        }
    }
}
