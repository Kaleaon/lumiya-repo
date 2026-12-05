package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class WakeLockEvent extends StatsEvent {
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new zzg();
    private final long DM;
    private int DN;
    private final long DU;
    private long DW;
    private final String EA;
    private final int EB;
    private final List<String> EC;
    private final String ED;
    private int EE;
    private final String EF;
    private final float EG;
    private final String Ey;
    private final String Ez;
    private final long mTimeout;
    final int mVersionCode;

    WakeLockEvent(int i, long j, int i2, String str, int i3, List<String> list, String str2, long j2, int i4, String str3, String str4, float f, long j3, String str5) {
        this.mVersionCode = i;
        this.DM = j;
        this.DN = i2;
        this.Ey = str;
        this.Ez = str3;
        this.EA = str5;
        this.EB = i3;
        this.DW = -1L;
        this.EC = list;
        this.ED = str2;
        this.DU = j2;
        this.EE = i4;
        this.EF = str4;
        this.EG = f;
        this.mTimeout = j3;
    }

    public WakeLockEvent(long j, int i, String str, int i2, List<String> list, String str2, long j2, int i3, String str3, String str4, float f, long j3, String str5) {
        this(2, j, i, str, i2, list, str2, j2, i3, str3, str4, f, j3, str5);
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public int getEventType() {
        return this.DN;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public long getTimeMillis() {
        return this.DM;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzg.zza(this, parcel, i);
    }

    public String zzawp() {
        return this.ED;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public long zzawq() {
        return this.DW;
    }

    public long zzaws() {
        return this.DU;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public String zzawt() {
        String strValueOf = String.valueOf("\t");
        String strValueOf2 = String.valueOf(zzaww());
        String strValueOf3 = String.valueOf("\t");
        int iZzawz = zzawz();
        String strValueOf4 = String.valueOf("\t");
        String strJoin = zzaxa() == null ? "" : TextUtils.join(",", zzaxa());
        String strValueOf5 = String.valueOf("\t");
        int iZzaxb = zzaxb();
        String strValueOf6 = String.valueOf("\t");
        String strZzawx = zzawx() == null ? "" : zzawx();
        String strValueOf7 = String.valueOf("\t");
        String strZzaxc = zzaxc() == null ? "" : zzaxc();
        String strValueOf8 = String.valueOf("\t");
        float fZzaxd = zzaxd();
        String strValueOf9 = String.valueOf("\t");
        String strZzawy = zzawy() == null ? "" : zzawy();
        return new StringBuilder(String.valueOf(strValueOf).length() + 37 + String.valueOf(strValueOf2).length() + String.valueOf(strValueOf3).length() + String.valueOf(strValueOf4).length() + String.valueOf(strJoin).length() + String.valueOf(strValueOf5).length() + String.valueOf(strValueOf6).length() + String.valueOf(strZzawx).length() + String.valueOf(strValueOf7).length() + String.valueOf(strZzaxc).length() + String.valueOf(strValueOf8).length() + String.valueOf(strValueOf9).length() + String.valueOf(strZzawy).length()).append(strValueOf).append(strValueOf2).append(strValueOf3).append(iZzawz).append(strValueOf4).append(strJoin).append(strValueOf5).append(iZzaxb).append(strValueOf6).append(strZzawx).append(strValueOf7).append(strZzaxc).append(strValueOf8).append(fZzaxd).append(strValueOf9).append(strZzawy).toString();
    }

    public String zzaww() {
        return this.Ey;
    }

    public String zzawx() {
        return this.Ez;
    }

    public String zzawy() {
        return this.EA;
    }

    public int zzawz() {
        return this.EB;
    }

    public List<String> zzaxa() {
        return this.EC;
    }

    public int zzaxb() {
        return this.EE;
    }

    public String zzaxc() {
        return this.EF;
    }

    public float zzaxd() {
        return this.EG;
    }

    public long zzaxe() {
        return this.mTimeout;
    }
}
