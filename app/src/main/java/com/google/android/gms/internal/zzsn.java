package com.google.android.gms.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzsn extends zzare<zzsn> {
    public long Ll;
    public String Ln;
    public long Lo;
    public int Lp;
    public int versionCode;

    public zzsn() {
        zzbcv();
    }

    public static zzsn zzt(byte[] bArr) throws zzarj {
        return (zzsn) zzark.zza(new zzsn(), bArr);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzsn)) {
            return false;
        }
        zzsn zzsnVar = (zzsn) obj;
        if (this.versionCode != zzsnVar.versionCode) {
            return false;
        }
        if (this.Ln == null) {
            if (zzsnVar.Ln != null) {
                return false;
            }
        } else if (!this.Ln.equals(zzsnVar.Ln)) {
            return false;
        }
        if (this.Lo != zzsnVar.Lo || this.Ll != zzsnVar.Ll || this.Lp != zzsnVar.Lp) {
            return false;
        }
        if (this.bqv == null || this.bqv.isEmpty()) {
            return zzsnVar.bqv == null || zzsnVar.bqv.isEmpty();
        }
        return this.bqv.equals(zzsnVar.bqv);
    }

    public int hashCode() {
        int iHashCode = 0;
        int iHashCode2 = ((((((((this.Ln == null ? 0 : this.Ln.hashCode()) + ((((getClass().getName().hashCode() + 527) * 31) + this.versionCode) * 31)) * 31) + ((int) (this.Lo ^ (this.Lo >>> 32)))) * 31) + ((int) (this.Ll ^ (this.Ll >>> 32)))) * 31) + this.Lp) * 31;
        if (this.bqv != null && !this.bqv.isEmpty()) {
            iHashCode = this.bqv.hashCode();
        }
        return iHashCode2 + iHashCode;
    }

    @Override // com.google.android.gms.internal.zzare, com.google.android.gms.internal.zzark
    public void zza(zzard zzardVar) throws IOException {
        zzardVar.zzae(1, this.versionCode);
        zzardVar.zzr(2, this.Ln);
        zzardVar.zzd(3, this.Lo);
        zzardVar.zzd(4, this.Ll);
        if (this.Lp != -1) {
            zzardVar.zzae(5, this.Lp);
        }
        super.zza(zzardVar);
    }

    public zzsn zzbcv() {
        this.versionCode = 1;
        this.Ln = "";
        this.Lo = -1L;
        this.Ll = -1L;
        this.Lp = -1;
        this.bqv = null;
        this.bqE = -1;
        return this;
    }

    @Override // com.google.android.gms.internal.zzark
    /* JADX INFO: renamed from: zzw, reason: merged with bridge method [inline-methods] */
    public zzsn zzb(zzarc zzarcVar) throws IOException {
        while (true) {
            int iCw = zzarcVar.cw();
            switch (iCw) {
                case 0:
                    break;
                case 8:
                    this.versionCode = zzarcVar.cA();
                    break;
                case 18:
                    this.Ln = zzarcVar.readString();
                    break;
                case 24:
                    this.Lo = zzarcVar.cE();
                    break;
                case 32:
                    this.Ll = zzarcVar.cE();
                    break;
                case 40:
                    this.Lp = zzarcVar.cA();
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
        int iZzx = super.zzx() + zzard.zzag(1, this.versionCode) + zzard.zzs(2, this.Ln) + zzard.zzh(3, this.Lo) + zzard.zzh(4, this.Ll);
        return this.Lp != -1 ? iZzx + zzard.zzag(5, this.Lp) : iZzx;
    }
}
