package com.google.android.gms.internal;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import com.lumiyaviewer.lumiya.slproto.avatar.SLMoveEvents;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzarc {
    private int bql;
    private int bqm;
    private int bqn;
    private int bqo;
    private int bqp;
    private int bqr;
    private final byte[] buffer;
    private int bqq = Integer.MAX_VALUE;
    private int bqs = 64;
    private int bqt = SLMoveEvents.AGENT_CONTROL_TURN_RIGHT;

    private zzarc(byte[] bArr, int i, int i2) {
        this.buffer = bArr;
        this.bql = i;
        this.bqm = i + i2;
        this.bqo = i;
    }

    private void cJ() {
        this.bqm += this.bqn;
        int i = this.bqm;
        if (i <= this.bqq) {
            this.bqn = 0;
        } else {
            this.bqn = i - this.bqq;
            this.bqm -= this.bqn;
        }
    }

    public static int zzahb(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }

    public static zzarc zzb(byte[] bArr, int i, int i2) {
        return new zzarc(bArr, i, i2);
    }

    public static zzarc zzbd(byte[] bArr) {
        return zzb(bArr, 0, bArr.length);
    }

    public static long zzcv(long j) {
        return (j >>> 1) ^ (-(1 & j));
    }

    public int cA() throws IOException {
        return cF();
    }

    public long cB() throws IOException {
        return cI();
    }

    public boolean cC() throws IOException {
        return cF() != 0;
    }

    public int cD() throws IOException {
        return zzahb(cF());
    }

    public long cE() throws IOException {
        return zzcv(cG());
    }

    public int cF() throws IOException {
        byte bCM = cM();
        if (bCM >= 0) {
            return bCM;
        }
        int i = bCM & Ascii.DEL;
        byte bCM2 = cM();
        if (bCM2 >= 0) {
            return i | (bCM2 << 7);
        }
        int i2 = i | ((bCM2 & Ascii.DEL) << 7);
        byte bCM3 = cM();
        if (bCM3 >= 0) {
            return i2 | (bCM3 << Ascii.SO);
        }
        int i3 = i2 | ((bCM3 & Ascii.DEL) << 14);
        byte bCM4 = cM();
        if (bCM4 >= 0) {
            return i3 | (bCM4 << Ascii.NAK);
        }
        int i4 = i3 | ((bCM4 & Ascii.DEL) << 21);
        byte bCM5 = cM();
        int i5 = i4 | (bCM5 << Ascii.FS);
        if (bCM5 >= 0) {
            return i5;
        }
        for (int i6 = 0; i6 < 5; i6++) {
            if (cM() >= 0) {
                return i5;
            }
        }
        throw zzarj.cV();
    }

    public long cG() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte bCM = cM();
            j |= ((long) (bCM & Ascii.DEL)) << i;
            if ((bCM & 128) == 0) {
                return j;
            }
        }
        throw zzarj.cV();
    }

    public int cH() throws IOException {
        return (cM() & UnsignedBytes.MAX_VALUE) | ((cM() & UnsignedBytes.MAX_VALUE) << 8) | ((cM() & UnsignedBytes.MAX_VALUE) << 16) | ((cM() & UnsignedBytes.MAX_VALUE) << 24);
    }

    public long cI() throws IOException {
        byte bCM = cM();
        return ((((long) cM()) & 255) << 8) | (((long) bCM) & 255) | ((((long) cM()) & 255) << 16) | ((((long) cM()) & 255) << 24) | ((((long) cM()) & 255) << 32) | ((((long) cM()) & 255) << 40) | ((((long) cM()) & 255) << 48) | ((((long) cM()) & 255) << 56);
    }

    public int cK() {
        if (this.bqq == Integer.MAX_VALUE) {
            return -1;
        }
        return this.bqq - this.bqo;
    }

    public boolean cL() {
        return this.bqo == this.bqm;
    }

    public byte cM() throws IOException {
        if (this.bqo == this.bqm) {
            throw zzarj.cT();
        }
        byte[] bArr = this.buffer;
        int i = this.bqo;
        this.bqo = i + 1;
        return bArr[i];
    }

    public int cw() throws IOException {
        if (cL()) {
            this.bqp = 0;
            return 0;
        }
        this.bqp = cF();
        if (this.bqp == 0) {
            throw zzarj.cW();
        }
        return this.bqp;
    }

    public void cx() throws IOException {
        int iCw;
        do {
            iCw = cw();
            if (iCw == 0) {
                return;
            }
        } while (zzaha(iCw));
    }

    public long cy() throws IOException {
        return cG();
    }

    public long cz() throws IOException {
        return cG();
    }

    public int getPosition() {
        return this.bqo - this.bql;
    }

    public byte[] readBytes() throws IOException {
        int iCF = cF();
        if (iCF < 0) {
            throw zzarj.cU();
        }
        if (iCF == 0) {
            return zzarn.bqM;
        }
        if (iCF > this.bqm - this.bqo) {
            throw zzarj.cT();
        }
        byte[] bArr = new byte[iCF];
        System.arraycopy(this.buffer, this.bqo, bArr, 0, iCF);
        this.bqo = iCF + this.bqo;
        return bArr;
    }

    public double readDouble() throws IOException {
        return Double.longBitsToDouble(cI());
    }

    public float readFloat() throws IOException {
        return Float.intBitsToFloat(cH());
    }

    public String readString() throws IOException {
        int iCF = cF();
        if (iCF < 0) {
            throw zzarj.cU();
        }
        if (iCF > this.bqm - this.bqo) {
            throw zzarj.cT();
        }
        String str = new String(this.buffer, this.bqo, iCF, zzari.UTF_8);
        this.bqo = iCF + this.bqo;
        return str;
    }

    public void zza(zzark zzarkVar) throws IOException {
        int iCF = cF();
        if (this.bqr >= this.bqs) {
            throw zzarj.cZ();
        }
        int iZzahc = zzahc(iCF);
        this.bqr++;
        zzarkVar.zzb(this);
        zzagz(0);
        this.bqr--;
        zzahd(iZzahc);
    }

    public void zza(zzark zzarkVar, int i) throws IOException {
        if (this.bqr >= this.bqs) {
            throw zzarj.cZ();
        }
        this.bqr++;
        zzarkVar.zzb(this);
        zzagz(zzarn.zzaj(i, 4));
        this.bqr--;
    }

    public byte[] zzad(int i, int i2) {
        if (i2 == 0) {
            return zzarn.bqM;
        }
        byte[] bArr = new byte[i2];
        System.arraycopy(this.buffer, this.bql + i, bArr, 0, i2);
        return bArr;
    }

    public void zzagz(int i) throws zzarj {
        if (this.bqp != i) {
            throw zzarj.cX();
        }
    }

    public boolean zzaha(int i) throws IOException {
        switch (zzarn.zzaht(i)) {
            case 0:
                cA();
                return true;
            case 1:
                cI();
                return true;
            case 2:
                zzahf(cF());
                return true;
            case 3:
                cx();
                zzagz(zzarn.zzaj(zzarn.zzahu(i), 4));
                return true;
            case 4:
                return false;
            case 5:
                cH();
                return true;
            default:
                throw zzarj.cY();
        }
    }

    public int zzahc(int i) throws zzarj {
        if (i < 0) {
            throw zzarj.cU();
        }
        int i2 = this.bqo + i;
        int i3 = this.bqq;
        if (i2 > i3) {
            throw zzarj.cT();
        }
        this.bqq = i2;
        cJ();
        return i3;
    }

    public void zzahd(int i) {
        this.bqq = i;
        cJ();
    }

    public void zzahe(int i) {
        if (i > this.bqo - this.bql) {
            throw new IllegalArgumentException(new StringBuilder(50).append("Position ").append(i).append(" is beyond current ").append(this.bqo - this.bql).toString());
        }
        if (i < 0) {
            throw new IllegalArgumentException(new StringBuilder(24).append("Bad position ").append(i).toString());
        }
        this.bqo = this.bql + i;
    }

    public void zzahf(int i) throws IOException {
        if (i < 0) {
            throw zzarj.cU();
        }
        if (this.bqo + i > this.bqq) {
            zzahf(this.bqq - this.bqo);
            throw zzarj.cT();
        }
        if (i > this.bqm - this.bqo) {
            throw zzarj.cT();
        }
        this.bqo += i;
    }
}
