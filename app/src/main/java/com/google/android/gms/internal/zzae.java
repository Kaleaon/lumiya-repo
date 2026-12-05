package com.google.android.gms.internal;

import com.google.common.logging.nano.Vr;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public interface zzae {

    public static final class zza extends zzare<zza> {
        public zzb zzdx;
        public C0037zza zzeo;
        public zzb zzeq;
        public zze zzex;
        public String zzct = null;
        public String zzcs = null;
        public Long zzcu = null;
        public Long zzcv = null;
        public Long zzcw = null;
        public Long zzcx = null;
        public Long zzcy = null;
        public Long zzcz = null;
        public Long zzda = null;
        public Long zzdb = null;
        public Long zzdc = null;
        public Long zzdd = null;
        public String zzde = null;
        public Long zzdf = null;
        public Long zzdg = null;
        public Long zzdh = null;
        public Long zzdi = null;
        public Long zzdj = null;
        public Long zzdk = null;
        public Long zzdl = null;
        public Long zzdm = null;
        public Long zzdn = null;
        public String zzdo = null;
        public String zzdp = null;
        public Long zzdq = null;
        public Long zzdr = null;
        public Long zzds = null;
        public String zzdt = null;
        public Long zzdu = null;
        public Long zzdv = null;
        public Long zzdw = null;
        public Long zzdy = null;
        public Long zzdz = null;
        public Long zzea = null;
        public Long zzeb = null;
        public Long zzec = null;
        public Long zzed = null;
        public String zzee = null;
        public String zzef = null;
        public Integer zzeg = null;
        public Integer zzeh = null;
        public Long zzei = null;
        public Long zzej = null;
        public Long zzek = null;
        public Long zzel = null;
        public Long zzem = null;
        public Integer zzen = null;
        public C0037zza[] zzep = C0037zza.zzy();
        public Long zzer = null;
        public String zzes = null;
        public Integer zzet = null;
        public Boolean zzeu = null;
        public String zzev = null;
        public Long zzew = null;

        /* JADX INFO: renamed from: com.google.android.gms.internal.zzae$zza$zza, reason: collision with other inner class name */
        public static final class C0037zza extends zzare<C0037zza> {
            private static volatile C0037zza[] zzey;
            public Long zzdf = null;
            public Long zzdg = null;
            public Long zzez = null;
            public Long zzfa = null;
            public Long zzfb = null;
            public Long zzfc = null;
            public Integer zzfd = null;
            public Long zzfe = null;
            public Long zzff = null;
            public Long zzfg = null;
            public Integer zzfh = null;
            public Long zzfi = null;

            public C0037zza() {
                this.bqE = -1;
            }

            public static C0037zza[] zzy() {
                if (zzey == null) {
                    synchronized (zzari.bqD) {
                        if (zzey == null) {
                            zzey = new C0037zza[0];
                        }
                    }
                }
                return zzey;
            }

            @Override // com.google.android.gms.internal.zzare, com.google.android.gms.internal.zzark
            public void zza(zzard zzardVar) throws IOException {
                if (this.zzdf != null) {
                    zzardVar.zzb(1, this.zzdf.longValue());
                }
                if (this.zzdg != null) {
                    zzardVar.zzb(2, this.zzdg.longValue());
                }
                if (this.zzez != null) {
                    zzardVar.zzb(3, this.zzez.longValue());
                }
                if (this.zzfa != null) {
                    zzardVar.zzb(4, this.zzfa.longValue());
                }
                if (this.zzfb != null) {
                    zzardVar.zzb(5, this.zzfb.longValue());
                }
                if (this.zzfc != null) {
                    zzardVar.zzb(6, this.zzfc.longValue());
                }
                if (this.zzfd != null) {
                    zzardVar.zzae(7, this.zzfd.intValue());
                }
                if (this.zzfe != null) {
                    zzardVar.zzb(8, this.zzfe.longValue());
                }
                if (this.zzff != null) {
                    zzardVar.zzb(9, this.zzff.longValue());
                }
                if (this.zzfg != null) {
                    zzardVar.zzb(10, this.zzfg.longValue());
                }
                if (this.zzfh != null) {
                    zzardVar.zzae(11, this.zzfh.intValue());
                }
                if (this.zzfi != null) {
                    zzardVar.zzb(12, this.zzfi.longValue());
                }
                super.zza(zzardVar);
            }

            @Override // com.google.android.gms.internal.zzark
            /* JADX INFO: renamed from: zzd, reason: merged with bridge method [inline-methods] */
            public C0037zza zzb(zzarc zzarcVar) throws IOException {
                while (true) {
                    int iCw = zzarcVar.cw();
                    switch (iCw) {
                        case 0:
                            break;
                        case 8:
                            this.zzdf = Long.valueOf(zzarcVar.cz());
                            break;
                        case 16:
                            this.zzdg = Long.valueOf(zzarcVar.cz());
                            break;
                        case 24:
                            this.zzez = Long.valueOf(zzarcVar.cz());
                            break;
                        case 32:
                            this.zzfa = Long.valueOf(zzarcVar.cz());
                            break;
                        case 40:
                            this.zzfb = Long.valueOf(zzarcVar.cz());
                            break;
                        case 48:
                            this.zzfc = Long.valueOf(zzarcVar.cz());
                            break;
                        case 56:
                            int iCA = zzarcVar.cA();
                            switch (iCA) {
                                case 0:
                                case 1:
                                case 2:
                                case 1000:
                                    this.zzfd = Integer.valueOf(iCA);
                                    break;
                            }
                            break;
                        case 64:
                            this.zzfe = Long.valueOf(zzarcVar.cz());
                            break;
                        case 72:
                            this.zzff = Long.valueOf(zzarcVar.cz());
                            break;
                        case 80:
                            this.zzfg = Long.valueOf(zzarcVar.cz());
                            break;
                        case 88:
                            int iCA2 = zzarcVar.cA();
                            switch (iCA2) {
                                case 0:
                                case 1:
                                case 2:
                                case 1000:
                                    this.zzfh = Integer.valueOf(iCA2);
                                    break;
                            }
                            break;
                        case 96:
                            this.zzfi = Long.valueOf(zzarcVar.cz());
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
            protected int zzx() {
                int iZzx = super.zzx();
                if (this.zzdf != null) {
                    iZzx += zzard.zzf(1, this.zzdf.longValue());
                }
                if (this.zzdg != null) {
                    iZzx += zzard.zzf(2, this.zzdg.longValue());
                }
                if (this.zzez != null) {
                    iZzx += zzard.zzf(3, this.zzez.longValue());
                }
                if (this.zzfa != null) {
                    iZzx += zzard.zzf(4, this.zzfa.longValue());
                }
                if (this.zzfb != null) {
                    iZzx += zzard.zzf(5, this.zzfb.longValue());
                }
                if (this.zzfc != null) {
                    iZzx += zzard.zzf(6, this.zzfc.longValue());
                }
                if (this.zzfd != null) {
                    iZzx += zzard.zzag(7, this.zzfd.intValue());
                }
                if (this.zzfe != null) {
                    iZzx += zzard.zzf(8, this.zzfe.longValue());
                }
                if (this.zzff != null) {
                    iZzx += zzard.zzf(9, this.zzff.longValue());
                }
                if (this.zzfg != null) {
                    iZzx += zzard.zzf(10, this.zzfg.longValue());
                }
                if (this.zzfh != null) {
                    iZzx += zzard.zzag(11, this.zzfh.intValue());
                }
                return this.zzfi != null ? iZzx + zzard.zzf(12, this.zzfi.longValue()) : iZzx;
            }
        }

        public static final class zzb extends zzare<zzb> {
            public Long zzel = null;
            public Long zzem = null;
            public Long zzfj = null;

            public zzb() {
                this.bqE = -1;
            }

            @Override // com.google.android.gms.internal.zzare, com.google.android.gms.internal.zzark
            public void zza(zzard zzardVar) throws IOException {
                if (this.zzel != null) {
                    zzardVar.zzb(1, this.zzel.longValue());
                }
                if (this.zzem != null) {
                    zzardVar.zzb(2, this.zzem.longValue());
                }
                if (this.zzfj != null) {
                    zzardVar.zzb(3, this.zzfj.longValue());
                }
                super.zza(zzardVar);
            }

            @Override // com.google.android.gms.internal.zzark
            /* JADX INFO: renamed from: zze, reason: merged with bridge method [inline-methods] */
            public zzb zzb(zzarc zzarcVar) throws IOException {
                while (true) {
                    int iCw = zzarcVar.cw();
                    switch (iCw) {
                        case 0:
                            break;
                        case 8:
                            this.zzel = Long.valueOf(zzarcVar.cz());
                            break;
                        case 16:
                            this.zzem = Long.valueOf(zzarcVar.cz());
                            break;
                        case 24:
                            this.zzfj = Long.valueOf(zzarcVar.cz());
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
            protected int zzx() {
                int iZzx = super.zzx();
                if (this.zzel != null) {
                    iZzx += zzard.zzf(1, this.zzel.longValue());
                }
                if (this.zzem != null) {
                    iZzx += zzard.zzf(2, this.zzem.longValue());
                }
                return this.zzfj != null ? iZzx + zzard.zzf(3, this.zzfj.longValue()) : iZzx;
            }
        }

        public zza() {
            this.bqE = -1;
        }

        public static zza zzc(byte[] bArr) throws zzarj {
            return (zza) zzark.zza(new zza(), bArr);
        }

        @Override // com.google.android.gms.internal.zzare, com.google.android.gms.internal.zzark
        public void zza(zzard zzardVar) throws IOException {
            if (this.zzct != null) {
                zzardVar.zzr(1, this.zzct);
            }
            if (this.zzcs != null) {
                zzardVar.zzr(2, this.zzcs);
            }
            if (this.zzcu != null) {
                zzardVar.zzb(3, this.zzcu.longValue());
            }
            if (this.zzcv != null) {
                zzardVar.zzb(4, this.zzcv.longValue());
            }
            if (this.zzcw != null) {
                zzardVar.zzb(5, this.zzcw.longValue());
            }
            if (this.zzcx != null) {
                zzardVar.zzb(6, this.zzcx.longValue());
            }
            if (this.zzcy != null) {
                zzardVar.zzb(7, this.zzcy.longValue());
            }
            if (this.zzcz != null) {
                zzardVar.zzb(8, this.zzcz.longValue());
            }
            if (this.zzda != null) {
                zzardVar.zzb(9, this.zzda.longValue());
            }
            if (this.zzdb != null) {
                zzardVar.zzb(10, this.zzdb.longValue());
            }
            if (this.zzdc != null) {
                zzardVar.zzb(11, this.zzdc.longValue());
            }
            if (this.zzdd != null) {
                zzardVar.zzb(12, this.zzdd.longValue());
            }
            if (this.zzde != null) {
                zzardVar.zzr(13, this.zzde);
            }
            if (this.zzdf != null) {
                zzardVar.zzb(14, this.zzdf.longValue());
            }
            if (this.zzdg != null) {
                zzardVar.zzb(15, this.zzdg.longValue());
            }
            if (this.zzdh != null) {
                zzardVar.zzb(16, this.zzdh.longValue());
            }
            if (this.zzdi != null) {
                zzardVar.zzb(17, this.zzdi.longValue());
            }
            if (this.zzdj != null) {
                zzardVar.zzb(18, this.zzdj.longValue());
            }
            if (this.zzdk != null) {
                zzardVar.zzb(19, this.zzdk.longValue());
            }
            if (this.zzdl != null) {
                zzardVar.zzb(20, this.zzdl.longValue());
            }
            if (this.zzer != null) {
                zzardVar.zzb(21, this.zzer.longValue());
            }
            if (this.zzdm != null) {
                zzardVar.zzb(22, this.zzdm.longValue());
            }
            if (this.zzdn != null) {
                zzardVar.zzb(23, this.zzdn.longValue());
            }
            if (this.zzes != null) {
                zzardVar.zzr(24, this.zzes);
            }
            if (this.zzew != null) {
                zzardVar.zzb(25, this.zzew.longValue());
            }
            if (this.zzet != null) {
                zzardVar.zzae(26, this.zzet.intValue());
            }
            if (this.zzdo != null) {
                zzardVar.zzr(27, this.zzdo);
            }
            if (this.zzeu != null) {
                zzardVar.zzj(28, this.zzeu.booleanValue());
            }
            if (this.zzdp != null) {
                zzardVar.zzr(29, this.zzdp);
            }
            if (this.zzev != null) {
                zzardVar.zzr(30, this.zzev);
            }
            if (this.zzdq != null) {
                zzardVar.zzb(31, this.zzdq.longValue());
            }
            if (this.zzdr != null) {
                zzardVar.zzb(32, this.zzdr.longValue());
            }
            if (this.zzds != null) {
                zzardVar.zzb(33, this.zzds.longValue());
            }
            if (this.zzdt != null) {
                zzardVar.zzr(34, this.zzdt);
            }
            if (this.zzdu != null) {
                zzardVar.zzb(35, this.zzdu.longValue());
            }
            if (this.zzdv != null) {
                zzardVar.zzb(36, this.zzdv.longValue());
            }
            if (this.zzdw != null) {
                zzardVar.zzb(37, this.zzdw.longValue());
            }
            if (this.zzdx != null) {
                zzardVar.zza(38, this.zzdx);
            }
            if (this.zzdy != null) {
                zzardVar.zzb(39, this.zzdy.longValue());
            }
            if (this.zzdz != null) {
                zzardVar.zzb(40, this.zzdz.longValue());
            }
            if (this.zzea != null) {
                zzardVar.zzb(41, this.zzea.longValue());
            }
            if (this.zzeb != null) {
                zzardVar.zzb(42, this.zzeb.longValue());
            }
            if (this.zzep != null && this.zzep.length > 0) {
                for (int i = 0; i < this.zzep.length; i++) {
                    C0037zza c0037zza = this.zzep[i];
                    if (c0037zza != null) {
                        zzardVar.zza(43, c0037zza);
                    }
                }
            }
            if (this.zzec != null) {
                zzardVar.zzb(44, this.zzec.longValue());
            }
            if (this.zzed != null) {
                zzardVar.zzb(45, this.zzed.longValue());
            }
            if (this.zzee != null) {
                zzardVar.zzr(46, this.zzee);
            }
            if (this.zzef != null) {
                zzardVar.zzr(47, this.zzef);
            }
            if (this.zzeg != null) {
                zzardVar.zzae(48, this.zzeg.intValue());
            }
            if (this.zzeh != null) {
                zzardVar.zzae(49, this.zzeh.intValue());
            }
            if (this.zzeo != null) {
                zzardVar.zza(50, this.zzeo);
            }
            if (this.zzei != null) {
                zzardVar.zzb(51, this.zzei.longValue());
            }
            if (this.zzej != null) {
                zzardVar.zzb(52, this.zzej.longValue());
            }
            if (this.zzek != null) {
                zzardVar.zzb(53, this.zzek.longValue());
            }
            if (this.zzel != null) {
                zzardVar.zzb(54, this.zzel.longValue());
            }
            if (this.zzem != null) {
                zzardVar.zzb(55, this.zzem.longValue());
            }
            if (this.zzen != null) {
                zzardVar.zzae(56, this.zzen.intValue());
            }
            if (this.zzeq != null) {
                zzardVar.zza(57, this.zzeq);
            }
            if (this.zzex != null) {
                zzardVar.zza(Vr.VREvent.VrCore.ErrorCode.EMPTY_PLAYLOAD, this.zzex);
            }
            super.zza(zzardVar);
        }

        @Override // com.google.android.gms.internal.zzark
        /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
        public zza zzb(zzarc zzarcVar) throws IOException {
            while (true) {
                int iCw = zzarcVar.cw();
                switch (iCw) {
                    case 0:
                        break;
                    case 10:
                        this.zzct = zzarcVar.readString();
                        break;
                    case 18:
                        this.zzcs = zzarcVar.readString();
                        break;
                    case 24:
                        this.zzcu = Long.valueOf(zzarcVar.cz());
                        break;
                    case 32:
                        this.zzcv = Long.valueOf(zzarcVar.cz());
                        break;
                    case 40:
                        this.zzcw = Long.valueOf(zzarcVar.cz());
                        break;
                    case 48:
                        this.zzcx = Long.valueOf(zzarcVar.cz());
                        break;
                    case 56:
                        this.zzcy = Long.valueOf(zzarcVar.cz());
                        break;
                    case 64:
                        this.zzcz = Long.valueOf(zzarcVar.cz());
                        break;
                    case 72:
                        this.zzda = Long.valueOf(zzarcVar.cz());
                        break;
                    case 80:
                        this.zzdb = Long.valueOf(zzarcVar.cz());
                        break;
                    case 88:
                        this.zzdc = Long.valueOf(zzarcVar.cz());
                        break;
                    case 96:
                        this.zzdd = Long.valueOf(zzarcVar.cz());
                        break;
                    case 106:
                        this.zzde = zzarcVar.readString();
                        break;
                    case 112:
                        this.zzdf = Long.valueOf(zzarcVar.cz());
                        break;
                    case Vr.VREvent.VrCore.ErrorCode.CONTROLLER_INFO_READ_ERROR /* 120 */:
                        this.zzdg = Long.valueOf(zzarcVar.cz());
                        break;
                    case 128:
                        this.zzdh = Long.valueOf(zzarcVar.cz());
                        break;
                    case 136:
                        this.zzdi = Long.valueOf(zzarcVar.cz());
                        break;
                    case 144:
                        this.zzdj = Long.valueOf(zzarcVar.cz());
                        break;
                    case Vr.VREvent.VrCore.ErrorCode.DAYDREAM_TRACKING_TRANSITIONAL_FAILED /* 152 */:
                        this.zzdk = Long.valueOf(zzarcVar.cz());
                        break;
                    case 160:
                        this.zzdl = Long.valueOf(zzarcVar.cz());
                        break;
                    case 168:
                        this.zzer = Long.valueOf(zzarcVar.cz());
                        break;
                    case Vr.VREvent.VrCore.ErrorCode.DON_BAD_POSE /* 176 */:
                        this.zzdm = Long.valueOf(zzarcVar.cz());
                        break;
                    case Vr.VREvent.VrCore.ErrorCode.DON_HEADSET_INCOMPATIBLE /* 184 */:
                        this.zzdn = Long.valueOf(zzarcVar.cz());
                        break;
                    case 194:
                        this.zzes = zzarcVar.readString();
                        break;
                    case 200:
                        this.zzew = Long.valueOf(zzarcVar.cz());
                        break;
                    case 208:
                        int iCA = zzarcVar.cA();
                        switch (iCA) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                this.zzet = Integer.valueOf(iCA);
                                break;
                        }
                        break;
                    case 218:
                        this.zzdo = zzarcVar.readString();
                        break;
                    case 224:
                        this.zzeu = Boolean.valueOf(zzarcVar.cC());
                        break;
                    case 234:
                        this.zzdp = zzarcVar.readString();
                        break;
                    case 242:
                        this.zzev = zzarcVar.readString();
                        break;
                    case 248:
                        this.zzdq = Long.valueOf(zzarcVar.cz());
                        break;
                    case 256:
                        this.zzdr = Long.valueOf(zzarcVar.cz());
                        break;
                    case 264:
                        this.zzds = Long.valueOf(zzarcVar.cz());
                        break;
                    case 274:
                        this.zzdt = zzarcVar.readString();
                        break;
                    case 280:
                        this.zzdu = Long.valueOf(zzarcVar.cz());
                        break;
                    case 288:
                        this.zzdv = Long.valueOf(zzarcVar.cz());
                        break;
                    case 296:
                        this.zzdw = Long.valueOf(zzarcVar.cz());
                        break;
                    case 306:
                        if (this.zzdx == null) {
                            this.zzdx = new zzb();
                        }
                        zzarcVar.zza(this.zzdx);
                        break;
                    case 312:
                        this.zzdy = Long.valueOf(zzarcVar.cz());
                        break;
                    case 320:
                        this.zzdz = Long.valueOf(zzarcVar.cz());
                        break;
                    case 328:
                        this.zzea = Long.valueOf(zzarcVar.cz());
                        break;
                    case 336:
                        this.zzeb = Long.valueOf(zzarcVar.cz());
                        break;
                    case 346:
                        int iZzc = zzarn.zzc(zzarcVar, 346);
                        int length = this.zzep == null ? 0 : this.zzep.length;
                        C0037zza[] c0037zzaArr = new C0037zza[iZzc + length];
                        if (length != 0) {
                            System.arraycopy(this.zzep, 0, c0037zzaArr, 0, length);
                        }
                        while (length < c0037zzaArr.length - 1) {
                            c0037zzaArr[length] = new C0037zza();
                            zzarcVar.zza(c0037zzaArr[length]);
                            zzarcVar.cw();
                            length++;
                        }
                        c0037zzaArr[length] = new C0037zza();
                        zzarcVar.zza(c0037zzaArr[length]);
                        this.zzep = c0037zzaArr;
                        break;
                    case 352:
                        this.zzec = Long.valueOf(zzarcVar.cz());
                        break;
                    case 360:
                        this.zzed = Long.valueOf(zzarcVar.cz());
                        break;
                    case 370:
                        this.zzee = zzarcVar.readString();
                        break;
                    case 378:
                        this.zzef = zzarcVar.readString();
                        break;
                    case 384:
                        int iCA2 = zzarcVar.cA();
                        switch (iCA2) {
                            case 0:
                            case 1:
                            case 2:
                            case 1000:
                                this.zzeg = Integer.valueOf(iCA2);
                                break;
                        }
                        break;
                    case 392:
                        int iCA3 = zzarcVar.cA();
                        switch (iCA3) {
                            case 0:
                            case 1:
                            case 2:
                            case 1000:
                                this.zzeh = Integer.valueOf(iCA3);
                                break;
                        }
                        break;
                    case Vr.VREvent.VrCore.ErrorCode.DISALLOWED_WRITE /* 402 */:
                        if (this.zzeo == null) {
                            this.zzeo = new C0037zza();
                        }
                        zzarcVar.zza(this.zzeo);
                        break;
                    case 408:
                        this.zzei = Long.valueOf(zzarcVar.cz());
                        break;
                    case 416:
                        this.zzej = Long.valueOf(zzarcVar.cz());
                        break;
                    case 424:
                        this.zzek = Long.valueOf(zzarcVar.cz());
                        break;
                    case 432:
                        this.zzel = Long.valueOf(zzarcVar.cz());
                        break;
                    case 440:
                        this.zzem = Long.valueOf(zzarcVar.cz());
                        break;
                    case 448:
                        int iCA4 = zzarcVar.cA();
                        switch (iCA4) {
                            case 0:
                            case 1:
                            case 2:
                            case 1000:
                                this.zzen = Integer.valueOf(iCA4);
                                break;
                        }
                        break;
                    case 458:
                        if (this.zzeq == null) {
                            this.zzeq = new zzb();
                        }
                        zzarcVar.zza(this.zzeq);
                        break;
                    case 1610:
                        if (this.zzex == null) {
                            this.zzex = new zze();
                        }
                        zzarcVar.zza(this.zzex);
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
        protected int zzx() {
            int iZzx = super.zzx();
            if (this.zzct != null) {
                iZzx += zzard.zzs(1, this.zzct);
            }
            if (this.zzcs != null) {
                iZzx += zzard.zzs(2, this.zzcs);
            }
            if (this.zzcu != null) {
                iZzx += zzard.zzf(3, this.zzcu.longValue());
            }
            if (this.zzcv != null) {
                iZzx += zzard.zzf(4, this.zzcv.longValue());
            }
            if (this.zzcw != null) {
                iZzx += zzard.zzf(5, this.zzcw.longValue());
            }
            if (this.zzcx != null) {
                iZzx += zzard.zzf(6, this.zzcx.longValue());
            }
            if (this.zzcy != null) {
                iZzx += zzard.zzf(7, this.zzcy.longValue());
            }
            if (this.zzcz != null) {
                iZzx += zzard.zzf(8, this.zzcz.longValue());
            }
            if (this.zzda != null) {
                iZzx += zzard.zzf(9, this.zzda.longValue());
            }
            if (this.zzdb != null) {
                iZzx += zzard.zzf(10, this.zzdb.longValue());
            }
            if (this.zzdc != null) {
                iZzx += zzard.zzf(11, this.zzdc.longValue());
            }
            if (this.zzdd != null) {
                iZzx += zzard.zzf(12, this.zzdd.longValue());
            }
            if (this.zzde != null) {
                iZzx += zzard.zzs(13, this.zzde);
            }
            if (this.zzdf != null) {
                iZzx += zzard.zzf(14, this.zzdf.longValue());
            }
            if (this.zzdg != null) {
                iZzx += zzard.zzf(15, this.zzdg.longValue());
            }
            if (this.zzdh != null) {
                iZzx += zzard.zzf(16, this.zzdh.longValue());
            }
            if (this.zzdi != null) {
                iZzx += zzard.zzf(17, this.zzdi.longValue());
            }
            if (this.zzdj != null) {
                iZzx += zzard.zzf(18, this.zzdj.longValue());
            }
            if (this.zzdk != null) {
                iZzx += zzard.zzf(19, this.zzdk.longValue());
            }
            if (this.zzdl != null) {
                iZzx += zzard.zzf(20, this.zzdl.longValue());
            }
            if (this.zzer != null) {
                iZzx += zzard.zzf(21, this.zzer.longValue());
            }
            if (this.zzdm != null) {
                iZzx += zzard.zzf(22, this.zzdm.longValue());
            }
            if (this.zzdn != null) {
                iZzx += zzard.zzf(23, this.zzdn.longValue());
            }
            if (this.zzes != null) {
                iZzx += zzard.zzs(24, this.zzes);
            }
            if (this.zzew != null) {
                iZzx += zzard.zzf(25, this.zzew.longValue());
            }
            if (this.zzet != null) {
                iZzx += zzard.zzag(26, this.zzet.intValue());
            }
            if (this.zzdo != null) {
                iZzx += zzard.zzs(27, this.zzdo);
            }
            if (this.zzeu != null) {
                iZzx += zzard.zzk(28, this.zzeu.booleanValue());
            }
            if (this.zzdp != null) {
                iZzx += zzard.zzs(29, this.zzdp);
            }
            if (this.zzev != null) {
                iZzx += zzard.zzs(30, this.zzev);
            }
            if (this.zzdq != null) {
                iZzx += zzard.zzf(31, this.zzdq.longValue());
            }
            if (this.zzdr != null) {
                iZzx += zzard.zzf(32, this.zzdr.longValue());
            }
            if (this.zzds != null) {
                iZzx += zzard.zzf(33, this.zzds.longValue());
            }
            if (this.zzdt != null) {
                iZzx += zzard.zzs(34, this.zzdt);
            }
            if (this.zzdu != null) {
                iZzx += zzard.zzf(35, this.zzdu.longValue());
            }
            if (this.zzdv != null) {
                iZzx += zzard.zzf(36, this.zzdv.longValue());
            }
            if (this.zzdw != null) {
                iZzx += zzard.zzf(37, this.zzdw.longValue());
            }
            if (this.zzdx != null) {
                iZzx += zzard.zzc(38, this.zzdx);
            }
            if (this.zzdy != null) {
                iZzx += zzard.zzf(39, this.zzdy.longValue());
            }
            if (this.zzdz != null) {
                iZzx += zzard.zzf(40, this.zzdz.longValue());
            }
            if (this.zzea != null) {
                iZzx += zzard.zzf(41, this.zzea.longValue());
            }
            if (this.zzeb != null) {
                iZzx += zzard.zzf(42, this.zzeb.longValue());
            }
            if (this.zzep != null && this.zzep.length > 0) {
                int iZzc = iZzx;
                for (int i = 0; i < this.zzep.length; i++) {
                    C0037zza c0037zza = this.zzep[i];
                    if (c0037zza != null) {
                        iZzc += zzard.zzc(43, c0037zza);
                    }
                }
                iZzx = iZzc;
            }
            if (this.zzec != null) {
                iZzx += zzard.zzf(44, this.zzec.longValue());
            }
            if (this.zzed != null) {
                iZzx += zzard.zzf(45, this.zzed.longValue());
            }
            if (this.zzee != null) {
                iZzx += zzard.zzs(46, this.zzee);
            }
            if (this.zzef != null) {
                iZzx += zzard.zzs(47, this.zzef);
            }
            if (this.zzeg != null) {
                iZzx += zzard.zzag(48, this.zzeg.intValue());
            }
            if (this.zzeh != null) {
                iZzx += zzard.zzag(49, this.zzeh.intValue());
            }
            if (this.zzeo != null) {
                iZzx += zzard.zzc(50, this.zzeo);
            }
            if (this.zzei != null) {
                iZzx += zzard.zzf(51, this.zzei.longValue());
            }
            if (this.zzej != null) {
                iZzx += zzard.zzf(52, this.zzej.longValue());
            }
            if (this.zzek != null) {
                iZzx += zzard.zzf(53, this.zzek.longValue());
            }
            if (this.zzel != null) {
                iZzx += zzard.zzf(54, this.zzel.longValue());
            }
            if (this.zzem != null) {
                iZzx += zzard.zzf(55, this.zzem.longValue());
            }
            if (this.zzen != null) {
                iZzx += zzard.zzag(56, this.zzen.intValue());
            }
            if (this.zzeq != null) {
                iZzx += zzard.zzc(57, this.zzeq);
            }
            return this.zzex != null ? iZzx + zzard.zzc(Vr.VREvent.VrCore.ErrorCode.EMPTY_PLAYLOAD, this.zzex) : iZzx;
        }
    }

    public static final class zzb extends zzare<zzb> {
        public Long zzfk = null;
        public Integer zzfl = null;
        public Boolean zzfm = null;
        public int[] zzfn = zzarn.bqF;
        public Long zzfo = null;

        public zzb() {
            this.bqE = -1;
        }

        @Override // com.google.android.gms.internal.zzare, com.google.android.gms.internal.zzark
        public void zza(zzard zzardVar) throws IOException {
            if (this.zzfk != null) {
                zzardVar.zzb(1, this.zzfk.longValue());
            }
            if (this.zzfl != null) {
                zzardVar.zzae(2, this.zzfl.intValue());
            }
            if (this.zzfm != null) {
                zzardVar.zzj(3, this.zzfm.booleanValue());
            }
            if (this.zzfn != null && this.zzfn.length > 0) {
                for (int i = 0; i < this.zzfn.length; i++) {
                    zzardVar.zzae(4, this.zzfn[i]);
                }
            }
            if (this.zzfo != null) {
                zzardVar.zza(5, this.zzfo.longValue());
            }
            super.zza(zzardVar);
        }

        @Override // com.google.android.gms.internal.zzark
        /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
        public zzb zzb(zzarc zzarcVar) throws IOException {
            while (true) {
                int iCw = zzarcVar.cw();
                switch (iCw) {
                    case 0:
                        break;
                    case 8:
                        this.zzfk = Long.valueOf(zzarcVar.cz());
                        break;
                    case 16:
                        this.zzfl = Integer.valueOf(zzarcVar.cA());
                        break;
                    case 24:
                        this.zzfm = Boolean.valueOf(zzarcVar.cC());
                        break;
                    case 32:
                        int iZzc = zzarn.zzc(zzarcVar, 32);
                        int length = this.zzfn == null ? 0 : this.zzfn.length;
                        int[] iArr = new int[iZzc + length];
                        if (length != 0) {
                            System.arraycopy(this.zzfn, 0, iArr, 0, length);
                        }
                        while (length < iArr.length - 1) {
                            iArr[length] = zzarcVar.cA();
                            zzarcVar.cw();
                            length++;
                        }
                        iArr[length] = zzarcVar.cA();
                        this.zzfn = iArr;
                        break;
                    case 34:
                        int iZzahc = zzarcVar.zzahc(zzarcVar.cF());
                        int position = zzarcVar.getPosition();
                        int i = 0;
                        while (zzarcVar.cK() > 0) {
                            zzarcVar.cA();
                            i++;
                        }
                        zzarcVar.zzahe(position);
                        int length2 = this.zzfn == null ? 0 : this.zzfn.length;
                        int[] iArr2 = new int[i + length2];
                        if (length2 != 0) {
                            System.arraycopy(this.zzfn, 0, iArr2, 0, length2);
                        }
                        while (length2 < iArr2.length) {
                            iArr2[length2] = zzarcVar.cA();
                            length2++;
                        }
                        this.zzfn = iArr2;
                        zzarcVar.zzahd(iZzahc);
                        break;
                    case 40:
                        this.zzfo = Long.valueOf(zzarcVar.cy());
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
        protected int zzx() {
            int iZzx = super.zzx();
            if (this.zzfk != null) {
                iZzx += zzard.zzf(1, this.zzfk.longValue());
            }
            if (this.zzfl != null) {
                iZzx += zzard.zzag(2, this.zzfl.intValue());
            }
            if (this.zzfm != null) {
                iZzx += zzard.zzk(3, this.zzfm.booleanValue());
            }
            if (this.zzfn != null && this.zzfn.length > 0) {
                int iZzahi = 0;
                for (int i = 0; i < this.zzfn.length; i++) {
                    iZzahi += zzard.zzahi(this.zzfn[i]);
                }
                iZzx = iZzx + iZzahi + (this.zzfn.length * 1);
            }
            return this.zzfo != null ? iZzx + zzard.zze(5, this.zzfo.longValue()) : iZzx;
        }
    }

    public static final class zzc extends zzare<zzc> {
        public byte[] zzfp = null;
        public byte[] zzfq = null;

        public zzc() {
            this.bqE = -1;
        }

        @Override // com.google.android.gms.internal.zzare, com.google.android.gms.internal.zzark
        public void zza(zzard zzardVar) throws IOException {
            if (this.zzfp != null) {
                zzardVar.zza(1, this.zzfp);
            }
            if (this.zzfq != null) {
                zzardVar.zza(2, this.zzfq);
            }
            super.zza(zzardVar);
        }

        @Override // com.google.android.gms.internal.zzark
        /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
        public zzc zzb(zzarc zzarcVar) throws IOException {
            while (true) {
                int iCw = zzarcVar.cw();
                switch (iCw) {
                    case 0:
                        break;
                    case 10:
                        this.zzfp = zzarcVar.readBytes();
                        break;
                    case 18:
                        this.zzfq = zzarcVar.readBytes();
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
        protected int zzx() {
            int iZzx = super.zzx();
            if (this.zzfp != null) {
                iZzx += zzard.zzb(1, this.zzfp);
            }
            return this.zzfq != null ? iZzx + zzard.zzb(2, this.zzfq) : iZzx;
        }
    }

    public static final class zzd extends zzare<zzd> {
        public byte[] data = null;
        public byte[] zzfr = null;
        public byte[] zzfs = null;
        public byte[] zzft = null;

        public zzd() {
            this.bqE = -1;
        }

        public static zzd zzd(byte[] bArr) throws zzarj {
            return (zzd) zzark.zza(new zzd(), bArr);
        }

        @Override // com.google.android.gms.internal.zzare, com.google.android.gms.internal.zzark
        public void zza(zzard zzardVar) throws IOException {
            if (this.data != null) {
                zzardVar.zza(1, this.data);
            }
            if (this.zzfr != null) {
                zzardVar.zza(2, this.zzfr);
            }
            if (this.zzfs != null) {
                zzardVar.zza(3, this.zzfs);
            }
            if (this.zzft != null) {
                zzardVar.zza(4, this.zzft);
            }
            super.zza(zzardVar);
        }

        @Override // com.google.android.gms.internal.zzark
        /* JADX INFO: renamed from: zzh, reason: merged with bridge method [inline-methods] */
        public zzd zzb(zzarc zzarcVar) throws IOException {
            while (true) {
                int iCw = zzarcVar.cw();
                switch (iCw) {
                    case 0:
                        break;
                    case 10:
                        this.data = zzarcVar.readBytes();
                        break;
                    case 18:
                        this.zzfr = zzarcVar.readBytes();
                        break;
                    case 26:
                        this.zzfs = zzarcVar.readBytes();
                        break;
                    case 34:
                        this.zzft = zzarcVar.readBytes();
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
        protected int zzx() {
            int iZzx = super.zzx();
            if (this.data != null) {
                iZzx += zzard.zzb(1, this.data);
            }
            if (this.zzfr != null) {
                iZzx += zzard.zzb(2, this.zzfr);
            }
            if (this.zzfs != null) {
                iZzx += zzard.zzb(3, this.zzfs);
            }
            return this.zzft != null ? iZzx + zzard.zzb(4, this.zzft) : iZzx;
        }
    }

    public static final class zze extends zzare<zze> {
        public Long zzfk = null;
        public String zzfu = null;
        public byte[] zzfv = null;

        public zze() {
            this.bqE = -1;
        }

        @Override // com.google.android.gms.internal.zzare, com.google.android.gms.internal.zzark
        public void zza(zzard zzardVar) throws IOException {
            if (this.zzfk != null) {
                zzardVar.zzb(1, this.zzfk.longValue());
            }
            if (this.zzfu != null) {
                zzardVar.zzr(3, this.zzfu);
            }
            if (this.zzfv != null) {
                zzardVar.zza(4, this.zzfv);
            }
            super.zza(zzardVar);
        }

        @Override // com.google.android.gms.internal.zzark
        /* JADX INFO: renamed from: zzi, reason: merged with bridge method [inline-methods] */
        public zze zzb(zzarc zzarcVar) throws IOException {
            while (true) {
                int iCw = zzarcVar.cw();
                switch (iCw) {
                    case 0:
                        break;
                    case 8:
                        this.zzfk = Long.valueOf(zzarcVar.cz());
                        break;
                    case 26:
                        this.zzfu = zzarcVar.readString();
                        break;
                    case 34:
                        this.zzfv = zzarcVar.readBytes();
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
        protected int zzx() {
            int iZzx = super.zzx();
            if (this.zzfk != null) {
                iZzx += zzard.zzf(1, this.zzfk.longValue());
            }
            if (this.zzfu != null) {
                iZzx += zzard.zzs(3, this.zzfu);
            }
            return this.zzfv != null ? iZzx + zzard.zzb(4, this.zzfv) : iZzx;
        }
    }

    public static final class zzf extends zzare<zzf> {
        public byte[][] zzfw = zzarn.bqL;
        public byte[] zzfr = null;
        public Integer zzfx = null;
        public Integer zzfy = null;

        public zzf() {
            this.bqE = -1;
        }

        @Override // com.google.android.gms.internal.zzare, com.google.android.gms.internal.zzark
        public void zza(zzard zzardVar) throws IOException {
            if (this.zzfw != null && this.zzfw.length > 0) {
                for (int i = 0; i < this.zzfw.length; i++) {
                    byte[] bArr = this.zzfw[i];
                    if (bArr != null) {
                        zzardVar.zza(1, bArr);
                    }
                }
            }
            if (this.zzfr != null) {
                zzardVar.zza(2, this.zzfr);
            }
            if (this.zzfx != null) {
                zzardVar.zzae(3, this.zzfx.intValue());
            }
            if (this.zzfy != null) {
                zzardVar.zzae(4, this.zzfy.intValue());
            }
            super.zza(zzardVar);
        }

        @Override // com.google.android.gms.internal.zzark
        /* JADX INFO: renamed from: zzj, reason: merged with bridge method [inline-methods] */
        public zzf zzb(zzarc zzarcVar) throws IOException {
            while (true) {
                int iCw = zzarcVar.cw();
                switch (iCw) {
                    case 0:
                        break;
                    case 10:
                        int iZzc = zzarn.zzc(zzarcVar, 10);
                        int length = this.zzfw == null ? 0 : this.zzfw.length;
                        byte[][] bArr = new byte[iZzc + length][];
                        if (length != 0) {
                            System.arraycopy(this.zzfw, 0, bArr, 0, length);
                        }
                        while (length < bArr.length - 1) {
                            bArr[length] = zzarcVar.readBytes();
                            zzarcVar.cw();
                            length++;
                        }
                        bArr[length] = zzarcVar.readBytes();
                        this.zzfw = bArr;
                        break;
                    case 18:
                        this.zzfr = zzarcVar.readBytes();
                        break;
                    case 24:
                        int iCA = zzarcVar.cA();
                        switch (iCA) {
                            case 0:
                            case 1:
                                this.zzfx = Integer.valueOf(iCA);
                                break;
                        }
                        break;
                    case 32:
                        int iCA2 = zzarcVar.cA();
                        switch (iCA2) {
                            case 0:
                            case 1:
                                this.zzfy = Integer.valueOf(iCA2);
                                break;
                        }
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
        protected int zzx() {
            int iZzag;
            int iZzx = super.zzx();
            if (this.zzfw == null || this.zzfw.length <= 0) {
                iZzag = iZzx;
            } else {
                int iZzbg = 0;
                int i = 0;
                for (int i2 = 0; i2 < this.zzfw.length; i2++) {
                    byte[] bArr = this.zzfw[i2];
                    if (bArr != null) {
                        i++;
                        iZzbg += zzard.zzbg(bArr);
                    }
                }
                iZzag = iZzx + iZzbg + (i * 1);
            }
            if (this.zzfr != null) {
                iZzag += zzard.zzb(2, this.zzfr);
            }
            if (this.zzfx != null) {
                iZzag += zzard.zzag(3, this.zzfx.intValue());
            }
            return this.zzfy != null ? iZzag + zzard.zzag(4, this.zzfy.intValue()) : iZzag;
        }
    }
}
