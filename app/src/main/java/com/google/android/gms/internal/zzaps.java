package com.google.android.gms.internal;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaps implements zzaou {
    private final zzapb bkM;
    private final zzapc bkV;
    private final zzaoa bkX;

    public static final class zza<T> extends zzaot<T> {
        private final Map<String, zzb> bmM;
        private final zzapg<T> bmt;

        private zza(zzapg<T> zzapgVar, Map<String, zzb> map) {
            this.bmt = zzapgVar;
            this.bmM = map;
        }

        @Override // com.google.android.gms.internal.zzaot
        public void zza(zzaqa zzaqaVar, T t) throws IOException {
            if (t == null) {
                zzaqaVar.bx();
                return;
            }
            zzaqaVar.bv();
            try {
                for (zzb zzbVar : this.bmM.values()) {
                    if (zzbVar.zzct(t)) {
                        zzaqaVar.zzus(zzbVar.name);
                        zzbVar.zza(zzaqaVar, t);
                    }
                }
                zzaqaVar.bw();
            } catch (IllegalAccessException e) {
                throw new AssertionError();
            }
        }

        @Override // com.google.android.gms.internal.zzaot
        public T zzb(zzapy zzapyVar) throws IOException {
            if (zzapyVar.bn() == zzapz.NULL) {
                zzapyVar.nextNull();
                return null;
            }
            T tBg = this.bmt.bg();
            try {
                zzapyVar.beginObject();
                while (zzapyVar.hasNext()) {
                    zzb zzbVar = this.bmM.get(zzapyVar.nextName());
                    if (zzbVar == null || !zzbVar.bmO) {
                        zzapyVar.skipValue();
                    } else {
                        zzbVar.zza(zzapyVar, tBg);
                    }
                }
                zzapyVar.endObject();
                return tBg;
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (IllegalStateException e2) {
                throw new zzaoq(e2);
            }
        }
    }

    static abstract class zzb {
        final boolean bmN;
        final boolean bmO;
        final String name;

        protected zzb(String str, boolean z, boolean z2) {
            this.name = str;
            this.bmN = z;
            this.bmO = z2;
        }

        abstract void zza(zzapy zzapyVar, Object obj) throws IllegalAccessException, IOException;

        abstract void zza(zzaqa zzaqaVar, Object obj) throws IllegalAccessException, IOException;

        abstract boolean zzct(Object obj) throws IllegalAccessException, IOException;
    }

    public zzaps(zzapb zzapbVar, zzaoa zzaoaVar, zzapc zzapcVar) {
        this.bkM = zzapbVar;
        this.bkX = zzaoaVar;
        this.bkV = zzapcVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public zzaot<?> zza(zzaob zzaobVar, Field field, zzapx<?> zzapxVar) {
        zzaot<?> zzaotVarZza;
        zzaov zzaovVar = (zzaov) field.getAnnotation(zzaov.class);
        return (zzaovVar == null || (zzaotVarZza = zzapn.zza(this.bkM, zzaobVar, zzapxVar, zzaovVar)) == null) ? zzaobVar.zza(zzapxVar) : zzaotVarZza;
    }

    private zzb zza(final zzaob zzaobVar, final Field field, String str, final zzapx<?> zzapxVar, boolean z, boolean z2) {
        final boolean zZzk = zzaph.zzk(zzapxVar.by());
        return new zzb(str, z, z2) { // from class: com.google.android.gms.internal.zzaps.1
            final zzaot<?> bmG;

            {
                this.bmG = zzaps.this.zza(zzaobVar, field, (zzapx<?>) zzapxVar);
            }

            @Override // com.google.android.gms.internal.zzaps.zzb
            void zza(zzapy zzapyVar, Object obj) throws IllegalAccessException, IOException {
                Object objZzb = this.bmG.zzb(zzapyVar);
                if (objZzb == null && zZzk) {
                    return;
                }
                field.set(obj, objZzb);
            }

            @Override // com.google.android.gms.internal.zzaps.zzb
            void zza(zzaqa zzaqaVar, Object obj) throws IllegalAccessException, IOException {
                new zzapv(zzaobVar, this.bmG, zzapxVar.bz()).zza(zzaqaVar, field.get(obj));
            }

            @Override // com.google.android.gms.internal.zzaps.zzb
            public boolean zzct(Object obj) throws IllegalAccessException, IOException {
                return this.bmN && field.get(obj) != obj;
            }
        };
    }

    static List<String> zza(zzaoa zzaoaVar, Field field) {
        zzaow zzaowVar = (zzaow) field.getAnnotation(zzaow.class);
        LinkedList linkedList = new LinkedList();
        if (zzaowVar == null) {
            linkedList.add(zzaoaVar.zzc(field));
        } else {
            linkedList.add(zzaowVar.value());
            String[] strArrBe = zzaowVar.be();
            for (String str : strArrBe) {
                linkedList.add(str);
            }
        }
        return linkedList;
    }

    private Map<String, zzb> zza(zzaob zzaobVar, zzapx<?> zzapxVar, Class<?> cls) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        Type typeBz = zzapxVar.bz();
        while (cls != Object.class) {
            for (Field field : cls.getDeclaredFields()) {
                boolean zZza = zza(field, true);
                boolean zZza2 = zza(field, false);
                if (zZza || zZza2) {
                    field.setAccessible(true);
                    Type typeZza = zzapa.zza(zzapxVar.bz(), cls, field.getGenericType());
                    List<String> listZzd = zzd(field);
                    zzb zzbVar = null;
                    int i = 0;
                    while (i < listZzd.size()) {
                        String str = listZzd.get(i);
                        if (i != 0) {
                            zZza = false;
                        }
                        zzb zzbVar2 = (zzb) linkedHashMap.put(str, zza(zzaobVar, field, str, zzapx.zzl(typeZza), zZza, zZza2));
                        if (zzbVar != null) {
                            zzbVar2 = zzbVar;
                        }
                        i++;
                        zzbVar = zzbVar2;
                    }
                    if (zzbVar != null) {
                        String strValueOf = String.valueOf(typeBz);
                        String str2 = zzbVar.name;
                        throw new IllegalArgumentException(new StringBuilder(String.valueOf(strValueOf).length() + 37 + String.valueOf(str2).length()).append(strValueOf).append(" declares multiple JSON fields named ").append(str2).toString());
                    }
                }
            }
            zzapxVar = zzapx.zzl(zzapa.zza(zzapxVar.bz(), cls, cls.getGenericSuperclass()));
            cls = zzapxVar.by();
        }
        return linkedHashMap;
    }

    static boolean zza(Field field, boolean z, zzapc zzapcVar) {
        return (zzapcVar.zza(field.getType(), z) || zzapcVar.zza(field, z)) ? false : true;
    }

    private List<String> zzd(Field field) {
        return zza(this.bkX, field);
    }

    @Override // com.google.android.gms.internal.zzaou
    public <T> zzaot<T> zza(zzaob zzaobVar, zzapx<T> zzapxVar) {
        Class<? super T> clsBy = zzapxVar.by();
        if (Object.class.isAssignableFrom(clsBy)) {
            return new zza(this.bkM.zzb(zzapxVar), zza(zzaobVar, (zzapx<?>) zzapxVar, (Class<?>) clsBy));
        }
        return null;
    }

    public boolean zza(Field field, boolean z) {
        return zza(field, z, this.bkV);
    }
}
