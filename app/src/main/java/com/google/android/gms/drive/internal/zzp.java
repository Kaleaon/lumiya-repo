package com.google.android.gms.drive.internal;

import com.google.android.gms.drive.Metadata;
import com.google.android.gms.drive.metadata.MetadataField;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;

/* JADX INFO: loaded from: classes3.dex */
public final class zzp extends Metadata {
    private final MetadataBundle Jl;

    public zzp(MetadataBundle metadataBundle) {
        this.Jl = metadataBundle;
    }

    @Override // com.google.android.gms.common.data.Freezable
    public boolean isDataValid() {
        return this.Jl != null;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.Jl);
        return new StringBuilder(String.valueOf(strValueOf).length() + 17).append("Metadata [mImpl=").append(strValueOf).append("]").toString();
    }

    @Override // com.google.android.gms.drive.Metadata
    public <T> T zza(MetadataField<T> metadataField) {
        return (T) this.Jl.zza(metadataField);
    }

    @Override // com.google.android.gms.common.data.Freezable
    /* JADX INFO: renamed from: zzbbj, reason: merged with bridge method [inline-methods] */
    public Metadata freeze() {
        return new zzp(this.Jl.zzbde());
    }
}
