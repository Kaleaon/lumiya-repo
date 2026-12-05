package com.google.android.gms.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzarg implements Cloneable {
    private static final zzarh bqx = new zzarh();
    private zzarh[] bqA;
    private boolean bqy;
    private int[] bqz;
    private int mSize;

    zzarg() {
        this(10);
    }

    zzarg(int i) {
        this.bqy = false;
        int iIdealIntArraySize = idealIntArraySize(i);
        this.bqz = new int[iIdealIntArraySize];
        this.bqA = new zzarh[iIdealIntArraySize];
        this.mSize = 0;
    }

    private int idealByteArraySize(int i) {
        for (int i2 = 4; i2 < 32; i2++) {
            if (i <= (1 << i2) - 12) {
                return (1 << i2) - 12;
            }
        }
        return i;
    }

    private int idealIntArraySize(int i) {
        return idealByteArraySize(i * 4) / 4;
    }

    private boolean zza(int[] iArr, int[] iArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (iArr[i2] != iArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    private boolean zza(zzarh[] zzarhVarArr, zzarh[] zzarhVarArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (!zzarhVarArr[i2].equals(zzarhVarArr2[i2])) {
                return false;
            }
        }
        return true;
    }

    private int zzahs(int i) {
        int i2 = 0;
        int i3 = this.mSize - 1;
        while (i2 <= i3) {
            int i4 = (i2 + i3) >>> 1;
            int i5 = this.bqz[i4];
            if (i5 < i) {
                i2 = i4 + 1;
            } else {
                if (i5 <= i) {
                    return i4;
                }
                i3 = i4 - 1;
            }
        }
        return i2 ^ (-1);
    }

    /* JADX INFO: renamed from: cR, reason: merged with bridge method [inline-methods] */
    public final zzarg clone() {
        int size = size();
        zzarg zzargVar = new zzarg(size);
        System.arraycopy(this.bqz, 0, zzargVar.bqz, 0, size);
        for (int i = 0; i < size; i++) {
            if (this.bqA[i] != null) {
                zzargVar.bqA[i] = (zzarh) this.bqA[i].clone();
            }
        }
        zzargVar.mSize = size;
        return zzargVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzarg)) {
            return false;
        }
        zzarg zzargVar = (zzarg) obj;
        if (size() != zzargVar.size()) {
            return false;
        }
        return zza(this.bqz, zzargVar.bqz, this.mSize) && zza(this.bqA, zzargVar.bqA, this.mSize);
    }

    public int hashCode() {
        int iHashCode = 17;
        for (int i = 0; i < this.mSize; i++) {
            iHashCode = (((iHashCode * 31) + this.bqz[i]) * 31) + this.bqA[i].hashCode();
        }
        return iHashCode;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    int size() {
        return this.mSize;
    }

    void zza(int i, zzarh zzarhVar) {
        int iZzahs = zzahs(i);
        if (iZzahs >= 0) {
            this.bqA[iZzahs] = zzarhVar;
            return;
        }
        int i2 = iZzahs ^ (-1);
        if (i2 < this.mSize && this.bqA[i2] == bqx) {
            this.bqz[i2] = i;
            this.bqA[i2] = zzarhVar;
            return;
        }
        if (this.mSize >= this.bqz.length) {
            int iIdealIntArraySize = idealIntArraySize(this.mSize + 1);
            int[] iArr = new int[iIdealIntArraySize];
            zzarh[] zzarhVarArr = new zzarh[iIdealIntArraySize];
            System.arraycopy(this.bqz, 0, iArr, 0, this.bqz.length);
            System.arraycopy(this.bqA, 0, zzarhVarArr, 0, this.bqA.length);
            this.bqz = iArr;
            this.bqA = zzarhVarArr;
        }
        if (this.mSize - i2 != 0) {
            System.arraycopy(this.bqz, i2, this.bqz, i2 + 1, this.mSize - i2);
            System.arraycopy(this.bqA, i2, this.bqA, i2 + 1, this.mSize - i2);
        }
        this.bqz[i2] = i;
        this.bqA[i2] = zzarhVar;
        this.mSize++;
    }

    zzarh zzahq(int i) {
        int iZzahs = zzahs(i);
        if (iZzahs < 0 || this.bqA[iZzahs] == bqx) {
            return null;
        }
        return this.bqA[iZzahs];
    }

    zzarh zzahr(int i) {
        return this.bqA[i];
    }
}
