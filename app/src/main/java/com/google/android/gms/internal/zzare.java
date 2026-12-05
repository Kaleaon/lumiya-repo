package com.google.android.gms.internal;

import com.google.android.gms.internal.zzare;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzare<M extends zzare<M>> extends zzark {
    protected zzarg bqv;

    @Override // com.google.android.gms.internal.zzark
    /* JADX INFO: renamed from: cP, reason: merged with bridge method [inline-methods] */
    public M clone() throws CloneNotSupportedException {
        M m = (M) super.clone();
        zzari.zza(this, m);
        return m;
    }

    @Override // com.google.android.gms.internal.zzark
    /* JADX INFO: renamed from: cQ */
    public /* synthetic */ zzark clone() throws CloneNotSupportedException {
        return (zzare) clone();
    }

    public final <T> T zza(zzarf<M, T> zzarfVar) {
        zzarh zzarhVarZzahq;
        if (this.bqv == null || (zzarhVarZzahq = this.bqv.zzahq(zzarn.zzahu(zzarfVar.tag))) == null) {
            return null;
        }
        return (T) zzarhVarZzahq.zzb(zzarfVar);
    }

    @Override // com.google.android.gms.internal.zzark
    public void zza(zzard zzardVar) throws IOException {
        if (this.bqv == null) {
            return;
        }
        for (int i = 0; i < this.bqv.size(); i++) {
            this.bqv.zzahr(i).zza(zzardVar);
        }
    }

    protected final boolean zza(zzarc zzarcVar, int i) throws IOException {
        int position = zzarcVar.getPosition();
        if (!zzarcVar.zzaha(i)) {
            return false;
        }
        int iZzahu = zzarn.zzahu(i);
        zzarm zzarmVar = new zzarm(i, zzarcVar.zzad(position, zzarcVar.getPosition() - position));
        zzarh zzarhVarZzahq = null;
        if (this.bqv == null) {
            this.bqv = new zzarg();
        } else {
            zzarhVarZzahq = this.bqv.zzahq(iZzahu);
        }
        if (zzarhVarZzahq == null) {
            zzarhVarZzahq = new zzarh();
            this.bqv.zza(iZzahu, zzarhVarZzahq);
        }
        zzarhVarZzahq.zza(zzarmVar);
        return true;
    }

    @Override // com.google.android.gms.internal.zzark
    protected int zzx() {
        if (this.bqv == null) {
            return 0;
        }
        int iZzx = 0;
        for (int i = 0; i < this.bqv.size(); i++) {
            iZzx += this.bqv.zzahr(i).zzx();
        }
        return iZzx;
    }
}
