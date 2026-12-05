package com.google.android.gms.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzso extends zzare<zzso> {
    public long Ll;
    public long Lo;

    public zzso() {
        zzbcw();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzso)) {
            return false;
        }
        zzso zzsoVar = (zzso) obj;
        if (this.Lo != zzsoVar.Lo || this.Ll != zzsoVar.Ll) {
            return false;
        }
        if (this.bqv == null || this.bqv.isEmpty()) {
            return zzsoVar.bqv == null || zzsoVar.bqv.isEmpty();
        }
        return this.bqv.equals(zzsoVar.bqv);
    }

    public int hashCode() {
        return ((this.bqv == null || this.bqv.isEmpty()) ? 0 : this.bqv.hashCode()) + ((((((getClass().getName().hashCode() + 527) * 31) + ((int) (this.Lo ^ (this.Lo >>> 32)))) * 31) + ((int) (this.Ll ^ (this.Ll >>> 32)))) * 31);
    }

    @Override // com.google.android.gms.internal.zzare, com.google.android.gms.internal.zzark
    public void zza(zzard zzardVar) throws IOException {
        zzardVar.zzd(1, this.Lo);
        zzardVar.zzd(2, this.Ll);
        super.zza(zzardVar);
    }

    public zzso zzbcw() {
        this.Lo = -1L;
        this.Ll = -1L;
        this.bqv = null;
        this.bqE = -1;
        return this;
    }

    @Override // com.google.android.gms.internal.zzare, com.google.android.gms.internal.zzark
    protected int zzx() {
        return super.zzx() + zzard.zzh(1, this.Lo) + zzard.zzh(2, this.Ll);
    }

    @Override // com.google.android.gms.internal.zzark
    /* JADX INFO: renamed from: zzx, reason: merged with bridge method [inline-methods] */
    public zzso zzb(zzarc zzarcVar) throws IOException {
        while (true) {
            int iCw = zzarcVar.cw();
            switch (iCw) {
                case 0:
                    break;
                case 8:
                    this.Lo = zzarcVar.cE();
                    break;
                case 16:
                    this.Ll = zzarcVar.cE();
                    break;
                default:
                    if (!super.zza(zzarcVar, iCw)) {
                    }
                    break;
            }
        }
        return this;
    }
}
