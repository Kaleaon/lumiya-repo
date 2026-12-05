package com.google.android.gms.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzva {
    private static zzva Uw;
    private final zzux Ux = new zzux();
    private final zzuy Uy = new zzuy();

    static {
        zza(new zzva());
    }

    private zzva() {
    }

    protected static void zza(zzva zzvaVar) {
        synchronized (zzva.class) {
            Uw = zzvaVar;
        }
    }

    private static zzva zzbhl() {
        zzva zzvaVar;
        synchronized (zzva.class) {
            zzvaVar = Uw;
        }
        return zzvaVar;
    }

    public static zzux zzbhm() {
        return zzbhl().Ux;
    }

    public static zzuy zzbhn() {
        return zzbhl().Uy;
    }
}
