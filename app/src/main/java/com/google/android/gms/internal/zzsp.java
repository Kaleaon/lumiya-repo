package com.google.android.gms.internal;

import com.google.android.gms.common.data.BitmapTeleporter;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.DriveSpace;
import com.google.android.gms.drive.metadata.MetadataField;
import com.google.android.gms.drive.metadata.SearchableMetadataField;
import com.google.android.gms.drive.metadata.SortableMetadataField;
import com.google.android.gms.drive.metadata.internal.AppVisibleCustomProperties;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public class zzsp {
    public static final MetadataField<DriveId> LF = zzss.MD;
    public static final MetadataField<String> LG = new com.google.android.gms.drive.metadata.internal.zzp("alternateLink", 4300000);
    public static final zza LH = new zza(5000000);
    public static final MetadataField<String> LI = new com.google.android.gms.drive.metadata.internal.zzp("description", 4300000);
    public static final MetadataField<String> LJ = new com.google.android.gms.drive.metadata.internal.zzp("embedLink", 4300000);
    public static final MetadataField<String> LK = new com.google.android.gms.drive.metadata.internal.zzp("fileExtension", 4300000);
    public static final MetadataField<Long> LL = new com.google.android.gms.drive.metadata.internal.zzg("fileSize", 4300000);
    public static final MetadataField<String> LM = new com.google.android.gms.drive.metadata.internal.zzp("folderColorRgb", 7500000);
    public static final MetadataField<Boolean> LN = new com.google.android.gms.drive.metadata.internal.zzb("hasThumbnail", 4300000);
    public static final MetadataField<String> LO = new com.google.android.gms.drive.metadata.internal.zzp("indexableText", 4300000);
    public static final MetadataField<Boolean> LP = new com.google.android.gms.drive.metadata.internal.zzb("isAppData", 4300000);
    public static final MetadataField<Boolean> LQ = new com.google.android.gms.drive.metadata.internal.zzb("isCopyable", 4300000);
    public static final MetadataField<Boolean> LR = new com.google.android.gms.drive.metadata.internal.zzb("isEditable", 4100000);
    public static final MetadataField<Boolean> LS = new com.google.android.gms.drive.metadata.internal.zzb("isExplicitlyTrashed", Collections.singleton("trashed"), Collections.emptySet(), 7000000) { // from class: com.google.android.gms.internal.zzsp.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.drive.metadata.internal.zzb, com.google.android.gms.drive.metadata.zza
        /* JADX INFO: renamed from: zze */
        public Boolean zzc(DataHolder dataHolder, int i, int i2) {
            return Boolean.valueOf(dataHolder.zzc("trashed", i, i2) == 2);
        }
    };
    public static final MetadataField<Boolean> LT = new com.google.android.gms.drive.metadata.internal.zzb("isLocalContentUpToDate", 7800000);
    public static final zzb LU = new zzb("isPinned", 4100000);
    public static final MetadataField<Boolean> LV = new com.google.android.gms.drive.metadata.internal.zzb("isOpenable", 7200000);
    public static final MetadataField<Boolean> LW = new com.google.android.gms.drive.metadata.internal.zzb("isRestricted", 4300000);
    public static final MetadataField<Boolean> LX = new com.google.android.gms.drive.metadata.internal.zzb("isShared", 4300000);
    public static final MetadataField<Boolean> LY = new com.google.android.gms.drive.metadata.internal.zzb("isGooglePhotosFolder", 7000000);
    public static final MetadataField<Boolean> LZ = new com.google.android.gms.drive.metadata.internal.zzb("isGooglePhotosRootFolder", 7000000);
    public static final MetadataField<Boolean> Ma = new com.google.android.gms.drive.metadata.internal.zzb("isTrashable", 4400000);
    public static final MetadataField<Boolean> Mb = new com.google.android.gms.drive.metadata.internal.zzb("isViewed", 4300000);
    public static final zzc Mc = new zzc(4100000);
    public static final MetadataField<String> Md = new com.google.android.gms.drive.metadata.internal.zzp("originalFilename", 4300000);
    public static final com.google.android.gms.drive.metadata.zzb<String> Me = new com.google.android.gms.drive.metadata.internal.zzo("ownerNames", 4300000);
    public static final com.google.android.gms.drive.metadata.internal.zzq Mf = new com.google.android.gms.drive.metadata.internal.zzq("lastModifyingUser", 6000000);
    public static final com.google.android.gms.drive.metadata.internal.zzq Mg = new com.google.android.gms.drive.metadata.internal.zzq("sharingUser", 6000000);
    public static final com.google.android.gms.drive.metadata.internal.zzm Mh = new com.google.android.gms.drive.metadata.internal.zzm(4100000);
    public static final zzd Mi = new zzd("quotaBytesUsed", 4300000);
    public static final zzf Mj = new zzf("starred", 4100000);
    public static final MetadataField<BitmapTeleporter> Mk = new com.google.android.gms.drive.metadata.internal.zzk<BitmapTeleporter>("thumbnail", Collections.emptySet(), Collections.emptySet(), 4400000) { // from class: com.google.android.gms.internal.zzsp.2
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.drive.metadata.zza
        /* JADX INFO: renamed from: zzk, reason: merged with bridge method [inline-methods] */
        public BitmapTeleporter zzc(DataHolder dataHolder, int i, int i2) {
            throw new IllegalStateException("Thumbnail field is write only");
        }
    };
    public static final zzg Ml = new zzg("title", 4100000);
    public static final zzh Mm = new zzh("trashed", 4100000);
    public static final MetadataField<String> Mn = new com.google.android.gms.drive.metadata.internal.zzp("webContentLink", 4300000);
    public static final MetadataField<String> Mo = new com.google.android.gms.drive.metadata.internal.zzp("webViewLink", 4300000);
    public static final MetadataField<String> Mp = new com.google.android.gms.drive.metadata.internal.zzp("uniqueIdentifier", 5000000);
    public static final com.google.android.gms.drive.metadata.internal.zzb Mq = new com.google.android.gms.drive.metadata.internal.zzb("writersCanShare", 6000000);
    public static final MetadataField<String> Mr = new com.google.android.gms.drive.metadata.internal.zzp("role", 6000000);
    public static final MetadataField<String> Ms = new com.google.android.gms.drive.metadata.internal.zzp("md5Checksum", 7000000);
    public static final zze Mt = new zze(7000000);
    public static final MetadataField<String> Mu = new com.google.android.gms.drive.metadata.internal.zzp("recencyReason", 8000000);
    public static final MetadataField<Boolean> Mv = new com.google.android.gms.drive.metadata.internal.zzb("subscribed", 8000000);

    public static class zza extends zzsq implements SearchableMetadataField<AppVisibleCustomProperties> {
        public zza(int i) {
            super(i);
        }
    }

    public static class zzb extends com.google.android.gms.drive.metadata.internal.zzb implements SearchableMetadataField<Boolean> {
        public zzb(String str, int i) {
            super(str, i);
        }
    }

    public static class zzc extends com.google.android.gms.drive.metadata.internal.zzp implements SearchableMetadataField<String> {
        public zzc(int i) {
            super("mimeType", i);
        }
    }

    public static class zzd extends com.google.android.gms.drive.metadata.internal.zzg implements SortableMetadataField<Long> {
        public zzd(String str, int i) {
            super(str, i);
        }
    }

    public static class zze extends com.google.android.gms.drive.metadata.internal.zzj<DriveSpace> {
        public zze(int i) {
            super("spaces", Arrays.asList("inDriveSpace", "isAppData", "inGooglePhotosSpace"), Collections.emptySet(), i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.drive.metadata.zzb, com.google.android.gms.drive.metadata.zza
        /* JADX INFO: renamed from: zzd */
        public Collection<DriveSpace> zzc(DataHolder dataHolder, int i, int i2) {
            ArrayList arrayList = new ArrayList();
            if (dataHolder.zze("inDriveSpace", i, i2)) {
                arrayList.add(DriveSpace.Hy);
            }
            if (dataHolder.zze("isAppData", i, i2)) {
                arrayList.add(DriveSpace.Hz);
            }
            if (dataHolder.zze("inGooglePhotosSpace", i, i2)) {
                arrayList.add(DriveSpace.HA);
            }
            return arrayList;
        }
    }

    public static class zzf extends com.google.android.gms.drive.metadata.internal.zzb implements SearchableMetadataField<Boolean> {
        public zzf(String str, int i) {
            super(str, i);
        }
    }

    public static class zzg extends com.google.android.gms.drive.metadata.internal.zzp implements SearchableMetadataField<String>, SortableMetadataField<String> {
        public zzg(String str, int i) {
            super(str, i);
        }
    }

    public static class zzh extends com.google.android.gms.drive.metadata.internal.zzb implements SearchableMetadataField<Boolean> {
        public zzh(String str, int i) {
            super(str, i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.drive.metadata.internal.zzb, com.google.android.gms.drive.metadata.zza
        /* JADX INFO: renamed from: zze */
        public Boolean zzc(DataHolder dataHolder, int i, int i2) {
            return Boolean.valueOf(dataHolder.zzc(getName(), i, i2) != 0);
        }
    }
}
