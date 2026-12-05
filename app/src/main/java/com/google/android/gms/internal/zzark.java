package com.google.android.gms.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzark {
    protected volatile int bqE = -1;

    public static final <T extends zzark> T zza(T t, byte[] bArr) throws zzarj {
        return (T) zzb(t, bArr, 0, bArr.length);
    }

    public static final void zza(zzark zzarkVar, byte[] bArr, int i, int i2) {
        try {
            zzard zzardVarZzc = zzard.zzc(bArr, i, i2);
            zzarkVar.zza(zzardVarZzc);
            zzardVarZzc.cO();
        } catch (IOException e) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public static final <T extends zzark> T zzb(T t, byte[] bArr, int i, int i2) throws zzarj {
        try {
            zzarc zzarcVarZzb = zzarc.zzb(bArr, i, i2);
            t.zzb(zzarcVarZzb);
            zzarcVarZzb.zzagz(0);
            return t;
        } catch (zzarj e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).");
        }
    }

    public static final byte[] zzf(zzark zzarkVar) {
        byte[] bArr = new byte[zzarkVar.db()];
        zza(zzarkVar, bArr, 0, bArr.length);
        return bArr;
    }

    @Override // 
    /* JADX INFO: renamed from: cQ, reason: merged with bridge method [inline-methods] */
    public zzark clone() throws CloneNotSupportedException {
        return (zzark) super.clone();
    }

    public int da() {
        if (this.bqE < 0) {
            db();
        }
        return this.bqE;
    }

    public int db() {
        int iZzx = zzx();
        this.bqE = iZzx;
        return iZzx;
    }

    public String toString() {
        return zzarl.zzg(this);
    }

    public void zza(zzard zzardVar) throws IOException {
    }

    public abstract zzark zzb(zzarc zzarcVar) throws IOException;

    protected int zzx() {
        return 0;
    }
}
