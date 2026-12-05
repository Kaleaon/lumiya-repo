package com.google.android.gms.internal;

import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes3.dex */
final class zzanw implements zzaog<Date>, zzaop<Date> {
    private final DateFormat bkA;
    private final DateFormat bkB;
    private final DateFormat bkz;

    zzanw() {
        this(DateFormat.getDateTimeInstance(2, 2, Locale.US), DateFormat.getDateTimeInstance(2, 2));
    }

    public zzanw(int i, int i2) {
        this(DateFormat.getDateTimeInstance(i, i2, Locale.US), DateFormat.getDateTimeInstance(i, i2));
    }

    zzanw(String str) {
        this(new SimpleDateFormat(str, Locale.US), new SimpleDateFormat(str));
    }

    zzanw(DateFormat dateFormat, DateFormat dateFormat2) {
        this.bkz = dateFormat;
        this.bkA = dateFormat2;
        this.bkB = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        this.bkB.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    private Date zza(zzaoh zzaohVar) {
        Date date;
        synchronized (this.bkA) {
            try {
                date = this.bkA.parse(zzaohVar.aR());
            } catch (ParseException e) {
                try {
                    date = this.bkz.parse(zzaohVar.aR());
                } catch (ParseException e2) {
                    try {
                        date = this.bkB.parse(zzaohVar.aR());
                    } catch (ParseException e3) {
                        throw new zzaoq(zzaohVar.aR(), e3);
                    }
                }
            }
        }
        return date;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(zzanw.class.getSimpleName());
        sb.append('(').append(this.bkA.getClass().getSimpleName()).append(')');
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.zzaop
    public zzaoh zza(Date date, Type type, zzaoo zzaooVar) {
        zzaon zzaonVar;
        synchronized (this.bkA) {
            zzaonVar = new zzaon(this.bkz.format(date));
        }
        return zzaonVar;
    }

    @Override // com.google.android.gms.internal.zzaog
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public Date zzb(zzaoh zzaohVar, Type type, zzaof zzaofVar) throws zzaol {
        if (!(zzaohVar instanceof zzaon)) {
            throw new zzaol("The date should be a string value");
        }
        Date dateZza = zza(zzaohVar);
        if (type == Date.class) {
            return dateZza;
        }
        if (type == Timestamp.class) {
            return new Timestamp(dateZza.getTime());
        }
        if (type == java.sql.Date.class) {
            return new java.sql.Date(dateZza.getTime());
        }
        String strValueOf = String.valueOf(getClass());
        String strValueOf2 = String.valueOf(type);
        throw new IllegalArgumentException(new StringBuilder(String.valueOf(strValueOf).length() + 23 + String.valueOf(strValueOf2).length()).append(strValueOf).append(" cannot deserialize to ").append(strValueOf2).toString());
    }
}
