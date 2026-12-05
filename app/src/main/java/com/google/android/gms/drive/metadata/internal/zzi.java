package com.google.android.gms.drive.metadata.internal;

import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.drive.DriveFolder;

/* JADX INFO: loaded from: classes3.dex */
public class zzi {
    private String LC;

    private zzi(String str) {
        this.LC = str.toLowerCase();
    }

    public static zzi zziu(String str) {
        zzac.zzbs(str == null || !str.isEmpty());
        if (str == null) {
            return null;
        }
        return new zzi(str);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() == getClass()) {
            return this.LC.equals(((zzi) obj).LC);
        }
        return false;
    }

    public int hashCode() {
        return this.LC.hashCode();
    }

    public boolean isFolder() {
        return this.LC.equals(DriveFolder.MIME_TYPE);
    }

    public String toString() {
        return this.LC;
    }

    public boolean zzbdg() {
        return (zzbdh() || isFolder()) ? false : true;
    }

    public boolean zzbdh() {
        return this.LC.startsWith("application/vnd.google-apps");
    }
}
