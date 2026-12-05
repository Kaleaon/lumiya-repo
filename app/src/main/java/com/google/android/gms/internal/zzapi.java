package com.google.android.gms.internal;

import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes3.dex */
public final class zzapi {

    private static final class zza extends Writer {
        private final Appendable bmi;
        private final C0039zza bmj;

        /* JADX INFO: renamed from: com.google.android.gms.internal.zzapi$zza$zza, reason: collision with other inner class name */
        static class C0039zza implements CharSequence {
            char[] bmk;

            C0039zza() {
            }

            @Override // java.lang.CharSequence
            public char charAt(int i) {
                return this.bmk[i];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.bmk.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i, int i2) {
                return new String(this.bmk, i, i2 - i);
            }
        }

        private zza(Appendable appendable) {
            this.bmj = new C0039zza();
            this.bmi = appendable;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(int i) throws IOException {
            this.bmi.append((char) i);
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) throws IOException {
            this.bmj.bmk = cArr;
            this.bmi.append(this.bmj, i, i + i2);
        }
    }

    public static Writer zza(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new zza(appendable);
    }

    public static void zzb(zzaoh zzaohVar, zzaqa zzaqaVar) throws IOException {
        zzapw.bnH.zza(zzaqaVar, zzaohVar);
    }

    public static zzaoh zzh(zzapy zzapyVar) throws zzaol {
        boolean z = true;
        try {
            zzapyVar.bn();
            z = false;
            return zzapw.bnH.zzb(zzapyVar);
        } catch (zzaqb e) {
            throw new zzaoq(e);
        } catch (EOFException e2) {
            if (z) {
                return zzaoj.bld;
            }
            throw new zzaoq(e2);
        } catch (IOException e3) {
            throw new zzaoi(e3);
        } catch (NumberFormatException e4) {
            throw new zzaoq(e4);
        }
    }
}
