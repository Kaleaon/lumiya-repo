package com.google.android.gms.internal;

import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.util.LongSparseArray;
import android.util.SparseArray;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.metadata.CustomPropertyKey;
import com.google.android.gms.drive.metadata.internal.AppVisibleCustomProperties;
import com.google.android.gms.drive.metadata.internal.CustomProperty;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class zzsq extends com.google.android.gms.drive.metadata.internal.zzk<AppVisibleCustomProperties> {
    public static final com.google.android.gms.drive.metadata.internal.zze.zza Mw = new com.google.android.gms.drive.metadata.internal.zze.zza() { // from class: com.google.android.gms.internal.zzsq.1
        @Override // com.google.android.gms.drive.metadata.internal.zze.zza
        public void zzb(DataHolder dataHolder) {
            zzsq.zzd(dataHolder);
        }

        @Override // com.google.android.gms.drive.metadata.internal.zze.zza
        public String zzbdc() {
            return "customPropertiesExtraHolder";
        }
    };

    public zzsq(int i) {
        super("customProperties", Arrays.asList("hasCustomProperties", "sqlId"), Arrays.asList("customPropertiesExtra", "customPropertiesExtraHolder"), i);
    }

    private static void zzc(DataHolder dataHolder) {
        synchronized (dataHolder) {
            DataHolder dataHolder2 = (DataHolder) dataHolder.zzasz().getParcelable("customPropertiesExtraHolder");
            if (dataHolder2 == null) {
                return;
            }
            try {
                LongSparseArray<AppVisibleCustomProperties.zza> longSparseArrayZzf = zzf(dataHolder2);
                SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
                for (int i = 0; i < dataHolder.getCount(); i++) {
                    AppVisibleCustomProperties.zza zzaVar = longSparseArrayZzf.get(dataHolder.zzb("sqlId", i, dataHolder.zzgb(i)));
                    if (zzaVar != null) {
                        sparseArray.append(i, zzaVar.zzbcz());
                    }
                }
                dataHolder.zzasz().putSparseParcelableArray("customPropertiesExtra", sparseArray);
                dataHolder2.close();
                dataHolder.zzasz().remove("customPropertiesExtraHolder");
            } catch (Throwable th) {
                dataHolder2.close();
                dataHolder.zzasz().remove("customPropertiesExtraHolder");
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
            DataHolder dataHolder2 = (DataHolder) bundleZzasz.getParcelable("customPropertiesExtraHolder");
            if (dataHolder2 != null) {
                dataHolder2.close();
                bundleZzasz.remove("customPropertiesExtraHolder");
            }
        }
    }

    private static LongSparseArray<AppVisibleCustomProperties.zza> zzf(DataHolder dataHolder) {
        Bundle bundleZzasz = dataHolder.zzasz();
        String string = bundleZzasz.getString("entryIdColumn");
        String string2 = bundleZzasz.getString("keyColumn");
        String string3 = bundleZzasz.getString("visibilityColumn");
        String string4 = bundleZzasz.getString("valueColumn");
        LongSparseArray<AppVisibleCustomProperties.zza> longSparseArray = new LongSparseArray<>();
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= dataHolder.getCount()) {
                return longSparseArray;
            }
            int iZzgb = dataHolder.zzgb(i2);
            long jZzb = dataHolder.zzb(string, i2, iZzgb);
            String strZzd = dataHolder.zzd(string2, i2, iZzgb);
            int iZzc = dataHolder.zzc(string3, i2, iZzgb);
            CustomProperty customProperty = new CustomProperty(new CustomPropertyKey(strZzd, iZzc), dataHolder.zzd(string4, i2, iZzgb));
            AppVisibleCustomProperties.zza zzaVar = longSparseArray.get(jZzb);
            if (zzaVar == null) {
                zzaVar = new AppVisibleCustomProperties.zza();
                longSparseArray.put(jZzb, zzaVar);
            }
            zzaVar.zza(customProperty);
            i = i2 + 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.drive.metadata.zza
    /* JADX INFO: renamed from: zzl, reason: merged with bridge method [inline-methods] */
    public AppVisibleCustomProperties zzc(DataHolder dataHolder, int i, int i2) {
        Bundle bundleZzasz = dataHolder.zzasz();
        SparseArray sparseParcelableArray = bundleZzasz.getSparseParcelableArray("customPropertiesExtra");
        if (sparseParcelableArray == null) {
            if (bundleZzasz.getParcelable("customPropertiesExtraHolder") != null) {
                zzc(dataHolder);
                sparseParcelableArray = bundleZzasz.getSparseParcelableArray("customPropertiesExtra");
            }
            if (sparseParcelableArray == null) {
                return AppVisibleCustomProperties.Lv;
            }
        }
        return (AppVisibleCustomProperties) sparseParcelableArray.get(i, AppVisibleCustomProperties.Lv);
    }
}
