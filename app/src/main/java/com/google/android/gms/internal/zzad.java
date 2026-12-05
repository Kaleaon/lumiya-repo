package com.google.android.gms.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public interface zzad {

    public static final class zza extends zzare<zza> {
        public String zzck = null;
        public Long zzcl = null;
        public String stackTrace = null;
        public String zzcm = null;
        public String zzcn = null;
        public Long zzco = null;
        public Long zzcp = null;
        public String zzcq = null;
        public Long zzcr = null;
        public String zzcs = null;

        public zza() {
            this.bqE = -1;
        }

        @Override // com.google.android.gms.internal.zzark
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public zza zzb(zzarc zzarcVar) throws IOException {
            while (true) {
                int iCw = zzarcVar.cw();
                switch (iCw) {
                    case 0:
                        break;
                    case 10:
                        this.zzck = zzarcVar.readString();
                        break;
                    case 16:
                        this.zzcl = Long.valueOf(zzarcVar.cz());
                        break;
                    case 26:
                        this.stackTrace = zzarcVar.readString();
                        break;
                    case 34:
                        this.zzcm = zzarcVar.readString();
                        break;
                    case 42:
                        this.zzcn = zzarcVar.readString();
                        break;
                    case 48:
                        this.zzco = Long.valueOf(zzarcVar.cz());
                        break;
                    case 56:
                        this.zzcp = Long.valueOf(zzarcVar.cz());
                        break;
                    case 66:
                        this.zzcq = zzarcVar.readString();
                        break;
                    case 72:
                        this.zzcr = Long.valueOf(zzarcVar.cz());
                        break;
                    case 82:
                        this.zzcs = zzarcVar.readString();
                        break;
                    default:
                        if (!super.zza(zzarcVar, iCw)) {
                        }
                        break;
                }
            }
            return this;
        }

        @Override // com.google.android.gms.internal.zzare, com.google.android.gms.internal.zzark
        public void zza(zzard zzardVar) throws IOException {
            if (this.zzck != null) {
                zzardVar.zzr(1, this.zzck);
            }
            if (this.zzcl != null) {
                zzardVar.zzb(2, this.zzcl.longValue());
            }
            if (this.stackTrace != null) {
                zzardVar.zzr(3, this.stackTrace);
            }
            if (this.zzcm != null) {
                zzardVar.zzr(4, this.zzcm);
            }
            if (this.zzcn != null) {
                zzardVar.zzr(5, this.zzcn);
            }
            if (this.zzco != null) {
                zzardVar.zzb(6, this.zzco.longValue());
            }
            if (this.zzcp != null) {
                zzardVar.zzb(7, this.zzcp.longValue());
            }
            if (this.zzcq != null) {
                zzardVar.zzr(8, this.zzcq);
            }
            if (this.zzcr != null) {
                zzardVar.zzb(9, this.zzcr.longValue());
            }
            if (this.zzcs != null) {
                zzardVar.zzr(10, this.zzcs);
            }
            super.zza(zzardVar);
        }

        @Override // com.google.android.gms.internal.zzare, com.google.android.gms.internal.zzark
        protected int zzx() {
            int iZzx = super.zzx();
            if (this.zzck != null) {
                iZzx += zzard.zzs(1, this.zzck);
            }
            if (this.zzcl != null) {
                iZzx += zzard.zzf(2, this.zzcl.longValue());
            }
            if (this.stackTrace != null) {
                iZzx += zzard.zzs(3, this.stackTrace);
            }
            if (this.zzcm != null) {
                iZzx += zzard.zzs(4, this.zzcm);
            }
            if (this.zzcn != null) {
                iZzx += zzard.zzs(5, this.zzcn);
            }
            if (this.zzco != null) {
                iZzx += zzard.zzf(6, this.zzco.longValue());
            }
            if (this.zzcp != null) {
                iZzx += zzard.zzf(7, this.zzcp.longValue());
            }
            if (this.zzcq != null) {
                iZzx += zzard.zzs(8, this.zzcq);
            }
            if (this.zzcr != null) {
                iZzx += zzard.zzf(9, this.zzcr.longValue());
            }
            return this.zzcs != null ? iZzx + zzard.zzs(10, this.zzcs) : iZzx;
        }
    }
}
