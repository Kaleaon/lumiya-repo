package com.google.android.gms.internal;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzapk<E> extends zzaot<Object> {
    public static final zzaou bmp = new zzaou() { // from class: com.google.android.gms.internal.zzapk.1
        @Override // com.google.android.gms.internal.zzaou
        public <T> zzaot<T> zza(zzaob zzaobVar, zzapx<T> zzapxVar) {
            Type typeBz = zzapxVar.bz();
            if (!(typeBz instanceof GenericArrayType) && (!(typeBz instanceof Class) || !((Class) typeBz).isArray())) {
                return null;
            }
            Type typeZzh = zzapa.zzh(typeBz);
            return new zzapk(zzaobVar, zzaobVar.zza(zzapx.zzl(typeZzh)), zzapa.zzf(typeZzh));
        }
    };
    private final Class<E> bmq;
    private final zzaot<E> bmr;

    public zzapk(zzaob zzaobVar, zzaot<E> zzaotVar, Class<E> cls) {
        this.bmr = new zzapv(zzaobVar, zzaotVar, cls);
        this.bmq = cls;
    }

    @Override // com.google.android.gms.internal.zzaot
    public void zza(zzaqa zzaqaVar, Object obj) throws IOException {
        if (obj == null) {
            zzaqaVar.bx();
            return;
        }
        zzaqaVar.bt();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.bmr.zza(zzaqaVar, (E) Array.get(obj, i));
        }
        zzaqaVar.bu();
    }

    @Override // com.google.android.gms.internal.zzaot
    public Object zzb(zzapy zzapyVar) throws IOException {
        if (zzapyVar.bn() == zzapz.NULL) {
            zzapyVar.nextNull();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        zzapyVar.beginArray();
        while (zzapyVar.hasNext()) {
            arrayList.add(this.bmr.zzb(zzapyVar));
        }
        zzapyVar.endArray();
        Object objNewInstance = Array.newInstance((Class<?>) this.bmq, arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            Array.set(objNewInstance, i, arrayList.get(i));
        }
        return objNewInstance;
    }
}
