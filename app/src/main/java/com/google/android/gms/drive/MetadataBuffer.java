package com.google.android.gms.drive;

import com.google.android.gms.common.data.AbstractDataBuffer;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.internal.zzp;
import com.google.android.gms.drive.metadata.MetadataField;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;
import com.google.android.gms.internal.zzsp;

/* JADX INFO: loaded from: classes3.dex */
public final class MetadataBuffer extends AbstractDataBuffer<Metadata> {
    private zza HK;

    private static class zza extends Metadata {
        private final int HL;
        private final DataHolder xi;
        private final int zL;

        public zza(DataHolder dataHolder, int i) {
            this.xi = dataHolder;
            this.HL = i;
            this.zL = dataHolder.zzgb(i);
        }

        @Override // com.google.android.gms.common.data.Freezable
        public boolean isDataValid() {
            return !this.xi.isClosed();
        }

        @Override // com.google.android.gms.drive.Metadata
        public <T> T zza(MetadataField<T> metadataField) {
            return metadataField.zza(this.xi, this.HL, this.zL);
        }

        @Override // com.google.android.gms.common.data.Freezable
        /* JADX INFO: renamed from: zzbbj, reason: merged with bridge method [inline-methods] */
        public Metadata freeze() {
            MetadataBundle metadataBundleZzbdd = MetadataBundle.zzbdd();
            for (MetadataField<?> metadataField : com.google.android.gms.drive.metadata.internal.zze.zzbdb()) {
                if (metadataField != zzsp.Mk) {
                    metadataField.zza(this.xi, metadataBundleZzbdd, this.HL, this.zL);
                }
            }
            return new zzp(metadataBundleZzbdd);
        }
    }

    public MetadataBuffer(DataHolder dataHolder) {
        super(dataHolder);
        dataHolder.zzasz().setClassLoader(MetadataBuffer.class.getClassLoader());
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    public Metadata get(int i) {
        zza zzaVar = this.HK;
        if (zzaVar != null && zzaVar.HL == i) {
            return zzaVar;
        }
        zza zzaVar2 = new zza(this.xi, i);
        this.HK = zzaVar2;
        return zzaVar2;
    }

    @Deprecated
    public String getNextPageToken() {
        return null;
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer, com.google.android.gms.common.api.Releasable
    public void release() {
        if (this.xi != null) {
            com.google.android.gms.drive.metadata.internal.zze.zza(this.xi);
        }
        super.release();
    }
}
