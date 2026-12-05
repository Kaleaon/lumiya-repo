package com.google.android.gms.drive;

/* JADX INFO: loaded from: classes3.dex */
public class zzi extends ExecutionOptions {
    private boolean HJ;

    public static class zza extends ExecutionOptions.Builder {
        private boolean HJ = true;

        @Override // com.google.android.gms.drive.ExecutionOptions.Builder
        /* JADX INFO: renamed from: zzbbi, reason: merged with bridge method [inline-methods] */
        public zzi build() {
            zzbbd();
            return new zzi(this.HE, this.HF, this.HG, this.HJ);
        }

        @Override // com.google.android.gms.drive.ExecutionOptions.Builder
        /* JADX INFO: renamed from: zzbu, reason: merged with bridge method [inline-methods] */
        public zza setNotifyOnCompletion(boolean z) {
            super.setNotifyOnCompletion(z);
            return this;
        }

        @Override // com.google.android.gms.drive.ExecutionOptions.Builder
        /* JADX INFO: renamed from: zziq, reason: merged with bridge method [inline-methods] */
        public zza setTrackingTag(String str) {
            super.setTrackingTag(str);
            return this;
        }

        @Override // com.google.android.gms.drive.ExecutionOptions.Builder
        /* JADX INFO: renamed from: zzjd, reason: merged with bridge method [inline-methods] */
        public zza setConflictStrategy(int i) {
            super.setConflictStrategy(i);
            return this;
        }
    }

    private zzi(String str, boolean z, int i, boolean z2) {
        super(str, z, i);
        this.HJ = z2;
    }

    public static zzi zzb(ExecutionOptions executionOptions) {
        zza zzaVar = new zza();
        if (executionOptions != null) {
            String strZzbba = executionOptions.zzbba();
            if (strZzbba != null) {
            }
        }
        return (zzi) zzaVar.build();
    }

    public boolean zzbbh() {
        return this.HJ;
    }
}
