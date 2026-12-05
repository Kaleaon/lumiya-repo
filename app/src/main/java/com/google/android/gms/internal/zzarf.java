package com.google.android.gms.internal;

import com.google.android.gms.internal.zzare;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class zzarf<M extends zzare<M>, T> {
    protected final Class<T> bhd;
    protected final boolean bqw;
    public final int tag;
    protected final int type;

    private zzarf(int i, Class<T> cls, int i2, boolean z) {
        this.type = i;
        this.bhd = cls;
        this.tag = i2;
        this.bqw = z;
    }

    public static <M extends zzare<M>, T extends zzark> zzarf<M, T> zza(int i, Class<T> cls, long j) {
        return new zzarf<>(i, cls, (int) j, false);
    }

    private T zzaz(List<zzarm> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            zzarm zzarmVar = list.get(i);
            if (zzarmVar.avk.length != 0) {
                zza(zzarmVar, arrayList);
            }
        }
        int size = arrayList.size();
        if (size == 0) {
            return null;
        }
        T tCast = this.bhd.cast(Array.newInstance(this.bhd.getComponentType(), size));
        for (int i2 = 0; i2 < size; i2++) {
            Array.set(tCast, i2, arrayList.get(i2));
        }
        return tCast;
    }

    private T zzba(List<zzarm> list) {
        if (list.isEmpty()) {
            return null;
        }
        return this.bhd.cast(zzck(zzarc.zzbd(list.get(list.size() - 1).avk)));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzarf)) {
            return false;
        }
        zzarf zzarfVar = (zzarf) obj;
        return this.type == zzarfVar.type && this.bhd == zzarfVar.bhd && this.tag == zzarfVar.tag && this.bqw == zzarfVar.bqw;
    }

    public int hashCode() {
        return (this.bqw ? 1 : 0) + ((((((this.type + 1147) * 31) + this.bhd.hashCode()) * 31) + this.tag) * 31);
    }

    protected void zza(zzarm zzarmVar, List<Object> list) {
        list.add(zzck(zzarc.zzbd(zzarmVar.avk)));
    }

    void zza(Object obj, zzard zzardVar) throws IOException {
        if (this.bqw) {
            zzc(obj, zzardVar);
        } else {
            zzb(obj, zzardVar);
        }
    }

    final T zzay(List<zzarm> list) {
        if (list == null) {
            return null;
        }
        return this.bqw ? zzaz(list) : zzba(list);
    }

    protected void zzb(Object obj, zzard zzardVar) {
        try {
            zzardVar.zzahm(this.tag);
            switch (this.type) {
                case 10:
                    int iZzahu = zzarn.zzahu(this.tag);
                    zzardVar.zzb((zzark) obj);
                    zzardVar.zzai(iZzahu, 4);
                    return;
                case 11:
                    zzardVar.zzc((zzark) obj);
                    return;
                default:
                    throw new IllegalArgumentException(new StringBuilder(24).append("Unknown type ").append(this.type).toString());
            }
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    protected void zzc(Object obj, zzard zzardVar) {
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            Object obj2 = Array.get(obj, i);
            if (obj2 != null) {
                zzb(obj2, zzardVar);
            }
        }
    }

    protected Object zzck(zzarc zzarcVar) {
        Class componentType = this.bqw ? this.bhd.getComponentType() : this.bhd;
        try {
            switch (this.type) {
                case 10:
                    zzark zzarkVar = (zzark) componentType.newInstance();
                    zzarcVar.zza(zzarkVar, zzarn.zzahu(this.tag));
                    return zzarkVar;
                case 11:
                    zzark zzarkVar2 = (zzark) componentType.newInstance();
                    zzarcVar.zza(zzarkVar2);
                    return zzarkVar2;
                default:
                    throw new IllegalArgumentException(new StringBuilder(24).append("Unknown type ").append(this.type).toString());
            }
        } catch (IOException e) {
            throw new IllegalArgumentException("Error reading extension field", e);
        } catch (IllegalAccessException e2) {
            String strValueOf = String.valueOf(componentType);
            throw new IllegalArgumentException(new StringBuilder(String.valueOf(strValueOf).length() + 33).append("Error creating instance of class ").append(strValueOf).toString(), e2);
        } catch (InstantiationException e3) {
            String strValueOf2 = String.valueOf(componentType);
            throw new IllegalArgumentException(new StringBuilder(String.valueOf(strValueOf2).length() + 33).append("Error creating instance of class ").append(strValueOf2).toString(), e3);
        }
    }

    int zzcu(Object obj) {
        return this.bqw ? zzcv(obj) : zzcw(obj);
    }

    protected int zzcv(Object obj) {
        int iZzcw = 0;
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            if (Array.get(obj, i) != null) {
                iZzcw += zzcw(Array.get(obj, i));
            }
        }
        return iZzcw;
    }

    protected int zzcw(Object obj) {
        int iZzahu = zzarn.zzahu(this.tag);
        switch (this.type) {
            case 10:
                return zzard.zzb(iZzahu, (zzark) obj);
            case 11:
                return zzard.zzc(iZzahu, (zzark) obj);
            default:
                throw new IllegalArgumentException(new StringBuilder(24).append("Unknown type ").append(this.type).toString());
        }
    }
}
