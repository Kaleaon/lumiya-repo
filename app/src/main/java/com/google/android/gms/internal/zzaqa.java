package com.google.android.gms.internal;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes3.dex */
public class zzaqa implements Closeable, Flushable {
    private static final String[] bov = new String[128];
    private static final String[] bow;
    private boolean bkN;
    private boolean bkO;
    private boolean bnY;
    private int[] bog = new int[32];
    private int boh = 0;
    private String box;
    private String boy;
    private final Writer out;
    private String separator;

    static {
        for (int i = 0; i <= 31; i++) {
            bov[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        bov[34] = "\\\"";
        bov[92] = "\\\\";
        bov[9] = "\\t";
        bov[8] = "\\b";
        bov[10] = "\\n";
        bov[13] = "\\r";
        bov[12] = "\\f";
        bow = (String[]) bov.clone();
        bow[60] = "\\u003c";
        bow[62] = "\\u003e";
        bow[38] = "\\u0026";
        bow[61] = "\\u003d";
        bow[39] = "\\u0027";
    }

    public zzaqa(Writer writer) {
        zzagw(6);
        this.separator = ":";
        this.bkN = true;
        if (writer == null) {
            throw new NullPointerException("out == null");
        }
        this.out = writer;
    }

    private int bL() {
        if (this.boh == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        return this.bog[this.boh - 1];
    }

    private void bM() throws IOException {
        if (this.boy != null) {
            bO();
            zzuw(this.boy);
            this.boy = null;
        }
    }

    private void bN() throws IOException {
        if (this.box == null) {
            return;
        }
        this.out.write("\n");
        int i = this.boh;
        for (int i2 = 1; i2 < i; i2++) {
            this.out.write(this.box);
        }
    }

    private void bO() throws IOException {
        int iBL = bL();
        if (iBL == 5) {
            this.out.write(44);
        } else if (iBL != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        bN();
        zzagy(4);
    }

    private void zzagw(int i) {
        if (this.boh == this.bog.length) {
            int[] iArr = new int[this.boh * 2];
            System.arraycopy(this.bog, 0, iArr, 0, this.boh);
            this.bog = iArr;
        }
        int[] iArr2 = this.bog;
        int i2 = this.boh;
        this.boh = i2 + 1;
        iArr2[i2] = i;
    }

    private void zzagy(int i) {
        this.bog[this.boh - 1] = i;
    }

    private zzaqa zzc(int i, int i2, String str) throws IOException {
        int iBL = bL();
        if (iBL != i2 && iBL != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.boy != null) {
            String strValueOf = String.valueOf(this.boy);
            throw new IllegalStateException(strValueOf.length() != 0 ? "Dangling name: ".concat(strValueOf) : new String("Dangling name: "));
        }
        this.boh--;
        if (iBL == i2) {
            bN();
        }
        this.out.write(str);
        return this;
    }

    private void zzdj(boolean z) throws IOException {
        switch (bL()) {
            case 1:
                zzagy(2);
                bN();
                return;
            case 2:
                this.out.append(',');
                bN();
                return;
            case 3:
            case 5:
            default:
                throw new IllegalStateException("Nesting problem.");
            case 4:
                this.out.append((CharSequence) this.separator);
                zzagy(5);
                return;
            case 6:
                break;
            case 7:
                if (!this.bnY) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
                break;
        }
        if (!this.bnY && !z) {
            throw new IllegalStateException("JSON must start with an array or an object.");
        }
        zzagy(7);
    }

    private zzaqa zzq(int i, String str) throws IOException {
        zzdj(true);
        zzagw(i);
        this.out.write(str);
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    private void zzuw(String str) throws IOException {
        String str2;
        int i = 0;
        String[] strArr = this.bkO ? bow : bov;
        this.out.write("\"");
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i < i2) {
                        this.out.write(str, i, i2 - i);
                    }
                    this.out.write(str2);
                    i = i2 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                    this.out.write(str, i, i2 - i);
                }
                this.out.write(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            this.out.write(str, i, length - i);
        }
        this.out.write("\"");
    }

    public final boolean bJ() {
        return this.bkO;
    }

    public final boolean bK() {
        return this.bkN;
    }

    public zzaqa bt() throws IOException {
        bM();
        return zzq(1, "[");
    }

    public zzaqa bu() throws IOException {
        return zzc(1, 2, "]");
    }

    public zzaqa bv() throws IOException {
        bM();
        return zzq(3, "{");
    }

    public zzaqa bw() throws IOException {
        return zzc(3, 5, "}");
    }

    public zzaqa bx() throws IOException {
        if (this.boy == null) {
            zzdj(false);
            this.out.write("null");
        } else if (this.bkN) {
            bM();
            zzdj(false);
            this.out.write("null");
        } else {
            this.boy = null;
        }
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.out.close();
        int i = this.boh;
        if (i > 1 || (i == 1 && this.bog[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.boh = 0;
    }

    public void flush() throws IOException {
        if (this.boh == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.out.flush();
    }

    public boolean isLenient() {
        return this.bnY;
    }

    public final void setIndent(String str) {
        if (str.length() == 0) {
            this.box = null;
            this.separator = ":";
        } else {
            this.box = str;
            this.separator = ": ";
        }
    }

    public final void setLenient(boolean z) {
        this.bnY = z;
    }

    public zzaqa zza(Number number) throws IOException {
        if (number == null) {
            return bx();
        }
        bM();
        String string = number.toString();
        if (!this.bnY && (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            String strValueOf = String.valueOf(number);
            throw new IllegalArgumentException(new StringBuilder(String.valueOf(strValueOf).length() + 39).append("Numeric values must be finite, but was ").append(strValueOf).toString());
        }
        zzdj(false);
        this.out.append((CharSequence) string);
        return this;
    }

    public zzaqa zzcu(long j) throws IOException {
        bM();
        zzdj(false);
        this.out.write(Long.toString(j));
        return this;
    }

    public zzaqa zzdf(boolean z) throws IOException {
        bM();
        zzdj(false);
        this.out.write(z ? "true" : "false");
        return this;
    }

    public final void zzdh(boolean z) {
        this.bkO = z;
    }

    public final void zzdi(boolean z) {
        this.bkN = z;
    }

    public zzaqa zzus(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.boy != null) {
            throw new IllegalStateException();
        }
        if (this.boh == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.boy = str;
        return this;
    }

    public zzaqa zzut(String str) throws IOException {
        if (str == null) {
            return bx();
        }
        bM();
        zzdj(false);
        zzuw(str);
        return this;
    }
}
