package com.google.android.gms.internal;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
class zzarh implements Cloneable {
    private zzarf<?, ?> bqB;
    private List<zzarm> bqC = new ArrayList();
    private Object value;

    zzarh() {
    }

    private byte[] toByteArray() throws IOException {
        byte[] bArr = new byte[zzx()];
        zza(zzard.zzbe(bArr));
        return bArr;
    }

    /* JADX INFO: renamed from: cS, reason: merged with bridge method [inline-methods] */
    public final zzarh clone() {
        int i = 0;
        zzarh zzarhVar = new zzarh();
        try {
            zzarhVar.bqB = this.bqB;
            if (this.bqC == null) {
                zzarhVar.bqC = null;
            } else {
                zzarhVar.bqC.addAll(this.bqC);
            }
            if (this.value != null) {
                if (this.value instanceof zzark) {
                    zzarhVar.value = (zzark) ((zzark) this.value).clone();
                } else if (this.value instanceof byte[]) {
                    zzarhVar.value = ((byte[]) this.value).clone();
                } else if (this.value instanceof byte[][]) {
                    byte[][] bArr = (byte[][]) this.value;
                    byte[][] bArr2 = new byte[bArr.length][];
                    zzarhVar.value = bArr2;
                    for (int i2 = 0; i2 < bArr.length; i2++) {
                        bArr2[i2] = (byte[]) bArr[i2].clone();
                    }
                } else if (this.value instanceof boolean[]) {
                    zzarhVar.value = ((boolean[]) this.value).clone();
                } else if (this.value instanceof int[]) {
                    zzarhVar.value = ((int[]) this.value).clone();
                } else if (this.value instanceof long[]) {
                    zzarhVar.value = ((long[]) this.value).clone();
                } else if (this.value instanceof float[]) {
                    zzarhVar.value = ((float[]) this.value).clone();
                } else if (this.value instanceof double[]) {
                    zzarhVar.value = ((double[]) this.value).clone();
                } else if (this.value instanceof zzark[]) {
                    zzark[] zzarkVarArr = (zzark[]) this.value;
                    zzark[] zzarkVarArr2 = new zzark[zzarkVarArr.length];
                    zzarhVar.value = zzarkVarArr2;
                    while (true) {
                        int i3 = i;
                        if (i3 >= zzarkVarArr.length) {
                            break;
                        }
                        zzarkVarArr2[i3] = (zzark) zzarkVarArr[i3].clone();
                        i = i3 + 1;
                    }
                }
            }
            return zzarhVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzarh)) {
            return false;
        }
        zzarh zzarhVar = (zzarh) obj;
        if (this.value == null || zzarhVar.value == null) {
            if (this.bqC != null && zzarhVar.bqC != null) {
                return this.bqC.equals(zzarhVar.bqC);
            }
            try {
                return Arrays.equals(toByteArray(), zzarhVar.toByteArray());
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }
        if (this.bqB != zzarhVar.bqB) {
            return false;
        }
        if (!this.bqB.bhd.isArray()) {
            return this.value.equals(zzarhVar.value);
        }
        if (this.value instanceof byte[]) {
            return Arrays.equals((byte[]) this.value, (byte[]) zzarhVar.value);
        }
        if (this.value instanceof int[]) {
            return Arrays.equals((int[]) this.value, (int[]) zzarhVar.value);
        }
        if (this.value instanceof long[]) {
            return Arrays.equals((long[]) this.value, (long[]) zzarhVar.value);
        }
        if (this.value instanceof float[]) {
            return Arrays.equals((float[]) this.value, (float[]) zzarhVar.value);
        }
        if (this.value instanceof double[]) {
            return Arrays.equals((double[]) this.value, (double[]) zzarhVar.value);
        }
        return this.value instanceof boolean[] ? Arrays.equals((boolean[]) this.value, (boolean[]) zzarhVar.value) : Arrays.deepEquals((Object[]) this.value, (Object[]) zzarhVar.value);
    }

    public int hashCode() {
        try {
            return Arrays.hashCode(toByteArray()) + 527;
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    void zza(zzard zzardVar) throws IOException {
        if (this.value != null) {
            this.bqB.zza(this.value, zzardVar);
            return;
        }
        Iterator<zzarm> it = this.bqC.iterator();
        while (it.hasNext()) {
            it.next().zza(zzardVar);
        }
    }

    void zza(zzarm zzarmVar) {
        this.bqC.add(zzarmVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    <T> T zzb(zzarf<?, T> zzarfVar) {
        if (this.value == null) {
            this.bqB = zzarfVar;
            this.value = zzarfVar.zzay(this.bqC);
            this.bqC = null;
        } else if (!this.bqB.equals(zzarfVar)) {
            throw new IllegalStateException("Tried to getExtension with a different Extension.");
        }
        return (T) this.value;
    }

    int zzx() {
        int iZzx = 0;
        if (this.value != null) {
            return this.bqB.zzcu(this.value);
        }
        Iterator<zzarm> it = this.bqC.iterator();
        while (true) {
            int i = iZzx;
            if (!it.hasNext()) {
                return i;
            }
            iZzx = it.next().zzx() + i;
        }
    }
}
