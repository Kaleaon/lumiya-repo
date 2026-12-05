package com.google.android.gms.internal;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzapq implements zzaou {
    private final zzapb bkM;
    private final boolean bmB;

    private final class zza<K, V> extends zzaot<Map<K, V>> {
        private final zzaot<K> bmC;
        private final zzaot<V> bmD;
        private final zzapg<? extends Map<K, V>> bmt;

        public zza(zzaob zzaobVar, Type type, zzaot<K> zzaotVar, Type type2, zzaot<V> zzaotVar2, zzapg<? extends Map<K, V>> zzapgVar) {
            this.bmC = new zzapv(zzaobVar, zzaotVar, type);
            this.bmD = new zzapv(zzaobVar, zzaotVar2, type2);
            this.bmt = zzapgVar;
        }

        private String zze(zzaoh zzaohVar) {
            if (!zzaohVar.aU()) {
                if (zzaohVar.aV()) {
                    return "null";
                }
                throw new AssertionError();
            }
            zzaon zzaonVarAY = zzaohVar.aY();
            if (zzaonVarAY.bb()) {
                return String.valueOf(zzaonVarAY.aQ());
            }
            if (zzaonVarAY.ba()) {
                return Boolean.toString(zzaonVarAY.getAsBoolean());
            }
            if (zzaonVarAY.bc()) {
                return zzaonVarAY.aR();
            }
            throw new AssertionError();
        }

        @Override // com.google.android.gms.internal.zzaot
        public void zza(zzaqa zzaqaVar, Map<K, V> map) throws IOException {
            int i = 0;
            if (map == null) {
                zzaqaVar.bx();
                return;
            }
            if (!zzapq.this.bmB) {
                zzaqaVar.bv();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    zzaqaVar.zzus(String.valueOf(entry.getKey()));
                    this.bmD.zza(zzaqaVar, entry.getValue());
                }
                zzaqaVar.bw();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            boolean z = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                zzaoh zzaohVarZzco = this.bmC.zzco(entry2.getKey());
                arrayList.add(zzaohVarZzco);
                arrayList2.add(entry2.getValue());
                z = (zzaohVarZzco.aS() || zzaohVarZzco.aT()) | z;
            }
            if (!z) {
                zzaqaVar.bv();
                while (i < arrayList.size()) {
                    zzaqaVar.zzus(zze((zzaoh) arrayList.get(i)));
                    this.bmD.zza(zzaqaVar, (V) arrayList2.get(i));
                    i++;
                }
                zzaqaVar.bw();
                return;
            }
            zzaqaVar.bt();
            while (i < arrayList.size()) {
                zzaqaVar.bt();
                zzapi.zzb((zzaoh) arrayList.get(i), zzaqaVar);
                this.bmD.zza(zzaqaVar, (V) arrayList2.get(i));
                zzaqaVar.bu();
                i++;
            }
            zzaqaVar.bu();
        }

        @Override // com.google.android.gms.internal.zzaot
        /* JADX INFO: renamed from: zzl, reason: merged with bridge method [inline-methods] */
        public Map<K, V> zzb(zzapy zzapyVar) throws IOException {
            zzapz zzapzVarBn = zzapyVar.bn();
            if (zzapzVarBn == zzapz.NULL) {
                zzapyVar.nextNull();
                return null;
            }
            Map<K, V> mapBg = this.bmt.bg();
            if (zzapzVarBn != zzapz.BEGIN_ARRAY) {
                zzapyVar.beginObject();
                while (zzapyVar.hasNext()) {
                    zzapd.blQ.zzi(zzapyVar);
                    K kZzb = this.bmC.zzb(zzapyVar);
                    if (mapBg.put(kZzb, this.bmD.zzb(zzapyVar)) != null) {
                        String strValueOf = String.valueOf(kZzb);
                        throw new zzaoq(new StringBuilder(String.valueOf(strValueOf).length() + 15).append("duplicate key: ").append(strValueOf).toString());
                    }
                }
                zzapyVar.endObject();
                return mapBg;
            }
            zzapyVar.beginArray();
            while (zzapyVar.hasNext()) {
                zzapyVar.beginArray();
                K kZzb2 = this.bmC.zzb(zzapyVar);
                if (mapBg.put(kZzb2, this.bmD.zzb(zzapyVar)) != null) {
                    String strValueOf2 = String.valueOf(kZzb2);
                    throw new zzaoq(new StringBuilder(String.valueOf(strValueOf2).length() + 15).append("duplicate key: ").append(strValueOf2).toString());
                }
                zzapyVar.endArray();
            }
            zzapyVar.endArray();
            return mapBg;
        }
    }

    public zzapq(zzapb zzapbVar, boolean z) {
        this.bkM = zzapbVar;
        this.bmB = z;
    }

    private zzaot<?> zza(zzaob zzaobVar, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? zzapw.bmX : zzaobVar.zza(zzapx.zzl(type));
    }

    @Override // com.google.android.gms.internal.zzaou
    public <T> zzaot<T> zza(zzaob zzaobVar, zzapx<T> zzapxVar) {
        Type typeBz = zzapxVar.bz();
        if (!Map.class.isAssignableFrom(zzapxVar.by())) {
            return null;
        }
        Type[] typeArrZzb = zzapa.zzb(typeBz, zzapa.zzf(typeBz));
        return new zza(zzaobVar, typeArrZzb[0], zza(zzaobVar, typeArrZzb[0]), typeArrZzb[1], zzaobVar.zza(zzapx.zzl(typeArrZzb[1])), this.bkM.zzb(zzapxVar));
    }
}
