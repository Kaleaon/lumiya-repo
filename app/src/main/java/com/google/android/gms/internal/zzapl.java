package com.google.android.gms.internal;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzapl implements zzaou {
    private final zzapb bkM;

    private static final class zza<E> extends zzaot<Collection<E>> {
        private final zzaot<E> bms;
        private final zzapg<? extends Collection<E>> bmt;

        public zza(zzaob zzaobVar, Type type, zzaot<E> zzaotVar, zzapg<? extends Collection<E>> zzapgVar) {
            this.bms = new zzapv(zzaobVar, zzaotVar, type);
            this.bmt = zzapgVar;
        }

        @Override // com.google.android.gms.internal.zzaot
        public void zza(zzaqa zzaqaVar, Collection<E> collection) throws IOException {
            if (collection == null) {
                zzaqaVar.bx();
                return;
            }
            zzaqaVar.bt();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.bms.zza(zzaqaVar, it.next());
            }
            zzaqaVar.bu();
        }

        @Override // com.google.android.gms.internal.zzaot
        /* JADX INFO: renamed from: zzj, reason: merged with bridge method [inline-methods] */
        public Collection<E> zzb(zzapy zzapyVar) throws IOException {
            if (zzapyVar.bn() == zzapz.NULL) {
                zzapyVar.nextNull();
                return null;
            }
            Collection<E> collectionBg = this.bmt.bg();
            zzapyVar.beginArray();
            while (zzapyVar.hasNext()) {
                collectionBg.add(this.bms.zzb(zzapyVar));
            }
            zzapyVar.endArray();
            return collectionBg;
        }
    }

    public zzapl(zzapb zzapbVar) {
        this.bkM = zzapbVar;
    }

    @Override // com.google.android.gms.internal.zzaou
    public <T> zzaot<T> zza(zzaob zzaobVar, zzapx<T> zzapxVar) {
        Type typeBz = zzapxVar.bz();
        Class<? super T> clsBy = zzapxVar.by();
        if (!Collection.class.isAssignableFrom(clsBy)) {
            return null;
        }
        Type typeZza = zzapa.zza(typeBz, (Class<?>) clsBy);
        return new zza(zzaobVar, typeZza, zzaobVar.zza(zzapx.zzl(typeZza)), this.bkM.zzb(zzapxVar));
    }
}
