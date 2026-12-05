package com.google.android.gms.drive.metadata.internal;

import android.os.Bundle;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.metadata.SearchableCollectionMetadataField;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public class zzm extends zzj<DriveId> implements SearchableCollectionMetadataField<DriveId> {
    public static final zze.zza LE = new zze.zza() { // from class: com.google.android.gms.drive.metadata.internal.zzm.1
        @Override // com.google.android.gms.drive.metadata.internal.zze.zza
        public void zzb(DataHolder dataHolder) {
            zzm.zzd(dataHolder);
        }

        @Override // com.google.android.gms.drive.metadata.internal.zze.zza
        public String zzbdc() {
            return "parentsExtraHolder";
        }
    };

    public zzm(int i) {
        super("parents", Collections.emptySet(), Arrays.asList("parentsExtra", "dbInstanceId", "parentsExtraHolder"), i);
    }

    private void zzc(DataHolder dataHolder) {
        synchronized (dataHolder) {
            DataHolder dataHolder2 = (DataHolder) dataHolder.zzasz().getParcelable("parentsExtraHolder");
            if (dataHolder2 == null) {
                return;
            }
            try {
                int count = dataHolder.getCount();
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(count);
                HashMap map = new HashMap(count);
                for (int i = 0; i < count; i++) {
                    int iZzgb = dataHolder.zzgb(i);
                    ParentDriveIdSet parentDriveIdSet = new ParentDriveIdSet();
                    arrayList.add(parentDriveIdSet);
                    map.put(Long.valueOf(dataHolder.zzb("sqlId", i, iZzgb)), parentDriveIdSet);
                }
                Bundle bundleZzasz = dataHolder2.zzasz();
                String string = bundleZzasz.getString("childSqlIdColumn");
                String string2 = bundleZzasz.getString("parentSqlIdColumn");
                String string3 = bundleZzasz.getString("parentResIdColumn");
                int count2 = dataHolder2.getCount();
                for (int i2 = 0; i2 < count2; i2++) {
                    int iZzgb2 = dataHolder2.zzgb(i2);
                    ((ParentDriveIdSet) map.get(Long.valueOf(dataHolder2.zzb(string, i2, iZzgb2)))).zza(new PartialDriveId(dataHolder2.zzd(string3, i2, iZzgb2), dataHolder2.zzb(string2, i2, iZzgb2), 1));
                }
                dataHolder.zzasz().putParcelableArrayList("parentsExtra", arrayList);
                dataHolder2.close();
                dataHolder.zzasz().remove("parentsExtraHolder");
            } catch (Throwable th) {
                dataHolder2.close();
                dataHolder.zzasz().remove("parentsExtraHolder");
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzd(DataHolder dataHolder) {
        Bundle bundleZzasz = dataHolder.zzasz();
        if (bundleZzasz == null) {
            return;
        }
        synchronized (dataHolder) {
            DataHolder dataHolder2 = (DataHolder) bundleZzasz.getParcelable("parentsExtraHolder");
            if (dataHolder2 != null) {
                dataHolder2.close();
                bundleZzasz.remove("parentsExtraHolder");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.drive.metadata.zzb, com.google.android.gms.drive.metadata.zza
    /* JADX INFO: renamed from: zzd */
    public Collection<DriveId> zzc(DataHolder dataHolder, int i, int i2) {
        Bundle bundleZzasz = dataHolder.zzasz();
        ArrayList parcelableArrayList = bundleZzasz.getParcelableArrayList("parentsExtra");
        if (parcelableArrayList == null) {
            if (bundleZzasz.getParcelable("parentsExtraHolder") != null) {
                zzc(dataHolder);
                parcelableArrayList = bundleZzasz.getParcelableArrayList("parentsExtra");
            }
            if (parcelableArrayList == null) {
                return null;
            }
        }
        return ((ParentDriveIdSet) parcelableArrayList.get(i)).zzak(bundleZzasz.getLong("dbInstanceId"));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.drive.metadata.internal.zzj, com.google.android.gms.drive.metadata.zza
    /* JADX INFO: renamed from: zzx */
    public Collection<DriveId> zzs(Bundle bundle) {
        Collection collectionZzs = super.zzs(bundle);
        if (collectionZzs == null) {
            return null;
        }
        return new HashSet(collectionZzs);
    }
}
