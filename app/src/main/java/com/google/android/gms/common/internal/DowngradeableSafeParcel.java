package com.google.android.gms.common.internal;

import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class DowngradeableSafeParcel extends AbstractSafeParcelable implements ReflectedParcelable {
    private static final Object Ce = new Object();
    private static ClassLoader Cf = null;
    private static Integer Cg = null;
    private boolean Ch = false;

    protected static ClassLoader zzaup() {
        synchronized (Ce) {
        }
        return null;
    }

    protected static Integer zzauq() {
        synchronized (Ce) {
        }
        return null;
    }

    private static boolean zzd(Class<?> cls) {
        try {
            return SafeParcelable.NULL.equals(cls.getField("NULL").get(null));
        } catch (IllegalAccessException e) {
            return false;
        } catch (NoSuchFieldException e2) {
            return false;
        }
    }

    protected static boolean zzhs(String str) {
        ClassLoader classLoaderZzaup = zzaup();
        if (classLoaderZzaup == null) {
            return true;
        }
        try {
            return zzd(classLoaderZzaup.loadClass(str));
        } catch (Exception e) {
            return false;
        }
    }

    protected boolean zzaur() {
        return false;
    }
}
