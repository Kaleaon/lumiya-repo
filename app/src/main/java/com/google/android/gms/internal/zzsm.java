package com.google.android.gms.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzsm extends zzare<zzsm> {
    public long Lk;
    public long Ll;
    public long Lm;
    public int versionCode;

    public zzsm() {
        zzbcu();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzsm)) {
            return false;
        }
        zzsm zzsmVar = (zzsm) obj;
        if (this.versionCode != zzsmVar.versionCode || this.Lk != zzsmVar.Lk || this.Ll != zzsmVar.Ll || this.Lm != zzsmVar.Lm) {
            return false;
        }
        if (this.bqv == null || this.bqv.isEmpty()) {
            return zzsmVar.bqv == null || zzsmVar.bqv.isEmpty();
        }
        return this.bqv.equals(zzsmVar.bqv);
    }

    public int hashCode() {
        return ((this.bqv == null || this.bqv.isEmpty()) ? 0 : this.bqv.hashCode()) + ((((((((((getClass().getName().hashCode() + 527) * 31) + this.versionCode) * 31) + ((int) (this.Lk ^ (this.Lk >>> 32)))) * 31) + ((int) (this.Ll ^ (this.Ll >>> 32)))) * 31) + ((int) (this.Lm ^ (this.Lm >>> 32)))) * 31);
    }

    @Override // com.google.android.gms.internal.zzare, com.google.android.gms.internal.zzark
    public void zza(zzard zzardVar) throws IOException {
        zzardVar.zzae(1, this.versionCode);
        zzardVar.zzd(2, this.Lk);
        zzardVar.zzd(3, this.Ll);
        zzardVar.zzd(4, this.Lm);
        super.zza(zzardVar);
    }

    public zzsm zzbcu() {
        this.versionCode = 1;
        this.Lk = -1L;
        this.Ll = -1L;
        this.Lm = -1L;
        this.bqv = null;
        this.bqE = -1;
        return this;
    }

    @Override // com.google.android.gms.internal.zzark
    /* JADX INFO: renamed from: zzv, reason: merged with bridge method [inline-methods] */
    public zzsm zzb(zzarc zzarcVar) throws IOException {
        while (true) {
            int iCw = zzarcVar.cw();
            switch (iCw) {
                case 0:
                    break;
                case 8:
                    this.versionCode = zzarcVar.cA();
                    break;
                case 16:
                    this.Lk = zzarcVar.cE();
                    break;
                case 24:
                    this.Ll = zzarcVar.cE();
                    break;
                case 32:
                    this.Lm = zzarcVar.cE();
                    break;
                default:
                    if (!super.zza(zzarcVar, iCw)) {
                    }
                    break;
            }
        }
        return this;
    }

    @Override // com.google.android.gms.internal.zzare, com.google.android.gms.internal.zzark
    protected int zzx() {
        return super.zzx() + zzard.zzag(1, this.versionCode) + zzard.zzh(2, this.Lk) + zzard.zzh(3, this.Ll) + zzard.zzh(4, this.Lm);
    }
}
