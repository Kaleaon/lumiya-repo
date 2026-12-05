package com.google.android.gms.internal;

import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzapo extends zzapy {
    private static final Reader bmu = new Reader() { // from class: com.google.android.gms.internal.zzapo.1
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            throw new AssertionError();
        }
    };
    private static final Object bmv = new Object();
    private final List<Object> bmw;

    public zzapo(zzaoh zzaohVar) {
        super(bmu);
        this.bmw = new ArrayList();
        this.bmw.add(zzaohVar);
    }

    private Object bo() {
        return this.bmw.get(this.bmw.size() - 1);
    }

    private Object bp() {
        return this.bmw.remove(this.bmw.size() - 1);
    }

    private void zza(zzapz zzapzVar) throws IOException {
        if (bn() != zzapzVar) {
            String strValueOf = String.valueOf(zzapzVar);
            String strValueOf2 = String.valueOf(bn());
            throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 18 + String.valueOf(strValueOf2).length()).append("Expected ").append(strValueOf).append(" but was ").append(strValueOf2).toString());
        }
    }

    @Override // com.google.android.gms.internal.zzapy
    public void beginArray() throws IOException {
        zza(zzapz.BEGIN_ARRAY);
        this.bmw.add(((zzaoe) bo()).iterator());
    }

    @Override // com.google.android.gms.internal.zzapy
    public void beginObject() throws IOException {
        zza(zzapz.BEGIN_OBJECT);
        this.bmw.add(((zzaok) bo()).entrySet().iterator());
    }

    @Override // com.google.android.gms.internal.zzapy
    public zzapz bn() throws IOException {
        if (this.bmw.isEmpty()) {
            return zzapz.END_DOCUMENT;
        }
        Object objBo = bo();
        if (objBo instanceof Iterator) {
            boolean z = this.bmw.get(this.bmw.size() - 2) instanceof zzaok;
            Iterator it = (Iterator) objBo;
            if (!it.hasNext()) {
                return z ? zzapz.END_OBJECT : zzapz.END_ARRAY;
            }
            if (z) {
                return zzapz.NAME;
            }
            this.bmw.add(it.next());
            return bn();
        }
        if (objBo instanceof zzaok) {
            return zzapz.BEGIN_OBJECT;
        }
        if (objBo instanceof zzaoe) {
            return zzapz.BEGIN_ARRAY;
        }
        if (!(objBo instanceof zzaon)) {
            if (objBo instanceof zzaoj) {
                return zzapz.NULL;
            }
            if (objBo == bmv) {
                throw new IllegalStateException("JsonReader is closed");
            }
            throw new AssertionError();
        }
        zzaon zzaonVar = (zzaon) objBo;
        if (zzaonVar.bc()) {
            return zzapz.STRING;
        }
        if (zzaonVar.ba()) {
            return zzapz.BOOLEAN;
        }
        if (zzaonVar.bb()) {
            return zzapz.NUMBER;
        }
        throw new AssertionError();
    }

    public void bq() throws IOException {
        zza(zzapz.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) bo()).next();
        this.bmw.add(entry.getValue());
        this.bmw.add(new zzaon((String) entry.getKey()));
    }

    @Override // com.google.android.gms.internal.zzapy, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.bmw.clear();
        this.bmw.add(bmv);
    }

    @Override // com.google.android.gms.internal.zzapy
    public void endArray() throws IOException {
        zza(zzapz.END_ARRAY);
        bp();
        bp();
    }

    @Override // com.google.android.gms.internal.zzapy
    public void endObject() throws IOException {
        zza(zzapz.END_OBJECT);
        bp();
        bp();
    }

    @Override // com.google.android.gms.internal.zzapy
    public boolean hasNext() throws IOException {
        zzapz zzapzVarBn = bn();
        return (zzapzVarBn == zzapz.END_OBJECT || zzapzVarBn == zzapz.END_ARRAY) ? false : true;
    }

    @Override // com.google.android.gms.internal.zzapy
    public boolean nextBoolean() throws IOException {
        zza(zzapz.BOOLEAN);
        return ((zzaon) bp()).getAsBoolean();
    }

    @Override // com.google.android.gms.internal.zzapy
    public double nextDouble() throws IOException {
        zzapz zzapzVarBn = bn();
        if (zzapzVarBn != zzapz.NUMBER && zzapzVarBn != zzapz.STRING) {
            String strValueOf = String.valueOf(zzapz.NUMBER);
            String strValueOf2 = String.valueOf(zzapzVarBn);
            throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 18 + String.valueOf(strValueOf2).length()).append("Expected ").append(strValueOf).append(" but was ").append(strValueOf2).toString());
        }
        double asDouble = ((zzaon) bo()).getAsDouble();
        if (!isLenient() && (Double.isNaN(asDouble) || Double.isInfinite(asDouble))) {
            throw new NumberFormatException(new StringBuilder(57).append("JSON forbids NaN and infinities: ").append(asDouble).toString());
        }
        bp();
        return asDouble;
    }

    @Override // com.google.android.gms.internal.zzapy
    public int nextInt() throws IOException {
        zzapz zzapzVarBn = bn();
        if (zzapzVarBn == zzapz.NUMBER || zzapzVarBn == zzapz.STRING) {
            int asInt = ((zzaon) bo()).getAsInt();
            bp();
            return asInt;
        }
        String strValueOf = String.valueOf(zzapz.NUMBER);
        String strValueOf2 = String.valueOf(zzapzVarBn);
        throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 18 + String.valueOf(strValueOf2).length()).append("Expected ").append(strValueOf).append(" but was ").append(strValueOf2).toString());
    }

    @Override // com.google.android.gms.internal.zzapy
    public long nextLong() throws IOException {
        zzapz zzapzVarBn = bn();
        if (zzapzVarBn == zzapz.NUMBER || zzapzVarBn == zzapz.STRING) {
            long asLong = ((zzaon) bo()).getAsLong();
            bp();
            return asLong;
        }
        String strValueOf = String.valueOf(zzapz.NUMBER);
        String strValueOf2 = String.valueOf(zzapzVarBn);
        throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 18 + String.valueOf(strValueOf2).length()).append("Expected ").append(strValueOf).append(" but was ").append(strValueOf2).toString());
    }

    @Override // com.google.android.gms.internal.zzapy
    public String nextName() throws IOException {
        zza(zzapz.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) bo()).next();
        this.bmw.add(entry.getValue());
        return (String) entry.getKey();
    }

    @Override // com.google.android.gms.internal.zzapy
    public void nextNull() throws IOException {
        zza(zzapz.NULL);
        bp();
    }

    @Override // com.google.android.gms.internal.zzapy
    public String nextString() throws IOException {
        zzapz zzapzVarBn = bn();
        if (zzapzVarBn == zzapz.STRING || zzapzVarBn == zzapz.NUMBER) {
            return ((zzaon) bp()).aR();
        }
        String strValueOf = String.valueOf(zzapz.STRING);
        String strValueOf2 = String.valueOf(zzapzVarBn);
        throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 18 + String.valueOf(strValueOf2).length()).append("Expected ").append(strValueOf).append(" but was ").append(strValueOf2).toString());
    }

    @Override // com.google.android.gms.internal.zzapy
    public void skipValue() throws IOException {
        if (bn() == zzapz.NAME) {
            nextName();
        } else {
            bp();
        }
    }

    @Override // com.google.android.gms.internal.zzapy
    public String toString() {
        return getClass().getSimpleName();
    }
}
