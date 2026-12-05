package com.google.android.gms.internal;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaom {
    public zzaoh zza(Reader reader) throws zzaoq, zzaoi {
        try {
            zzapy zzapyVar = new zzapy(reader);
            zzaoh zzaohVarZzh = zzh(zzapyVar);
            if (zzaohVarZzh.aV() || zzapyVar.bn() == zzapz.END_DOCUMENT) {
                return zzaohVarZzh;
            }
            throw new zzaoq("Did not consume the entire document.");
        } catch (zzaqb e) {
            throw new zzaoq(e);
        } catch (IOException e2) {
            throw new zzaoi(e2);
        } catch (NumberFormatException e3) {
            throw new zzaoq(e3);
        }
    }

    public zzaoh zzh(zzapy zzapyVar) throws zzaoq, zzaoi {
        boolean zIsLenient = zzapyVar.isLenient();
        zzapyVar.setLenient(true);
        try {
            try {
                zzaoh zzaohVarZzh = zzapi.zzh(zzapyVar);
                zzapyVar.setLenient(zIsLenient);
                return zzaohVarZzh;
            } catch (OutOfMemoryError e) {
                String strValueOf = String.valueOf(zzapyVar);
                throw new zzaol(new StringBuilder(String.valueOf(strValueOf).length() + 36).append("Failed parsing JSON source: ").append(strValueOf).append(" to Json").toString(), e);
            } catch (StackOverflowError e2) {
                String strValueOf2 = String.valueOf(zzapyVar);
                throw new zzaol(new StringBuilder(String.valueOf(strValueOf2).length() + 36).append("Failed parsing JSON source: ").append(strValueOf2).append(" to Json").toString(), e2);
            }
        } catch (Throwable th) {
            zzapyVar.setLenient(zIsLenient);
            throw th;
        }
    }

    public zzaoh zzuq(String str) throws zzaoq {
        return zza(new StringReader(str));
    }
}
