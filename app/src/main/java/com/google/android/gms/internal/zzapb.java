package com.google.android.gms.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes3.dex */
public final class zzapb {
    private final Map<Type, zzaod<?>> bkY;

    public zzapb(Map<Type, zzaod<?>> map) {
        this.bkY = map;
    }

    private <T> zzapg<T> zzc(final Type type, Class<? super T> cls) {
        if (!Collection.class.isAssignableFrom(cls)) {
            if (!Map.class.isAssignableFrom(cls)) {
                return null;
            }
            if (SortedMap.class.isAssignableFrom(cls)) {
                return new zzapg<T>() { // from class: com.google.android.gms.internal.zzapb.12
                    @Override // com.google.android.gms.internal.zzapg
                    public T bg() {
                        return (T) new TreeMap();
                    }
                };
            }
            return (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(zzapx.zzl(((ParameterizedType) type).getActualTypeArguments()[0]).by())) ? new zzapg<T>() { // from class: com.google.android.gms.internal.zzapb.3
                @Override // com.google.android.gms.internal.zzapg
                public T bg() {
                    return (T) new zzapf();
                }
            } : new zzapg<T>() { // from class: com.google.android.gms.internal.zzapb.2
                @Override // com.google.android.gms.internal.zzapg
                public T bg() {
                    return (T) new LinkedHashMap();
                }
            };
        }
        if (SortedSet.class.isAssignableFrom(cls)) {
            return new zzapg<T>() { // from class: com.google.android.gms.internal.zzapb.7
                @Override // com.google.android.gms.internal.zzapg
                public T bg() {
                    return (T) new TreeSet();
                }
            };
        }
        if (EnumSet.class.isAssignableFrom(cls)) {
            return new zzapg<T>() { // from class: com.google.android.gms.internal.zzapb.8
                @Override // com.google.android.gms.internal.zzapg
                public T bg() {
                    if (!(type instanceof ParameterizedType)) {
                        String strValueOf = String.valueOf(type.toString());
                        throw new zzaoi(strValueOf.length() != 0 ? "Invalid EnumSet type: ".concat(strValueOf) : new String("Invalid EnumSet type: "));
                    }
                    Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                    if (type2 instanceof Class) {
                        return (T) EnumSet.noneOf((Class) type2);
                    }
                    String strValueOf2 = String.valueOf(type.toString());
                    throw new zzaoi(strValueOf2.length() != 0 ? "Invalid EnumSet type: ".concat(strValueOf2) : new String("Invalid EnumSet type: "));
                }
            };
        }
        if (Set.class.isAssignableFrom(cls)) {
            return new zzapg<T>() { // from class: com.google.android.gms.internal.zzapb.9
                @Override // com.google.android.gms.internal.zzapg
                public T bg() {
                    return (T) new LinkedHashSet();
                }
            };
        }
        return Queue.class.isAssignableFrom(cls) ? new zzapg<T>() { // from class: com.google.android.gms.internal.zzapb.10
            @Override // com.google.android.gms.internal.zzapg
            public T bg() {
                return (T) new LinkedList();
            }
        } : new zzapg<T>() { // from class: com.google.android.gms.internal.zzapb.11
            @Override // com.google.android.gms.internal.zzapg
            public T bg() {
                return (T) new ArrayList();
            }
        };
    }

    private <T> zzapg<T> zzd(final Type type, final Class<? super T> cls) {
        return new zzapg<T>() { // from class: com.google.android.gms.internal.zzapb.4
            private final zzapj blB = zzapj.bl();

            @Override // com.google.android.gms.internal.zzapg
            public T bg() {
                try {
                    return (T) this.blB.zzf(cls);
                } catch (Exception e) {
                    String strValueOf = String.valueOf(type);
                    throw new RuntimeException(new StringBuilder(String.valueOf(strValueOf).length() + 116).append("Unable to invoke no-args constructor for ").append(strValueOf).append(". ").append("Register an InstanceCreator with Gson for this type may fix this problem.").toString(), e);
                }
            }
        };
    }

    private <T> zzapg<T> zzl(Class<? super T> cls) {
        try {
            final Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return new zzapg<T>() { // from class: com.google.android.gms.internal.zzapb.6
                @Override // com.google.android.gms.internal.zzapg
                public T bg() {
                    try {
                        return (T) declaredConstructor.newInstance(null);
                    } catch (IllegalAccessException e) {
                        throw new AssertionError(e);
                    } catch (InstantiationException e2) {
                        String strValueOf = String.valueOf(declaredConstructor);
                        throw new RuntimeException(new StringBuilder(String.valueOf(strValueOf).length() + 30).append("Failed to invoke ").append(strValueOf).append(" with no args").toString(), e2);
                    } catch (InvocationTargetException e3) {
                        String strValueOf2 = String.valueOf(declaredConstructor);
                        throw new RuntimeException(new StringBuilder(String.valueOf(strValueOf2).length() + 30).append("Failed to invoke ").append(strValueOf2).append(" with no args").toString(), e3.getTargetException());
                    }
                }
            };
        } catch (NoSuchMethodException e) {
            return null;
        }
    }

    public String toString() {
        return this.bkY.toString();
    }

    public <T> zzapg<T> zzb(zzapx<T> zzapxVar) {
        final Type typeBz = zzapxVar.bz();
        Class<? super T> clsBy = zzapxVar.by();
        final zzaod<?> zzaodVar = this.bkY.get(typeBz);
        if (zzaodVar != null) {
            return new zzapg<T>() { // from class: com.google.android.gms.internal.zzapb.1
                @Override // com.google.android.gms.internal.zzapg
                public T bg() {
                    return (T) zzaodVar.zza(typeBz);
                }
            };
        }
        final zzaod<?> zzaodVar2 = this.bkY.get(clsBy);
        if (zzaodVar2 != null) {
            return new zzapg<T>() { // from class: com.google.android.gms.internal.zzapb.5
                @Override // com.google.android.gms.internal.zzapg
                public T bg() {
                    return (T) zzaodVar2.zza(typeBz);
                }
            };
        }
        zzapg<T> zzapgVarZzl = zzl(clsBy);
        if (zzapgVarZzl != null) {
            return zzapgVarZzl;
        }
        zzapg<T> zzapgVarZzc = zzc(typeBz, clsBy);
        return zzapgVarZzc == null ? zzd(typeBz, clsBy) : zzapgVarZzc;
    }
}
