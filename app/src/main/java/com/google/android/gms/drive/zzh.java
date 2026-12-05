package com.google.android.gms.drive;

/* JADX INFO: loaded from: classes3.dex */
public class zzh extends ExecutionOptions {
    private String HH;
    private String HI;

    public static class zza extends ExecutionOptions.Builder {
        @Override // com.google.android.gms.drive.ExecutionOptions.Builder
        /* JADX INFO: renamed from: zzbbg, reason: merged with bridge method [inline-methods] */
        public zzh build() {
            zzbbd();
            return new zzh(this.HE, this.HF, null, 0 == true ? 1 : 0, this.HG);
        }

        @Override // com.google.android.gms.drive.ExecutionOptions.Builder
        /* JADX INFO: renamed from: zzbt, reason: merged with bridge method [inline-methods] */
        public zza setNotifyOnCompletion(boolean z) {
            super.setNotifyOnCompletion(z);
            return this;
        }

        @Override // com.google.android.gms.drive.ExecutionOptions.Builder
        /* JADX INFO: renamed from: zzip, reason: merged with bridge method [inline-methods] */
        public zza setTrackingTag(String str) {
            super.setTrackingTag(str);
            return this;
        }

        @Override // com.google.android.gms.drive.ExecutionOptions.Builder
        /* JADX INFO: renamed from: zzjc, reason: merged with bridge method [inline-methods] */
        public zza setConflictStrategy(int i) {
            throw new UnsupportedOperationException();
        }
    }

    private zzh(String str, boolean z, String str2, String str3, int i) {
        super(str, z, i);
        this.HH = str2;
        this.HI = str3;
    }

    public static zzh zza(ExecutionOptions executionOptions) {
        zza zzaVar = new zza();
        if (executionOptions != null) {
            if (executionOptions.zzbbc() != 0) {
                throw new IllegalStateException("May not set a conflict strategy for new file creation.");
            }
            String strZzbba = executionOptions.zzbba();
            if (strZzbba != null) {
            }
        }
        return (zzh) zzaVar.build();
    }

    public String zzbbe() {
        return this.HH;
    }

    public String zzbbf() {
        return this.HI;
    }
}
