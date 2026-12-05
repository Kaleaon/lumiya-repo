package com.google.android.gms.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes3.dex */
public final class zzsu {
    private static zzsv Ow;
    private final Context OD;
    private static final zzb.zza Ox = new zzb.zza() { // from class: com.google.android.gms.internal.zzsu.1
        @Override // com.google.android.gms.internal.zzsu.zzb.zza
        public int zzaa(Context context, String str) {
            return zzsu.zzaa(context, str);
        }

        @Override // com.google.android.gms.internal.zzsu.zzb.zza
        public int zzc(Context context, String str, boolean z) {
            return zzsu.zzc(context, str, z);
        }
    };
    public static final zzb Oy = new zzb() { // from class: com.google.android.gms.internal.zzsu.2
        @Override // com.google.android.gms.internal.zzsu.zzb
        public zzb.C0046zzb zza(Context context, String str, zzb.zza zzaVar) {
            zzb.C0046zzb c0046zzb = new zzb.C0046zzb();
            c0046zzb.OG = zzaVar.zzc(context, str, true);
            if (c0046zzb.OG != 0) {
                c0046zzb.OH = 1;
            } else {
                c0046zzb.OF = zzaVar.zzaa(context, str);
                if (c0046zzb.OF != 0) {
                    c0046zzb.OH = -1;
                }
            }
            return c0046zzb;
        }
    };
    public static final zzb Oz = new zzb() { // from class: com.google.android.gms.internal.zzsu.3
        @Override // com.google.android.gms.internal.zzsu.zzb
        public zzb.C0046zzb zza(Context context, String str, zzb.zza zzaVar) {
            zzb.C0046zzb c0046zzb = new zzb.C0046zzb();
            c0046zzb.OF = zzaVar.zzaa(context, str);
            if (c0046zzb.OF != 0) {
                c0046zzb.OH = -1;
            } else {
                c0046zzb.OG = zzaVar.zzc(context, str, true);
                if (c0046zzb.OG != 0) {
                    c0046zzb.OH = 1;
                }
            }
            return c0046zzb;
        }
    };
    public static final zzb OA = new zzb() { // from class: com.google.android.gms.internal.zzsu.4
        @Override // com.google.android.gms.internal.zzsu.zzb
        public zzb.C0046zzb zza(Context context, String str, zzb.zza zzaVar) {
            zzb.C0046zzb c0046zzb = new zzb.C0046zzb();
            c0046zzb.OF = zzaVar.zzaa(context, str);
            c0046zzb.OG = zzaVar.zzc(context, str, true);
            if (c0046zzb.OF == 0 && c0046zzb.OG == 0) {
                c0046zzb.OH = 0;
            } else if (c0046zzb.OF >= c0046zzb.OG) {
                c0046zzb.OH = -1;
            } else {
                c0046zzb.OH = 1;
            }
            return c0046zzb;
        }
    };
    public static final zzb OB = new zzb() { // from class: com.google.android.gms.internal.zzsu.5
        @Override // com.google.android.gms.internal.zzsu.zzb
        public zzb.C0046zzb zza(Context context, String str, zzb.zza zzaVar) {
            zzb.C0046zzb c0046zzb = new zzb.C0046zzb();
            c0046zzb.OF = zzaVar.zzaa(context, str);
            c0046zzb.OG = zzaVar.zzc(context, str, true);
            if (c0046zzb.OF == 0 && c0046zzb.OG == 0) {
                c0046zzb.OH = 0;
            } else if (c0046zzb.OG >= c0046zzb.OF) {
                c0046zzb.OH = 1;
            } else {
                c0046zzb.OH = -1;
            }
            return c0046zzb;
        }
    };
    public static final zzb OC = new zzb() { // from class: com.google.android.gms.internal.zzsu.6
        @Override // com.google.android.gms.internal.zzsu.zzb
        public zzb.C0046zzb zza(Context context, String str, zzb.zza zzaVar) {
            zzb.C0046zzb c0046zzb = new zzb.C0046zzb();
            c0046zzb.OF = zzaVar.zzaa(context, str);
            if (c0046zzb.OF != 0) {
                c0046zzb.OG = zzaVar.zzc(context, str, false);
            } else {
                c0046zzb.OG = zzaVar.zzc(context, str, true);
            }
            if (c0046zzb.OF == 0 && c0046zzb.OG == 0) {
                c0046zzb.OH = 0;
            } else if (c0046zzb.OG >= c0046zzb.OF) {
                c0046zzb.OH = 1;
            } else {
                c0046zzb.OH = -1;
            }
            return c0046zzb;
        }
    };

    public static class zza extends Exception {
        private zza(String str) {
            super(str);
        }

        private zza(String str, Throwable th) {
            super(str, th);
        }
    }

    public interface zzb {

        public interface zza {
            int zzaa(Context context, String str);

            int zzc(Context context, String str, boolean z);
        }

        /* JADX INFO: renamed from: com.google.android.gms.internal.zzsu$zzb$zzb, reason: collision with other inner class name */
        public static class C0046zzb {
            public int OF = 0;
            public int OG = 0;
            public int OH = 0;
        }

        C0046zzb zza(Context context, String str, zza zzaVar);
    }

    private zzsu(Context context) {
        this.OD = (Context) com.google.android.gms.common.internal.zzac.zzy(context);
    }

    public static zzsu zza(Context context, zzb zzbVar, String str) throws zza {
        zzb.C0046zzb c0046zzbZza = zzbVar.zza(context, str, Ox);
        Log.i("DynamiteModule", new StringBuilder(String.valueOf(str).length() + 68 + String.valueOf(str).length()).append("Considering local module ").append(str).append(":").append(c0046zzbZza.OF).append(" and remote module ").append(str).append(":").append(c0046zzbZza.OG).toString());
        if (c0046zzbZza.OH == 0 || ((c0046zzbZza.OH == -1 && c0046zzbZza.OF == 0) || (c0046zzbZza.OH == 1 && c0046zzbZza.OG == 0))) {
            throw new zza(new StringBuilder(91).append("No acceptable module found. Local version is ").append(c0046zzbZza.OF).append(" and remote version is ").append(c0046zzbZza.OG).append(".").toString());
        }
        if (c0046zzbZza.OH == -1) {
            return zzac(context, str);
        }
        if (c0046zzbZza.OH != 1) {
            throw new zza(new StringBuilder(47).append("VersionPolicy returned invalid code:").append(c0046zzbZza.OH).toString());
        }
        try {
            return zza(context, str, c0046zzbZza.OG);
        } catch (zza e) {
            String strValueOf = String.valueOf(e.getMessage());
            Log.w("DynamiteModule", strValueOf.length() != 0 ? "Failed to load remote module: ".concat(strValueOf) : new String("Failed to load remote module: "));
            if (c0046zzbZza.OF != 0) {
                final int i = c0046zzbZza.OF;
                if (zzbVar.zza(context, str, new zzb.zza() { // from class: com.google.android.gms.internal.zzsu.7
                    @Override // com.google.android.gms.internal.zzsu.zzb.zza
                    public int zzaa(Context context2, String str2) {
                        return i;
                    }

                    @Override // com.google.android.gms.internal.zzsu.zzb.zza
                    public int zzc(Context context2, String str2, boolean z) {
                        return 0;
                    }
                }).OH == -1) {
                    return zzac(context, str);
                }
            }
            throw new zza("Remote load failed. No local fallback found.", e);
        }
    }

    private static zzsu zza(Context context, String str, int i) throws zza {
        Log.i("DynamiteModule", new StringBuilder(String.valueOf(str).length() + 51).append("Selected remote version of ").append(str).append(", version >= ").append(i).toString());
        zzsv zzsvVarZzcv = zzcv(context);
        if (zzsvVarZzcv == null) {
            throw new zza("Failed to create IDynamiteLoader.");
        }
        try {
            com.google.android.gms.dynamic.zzd zzdVarZza = zzsvVarZzcv.zza(com.google.android.gms.dynamic.zze.zzac(context), str, i);
            if (com.google.android.gms.dynamic.zze.zzae(zzdVarZza) == null) {
                throw new zza("Failed to load remote module.");
            }
            return new zzsu((Context) com.google.android.gms.dynamic.zze.zzae(zzdVarZza));
        } catch (RemoteException e) {
            throw new zza("Failed to load remote module.", e);
        }
    }

    public static int zzaa(Context context, String str) {
        int i;
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            String strValueOf = String.valueOf("com.google.android.gms.dynamite.descriptors.");
            String strValueOf2 = String.valueOf("ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(new StringBuilder(String.valueOf(strValueOf).length() + 1 + String.valueOf(str).length() + String.valueOf(strValueOf2).length()).append(strValueOf).append(str).append(".").append(strValueOf2).toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (declaredField.get(null).equals(str)) {
                i = declaredField2.getInt(null);
            } else {
                String strValueOf3 = String.valueOf(declaredField.get(null));
                Log.e("DynamiteModule", new StringBuilder(String.valueOf(strValueOf3).length() + 51 + String.valueOf(str).length()).append("Module descriptor id '").append(strValueOf3).append("' didn't match expected id '").append(str).append("'").toString());
                i = 0;
            }
            return i;
        } catch (ClassNotFoundException e) {
            Log.w("DynamiteModule", new StringBuilder(String.valueOf(str).length() + 45).append("Local module descriptor class for ").append(str).append(" not found.").toString());
            return 0;
        } catch (Exception e2) {
            String strValueOf4 = String.valueOf(e2.getMessage());
            Log.e("DynamiteModule", strValueOf4.length() != 0 ? "Failed to load module descriptor class: ".concat(strValueOf4) : new String("Failed to load module descriptor class: "));
            return 0;
        }
    }

    public static int zzab(Context context, String str) {
        return zzc(context, str, false);
    }

    private static zzsu zzac(Context context, String str) {
        String strValueOf = String.valueOf(str);
        Log.i("DynamiteModule", strValueOf.length() != 0 ? "Selected local version of ".concat(strValueOf) : new String("Selected local version of "));
        return new zzsu(context.getApplicationContext());
    }

    public static int zzc(Context context, String str, boolean z) {
        zzsv zzsvVarZzcv = zzcv(context);
        if (zzsvVarZzcv == null) {
            return 0;
        }
        try {
            return zzsvVarZzcv.zza(com.google.android.gms.dynamic.zze.zzac(context), str, z);
        } catch (RemoteException e) {
            String strValueOf = String.valueOf(e.getMessage());
            Log.w("DynamiteModule", strValueOf.length() != 0 ? "Failed to retrieve remote module version: ".concat(strValueOf) : new String("Failed to retrieve remote module version: "));
            return 0;
        }
    }

    private static zzsv zzcv(Context context) {
        synchronized (zzsu.class) {
            if (Ow != null) {
                return Ow;
            }
            if (com.google.android.gms.common.zzc.zzapd().isGooglePlayServicesAvailable(context) != 0) {
                return null;
            }
            try {
                zzsv zzsvVarZzff = zzsv.zza.zzff((IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance());
                if (zzsvVarZzff != null) {
                    Ow = zzsvVarZzff;
                    return zzsvVarZzff;
                }
            } catch (Exception e) {
                String strValueOf = String.valueOf(e.getMessage());
                Log.e("DynamiteModule", strValueOf.length() != 0 ? "Failed to load IDynamiteLoader from GmsCore: ".concat(strValueOf) : new String("Failed to load IDynamiteLoader from GmsCore: "));
            }
            return null;
        }
    }

    public Context zzbdy() {
        return this.OD;
    }

    public IBinder zzjd(String str) throws zza {
        try {
            return (IBinder) this.OD.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            String strValueOf = String.valueOf(str);
            throw new zza(strValueOf.length() != 0 ? "Failed to instantiate module class: ".concat(strValueOf) : new String("Failed to instantiate module class: "), e);
        }
    }
}
