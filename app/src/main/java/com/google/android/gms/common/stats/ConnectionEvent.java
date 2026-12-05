package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class ConnectionEvent extends StatsEvent {
    public static final Parcelable.Creator<ConnectionEvent> CREATOR = new zza();
    private final long DM;
    private int DN;
    private final String DO;
    private final String DP;
    private final String DQ;
    private final String DR;
    private final String DS;
    private final String DT;
    private final long DU;
    private final long DV;
    private long DW;
    final int mVersionCode;

    ConnectionEvent(int i, long j, int i2, String str, String str2, String str3, String str4, String str5, String str6, long j2, long j3) {
        this.mVersionCode = i;
        this.DM = j;
        this.DN = i2;
        this.DO = str;
        this.DP = str2;
        this.DQ = str3;
        this.DR = str4;
        this.DW = -1L;
        this.DS = str5;
        this.DT = str6;
        this.DU = j2;
        this.DV = j3;
    }

    public ConnectionEvent(long j, int i, String str, String str2, String str3, String str4, String str5, String str6, long j2, long j3) {
        this(1, j, i, str, str2, str3, str4, str5, str6, j2, j3);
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
        zza.zza(this, parcel, i);
    }

    public String zzawk() {
        return this.DO;
    }

    public String zzawl() {
        return this.DP;
    }

    public String zzawm() {
        return this.DQ;
    }

    public String zzawn() {
        return this.DR;
    }

    public String zzawo() {
        return this.DS;
    }

    public String zzawp() {
        return this.DT;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public long zzawq() {
        return this.DW;
    }

    public long zzawr() {
        return this.DV;
    }

    public long zzaws() {
        return this.DU;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public String zzawt() {
        String strValueOf = String.valueOf("\t");
        String strValueOf2 = String.valueOf(zzawk());
        String strValueOf3 = String.valueOf(zzawl());
        String strValueOf4 = String.valueOf("\t");
        String strValueOf5 = String.valueOf(zzawm());
        String strValueOf6 = String.valueOf(zzawn());
        String strValueOf7 = String.valueOf("\t");
        String str = this.DS == null ? "" : this.DS;
        String strValueOf8 = String.valueOf("\t");
        return new StringBuilder(String.valueOf(strValueOf).length() + 22 + String.valueOf(strValueOf2).length() + String.valueOf(strValueOf3).length() + String.valueOf(strValueOf4).length() + String.valueOf(strValueOf5).length() + String.valueOf(strValueOf6).length() + String.valueOf(strValueOf7).length() + String.valueOf(str).length() + String.valueOf(strValueOf8).length()).append(strValueOf).append(strValueOf2).append("/").append(strValueOf3).append(strValueOf4).append(strValueOf5).append("/").append(strValueOf6).append(strValueOf7).append(str).append(strValueOf8).append(zzawr()).toString();
    }
}
