package com.google.android.gms.internal;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class zzarm {
    final byte[] avk;
    final int tag;

    zzarm(int i, byte[] bArr) {
        this.tag = i;
        this.avk = bArr;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzarm)) {
            return false;
        }
        zzarm zzarmVar = (zzarm) obj;
        return this.tag == zzarmVar.tag && Arrays.equals(this.avk, zzarmVar.avk);
    }

    public int hashCode() {
        return ((this.tag + 527) * 31) + Arrays.hashCode(this.avk);
    }

    void zza(zzard zzardVar) throws IOException {
        zzardVar.zzahm(this.tag);
        zzardVar.zzbh(this.avk);
    }

    int zzx() {
        return zzard.zzahn(this.tag) + 0 + this.avk.length;
    }
}
