package com.google.android.gms.drive;

import android.text.TextUtils;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.zzab;
import com.google.android.gms.drive.internal.zzu;

/* JADX INFO: loaded from: classes3.dex */
public class ExecutionOptions {
    public static final int CONFLICT_STRATEGY_KEEP_REMOTE = 1;
    public static final int CONFLICT_STRATEGY_OVERWRITE_REMOTE = 0;
    public static final int MAX_TRACKING_TAG_STRING_LENGTH = 65536;
    private final String HE;
    private final boolean HF;
    private final int HG;

    public static class Builder {
        protected String HE;
        protected boolean HF;
        protected int HG = 0;

        public ExecutionOptions build() {
            zzbbd();
            return new ExecutionOptions(this.HE, this.HF, this.HG);
        }

        public Builder setConflictStrategy(int i) {
            if (!ExecutionOptions.zzjb(i)) {
                throw new IllegalArgumentException(new StringBuilder(53).append("Unrecognized value for conflict strategy: ").append(i).toString());
            }
            this.HG = i;
            return this;
        }

        public Builder setNotifyOnCompletion(boolean z) {
            this.HF = z;
            return this;
        }

        public Builder setTrackingTag(String str) {
            if (!ExecutionOptions.zzio(str)) {
                throw new IllegalArgumentException(String.format("trackingTag must not be null nor empty, and the length must be <= the maximum length (%s)", 65536));
            }
            this.HE = str;
            return this;
        }

        protected void zzbbd() {
            if (this.HG == 1 && !this.HF) {
                throw new IllegalStateException("Cannot use CONFLICT_STRATEGY_KEEP_REMOTE without requesting completion notifications");
            }
        }
    }

    public ExecutionOptions(String str, boolean z, int i) {
        this.HE = str;
        this.HF = z;
        this.HG = i;
    }

    public static boolean zzio(String str) {
        return !TextUtils.isEmpty(str) && str.length() <= 65536;
    }

    public static boolean zzja(int i) {
        switch (i) {
            case 1:
                return true;
            default:
                return false;
        }
    }

    public static boolean zzjb(int i) {
        switch (i) {
            case 0:
            case 1:
                return true;
            default:
                return false;
        }
    }

    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        ExecutionOptions executionOptions = (ExecutionOptions) obj;
        return zzab.equal(this.HE, executionOptions.HE) && this.HG == executionOptions.HG && this.HF == executionOptions.HF;
    }

    public int hashCode() {
        return zzab.hashCode(this.HE, Integer.valueOf(this.HG), Boolean.valueOf(this.HF));
    }

    public String zzbba() {
        return this.HE;
    }

    public boolean zzbbb() {
        return this.HF;
    }

    public int zzbbc() {
        return this.HG;
    }

    public void zzh(GoogleApiClient googleApiClient) {
        zzu zzuVar = (zzu) googleApiClient.zza(Drive.fa);
        if (zzbbb() && !zzuVar.zzbch()) {
            throw new IllegalStateException("Application must define an exported DriveEventService subclass in AndroidManifest.xml to be notified on completion");
        }
    }
}
