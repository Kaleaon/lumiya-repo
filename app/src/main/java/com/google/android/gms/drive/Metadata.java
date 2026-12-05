package com.google.android.gms.drive;

import com.google.android.gms.common.data.Freezable;
import com.google.android.gms.drive.metadata.CustomPropertyKey;
import com.google.android.gms.drive.metadata.MetadataField;
import com.google.android.gms.drive.metadata.internal.AppVisibleCustomProperties;
import com.google.android.gms.internal.zzsp;
import com.google.android.gms.internal.zzsr;
import com.google.android.gms.internal.zzst;
import java.util.Collections;
import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Metadata implements Freezable<Metadata> {
    public static final int CONTENT_AVAILABLE_LOCALLY = 1;
    public static final int CONTENT_NOT_AVAILABLE_LOCALLY = 0;

    public String getAlternateLink() {
        return (String) zza(zzsp.LG);
    }

    public int getContentAvailability() {
        Integer num = (Integer) zza(zzst.ME);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public Date getCreatedDate() {
        return (Date) zza(zzsr.Mx);
    }

    public Map<CustomPropertyKey, String> getCustomProperties() {
        AppVisibleCustomProperties appVisibleCustomProperties = (AppVisibleCustomProperties) zza(zzsp.LH);
        return appVisibleCustomProperties == null ? Collections.emptyMap() : appVisibleCustomProperties.zzbcy();
    }

    public String getDescription() {
        return (String) zza(zzsp.LI);
    }

    public DriveId getDriveId() {
        return (DriveId) zza(zzsp.LF);
    }

    public String getEmbedLink() {
        return (String) zza(zzsp.LJ);
    }

    public String getFileExtension() {
        return (String) zza(zzsp.LK);
    }

    public long getFileSize() {
        return ((Long) zza(zzsp.LL)).longValue();
    }

    public Date getLastViewedByMeDate() {
        return (Date) zza(zzsr.My);
    }

    public String getMimeType() {
        return (String) zza(zzsp.Mc);
    }

    public Date getModifiedByMeDate() {
        return (Date) zza(zzsr.MA);
    }

    public Date getModifiedDate() {
        return (Date) zza(zzsr.Mz);
    }

    public String getOriginalFilename() {
        return (String) zza(zzsp.Md);
    }

    public long getQuotaBytesUsed() {
        return ((Long) zza(zzsp.Mi)).longValue();
    }

    public Date getSharedWithMeDate() {
        return (Date) zza(zzsr.MB);
    }

    public String getTitle() {
        return (String) zza(zzsp.Ml);
    }

    public String getWebContentLink() {
        return (String) zza(zzsp.Mn);
    }

    public String getWebViewLink() {
        return (String) zza(zzsp.Mo);
    }

    public boolean isEditable() {
        Boolean bool = (Boolean) zza(zzsp.LR);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public boolean isExplicitlyTrashed() {
        Boolean bool = (Boolean) zza(zzsp.LS);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public boolean isFolder() {
        return DriveFolder.MIME_TYPE.equals(getMimeType());
    }

    public boolean isInAppFolder() {
        Boolean bool = (Boolean) zza(zzsp.LP);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public boolean isPinnable() {
        Boolean bool = (Boolean) zza(zzst.MF);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public boolean isPinned() {
        Boolean bool = (Boolean) zza(zzsp.LU);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public boolean isRestricted() {
        Boolean bool = (Boolean) zza(zzsp.LW);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public boolean isShared() {
        Boolean bool = (Boolean) zza(zzsp.LX);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public boolean isStarred() {
        Boolean bool = (Boolean) zza(zzsp.Mj);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public boolean isTrashable() {
        Boolean bool = (Boolean) zza(zzsp.Ma);
        if (bool == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public boolean isTrashed() {
        Boolean bool = (Boolean) zza(zzsp.Mm);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public boolean isViewed() {
        Boolean bool = (Boolean) zza(zzsp.Mb);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public abstract <T> T zza(MetadataField<T> metadataField);
}
