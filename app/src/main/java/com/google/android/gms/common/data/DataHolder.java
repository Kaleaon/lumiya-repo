package com.google.android.gms.common.data;

import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.CursorIndexOutOfBoundsException;
import android.database.CursorWindow;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zzac;
import com.google.common.logging.nano.Vr;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@KeepName
public final class DataHolder extends AbstractSafeParcelable implements Closeable {
    public static final Parcelable.Creator<DataHolder> CREATOR = new zze();
    private static final zza zV = new zza(new String[0], null) { // from class: com.google.android.gms.common.data.DataHolder.1
        @Override // com.google.android.gms.common.data.DataHolder.zza
        public zza zza(ContentValues contentValues) {
            throw new UnsupportedOperationException("Cannot add data to empty builder");
        }

        @Override // com.google.android.gms.common.data.DataHolder.zza
        public zza zzb(HashMap<String, Object> map) {
            throw new UnsupportedOperationException("Cannot add data to empty builder");
        }
    };
    boolean mClosed;
    private final int mVersionCode;
    private final int rR;
    private final String[] zO;
    Bundle zP;
    private final CursorWindow[] zQ;
    private final Bundle zR;
    int[] zS;
    int zT;
    private boolean zU;

    public static class zza {
        private String Aa;
        private final String[] zO;
        private final ArrayList<HashMap<String, Object>> zW;
        private final String zX;
        private final HashMap<Object, Integer> zY;
        private boolean zZ;

        private zza(String[] strArr, String str) {
            this.zO = (String[]) zzac.zzy(strArr);
            this.zW = new ArrayList<>();
            this.zX = str;
            this.zY = new HashMap<>();
            this.zZ = false;
            this.Aa = null;
        }

        private int zzc(HashMap<String, Object> map) {
            Object obj;
            if (this.zX != null && (obj = map.get(this.zX)) != null) {
                Integer num = this.zY.get(obj);
                if (num != null) {
                    return num.intValue();
                }
                this.zY.put(obj, Integer.valueOf(this.zW.size()));
                return -1;
            }
            return -1;
        }

        public zza zza(ContentValues contentValues) {
            com.google.android.gms.common.internal.zzc.zzu(contentValues);
            HashMap<String, Object> map = new HashMap<>(contentValues.size());
            for (Map.Entry<String, Object> entry : contentValues.valueSet()) {
                map.put(entry.getKey(), entry.getValue());
            }
            return zzb(map);
        }

        public zza zzb(HashMap<String, Object> map) {
            com.google.android.gms.common.internal.zzc.zzu(map);
            int iZzc = zzc(map);
            if (iZzc == -1) {
                this.zW.add(map);
            } else {
                this.zW.remove(iZzc);
                this.zW.add(iZzc, map);
            }
            this.zZ = false;
            return this;
        }

        public DataHolder zzgd(int i) {
            return new DataHolder(this, i, (Bundle) null);
        }
    }

    public static class zzb extends RuntimeException {
        public zzb(String str) {
            super(str);
        }
    }

    DataHolder(int i, String[] strArr, CursorWindow[] cursorWindowArr, int i2, Bundle bundle) {
        this.mClosed = false;
        this.zU = true;
        this.mVersionCode = i;
        this.zO = strArr;
        this.zQ = cursorWindowArr;
        this.rR = i2;
        this.zR = bundle;
    }

    private DataHolder(zza zzaVar, int i, Bundle bundle) {
        this(zzaVar.zO, zza(zzaVar, -1), i, bundle);
    }

    public DataHolder(String[] strArr, CursorWindow[] cursorWindowArr, int i, Bundle bundle) {
        this.mClosed = false;
        this.zU = true;
        this.mVersionCode = 1;
        this.zO = (String[]) zzac.zzy(strArr);
        this.zQ = (CursorWindow[]) zzac.zzy(cursorWindowArr);
        this.rR = i;
        this.zR = bundle;
        zzate();
    }

    public static DataHolder zza(int i, Bundle bundle) {
        return new DataHolder(zV, i, bundle);
    }

    private static CursorWindow[] zza(zza zzaVar, int i) {
        int i2;
        boolean z;
        CursorWindow cursorWindow;
        if (zzaVar.zO.length == 0) {
            return new CursorWindow[0];
        }
        List listSubList = (i < 0 || i >= zzaVar.zW.size()) ? zzaVar.zW : zzaVar.zW.subList(0, i);
        int size = listSubList.size();
        CursorWindow cursorWindow2 = new CursorWindow(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(cursorWindow2);
        cursorWindow2.setNumColumns(zzaVar.zO.length);
        int i3 = 0;
        boolean z2 = false;
        while (i3 < size) {
            try {
                if (!cursorWindow2.allocRow()) {
                    Log.d("DataHolder", new StringBuilder(72).append("Allocating additional cursor window for large data set (row ").append(i3).append(")").toString());
                    cursorWindow2 = new CursorWindow(false);
                    cursorWindow2.setStartPosition(i3);
                    cursorWindow2.setNumColumns(zzaVar.zO.length);
                    arrayList.add(cursorWindow2);
                    if (!cursorWindow2.allocRow()) {
                        Log.e("DataHolder", "Unable to allocate row to hold data.");
                        arrayList.remove(cursorWindow2);
                        return (CursorWindow[]) arrayList.toArray(new CursorWindow[arrayList.size()]);
                    }
                }
                Map map = (Map) listSubList.get(i3);
                boolean zPutDouble = true;
                for (int i4 = 0; i4 < zzaVar.zO.length && zPutDouble; i4++) {
                    String str = zzaVar.zO[i4];
                    Object obj = map.get(str);
                    if (obj == null) {
                        zPutDouble = cursorWindow2.putNull(i3, i4);
                    } else if (obj instanceof String) {
                        zPutDouble = cursorWindow2.putString((String) obj, i3, i4);
                    } else if (obj instanceof Long) {
                        zPutDouble = cursorWindow2.putLong(((Long) obj).longValue(), i3, i4);
                    } else if (obj instanceof Integer) {
                        zPutDouble = cursorWindow2.putLong(((Integer) obj).intValue(), i3, i4);
                    } else if (obj instanceof Boolean) {
                        zPutDouble = cursorWindow2.putLong(((Boolean) obj).booleanValue() ? 1L : 0L, i3, i4);
                    } else if (obj instanceof byte[]) {
                        zPutDouble = cursorWindow2.putBlob((byte[]) obj, i3, i4);
                    } else if (obj instanceof Double) {
                        zPutDouble = cursorWindow2.putDouble(((Double) obj).doubleValue(), i3, i4);
                    } else {
                        if (!(obj instanceof Float)) {
                            String strValueOf = String.valueOf(obj);
                            throw new IllegalArgumentException(new StringBuilder(String.valueOf(str).length() + 32 + String.valueOf(strValueOf).length()).append("Unsupported object for column ").append(str).append(": ").append(strValueOf).toString());
                        }
                        zPutDouble = cursorWindow2.putDouble(((Float) obj).floatValue(), i3, i4);
                    }
                }
                if (zPutDouble) {
                    i2 = i3;
                    z = false;
                    cursorWindow = cursorWindow2;
                } else {
                    if (z2) {
                        throw new zzb("Could not add the value to a new CursorWindow. The size of value may be larger than what a CursorWindow can handle.");
                    }
                    Log.d("DataHolder", new StringBuilder(74).append("Couldn't populate window data for row ").append(i3).append(" - allocating new window.").toString());
                    cursorWindow2.freeLastRow();
                    CursorWindow cursorWindow3 = new CursorWindow(false);
                    cursorWindow3.setStartPosition(i3);
                    cursorWindow3.setNumColumns(zzaVar.zO.length);
                    arrayList.add(cursorWindow3);
                    i2 = i3 - 1;
                    cursorWindow = cursorWindow3;
                    z = true;
                }
                z2 = z;
                cursorWindow2 = cursorWindow;
                i3 = i2 + 1;
            } catch (RuntimeException e) {
                int size2 = arrayList.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    ((CursorWindow) arrayList.get(i5)).close();
                }
                throw e;
            }
        }
        return (CursorWindow[]) arrayList.toArray(new CursorWindow[arrayList.size()]);
    }

    public static zza zzc(String[] strArr) {
        return new zza(strArr, null);
    }

    public static DataHolder zzgc(int i) {
        return zza(i, (Bundle) null);
    }

    private void zzi(String str, int i) {
        if (this.zP == null || !this.zP.containsKey(str)) {
            String strValueOf = String.valueOf(str);
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "No such column: ".concat(strValueOf) : new String("No such column: "));
        }
        if (isClosed()) {
            throw new IllegalArgumentException("Buffer is closed.");
        }
        if (i < 0 || i >= this.zT) {
            throw new CursorIndexOutOfBoundsException(i, this.zT);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            if (!this.mClosed) {
                this.mClosed = true;
                for (int i = 0; i < this.zQ.length; i++) {
                    this.zQ[i].close();
                }
            }
        }
    }

    protected void finalize() throws Throwable {
        try {
            if (this.zU && this.zQ.length > 0 && !isClosed()) {
                close();
                String strValueOf = String.valueOf(toString());
                Log.e("DataBuffer", new StringBuilder(String.valueOf(strValueOf).length() + Vr.VREvent.VrCore.ErrorCode.DON_CANCELLED).append("Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: ").append(strValueOf).append(")").toString());
            }
        } finally {
            super.finalize();
        }
    }

    public int getCount() {
        return this.zT;
    }

    public int getStatusCode() {
        return this.rR;
    }

    int getVersionCode() {
        return this.mVersionCode;
    }

    public boolean isClosed() {
        boolean z;
        synchronized (this) {
            z = this.mClosed;
        }
        return z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zze.zza(this, parcel, i);
    }

    public void zza(String str, int i, int i2, CharArrayBuffer charArrayBuffer) {
        zzi(str, i);
        this.zQ[i2].copyStringToBuffer(i, this.zP.getInt(str), charArrayBuffer);
    }

    public Bundle zzasz() {
        return this.zR;
    }

    public void zzate() {
        this.zP = new Bundle();
        for (int i = 0; i < this.zO.length; i++) {
            this.zP.putInt(this.zO[i], i);
        }
        this.zS = new int[this.zQ.length];
        int numRows = 0;
        for (int i2 = 0; i2 < this.zQ.length; i2++) {
            this.zS[i2] = numRows;
            numRows += this.zQ[i2].getNumRows() - (numRows - this.zQ[i2].getStartPosition());
        }
        this.zT = numRows;
    }

    String[] zzatf() {
        return this.zO;
    }

    CursorWindow[] zzatg() {
        return this.zQ;
    }

    public long zzb(String str, int i, int i2) {
        zzi(str, i);
        return this.zQ[i2].getLong(i, this.zP.getInt(str));
    }

    public int zzc(String str, int i, int i2) {
        zzi(str, i);
        return this.zQ[i2].getInt(i, this.zP.getInt(str));
    }

    public String zzd(String str, int i, int i2) {
        zzi(str, i);
        return this.zQ[i2].getString(i, this.zP.getInt(str));
    }

    public boolean zze(String str, int i, int i2) {
        zzi(str, i);
        return Long.valueOf(this.zQ[i2].getLong(i, this.zP.getInt(str))).longValue() == 1;
    }

    public float zzf(String str, int i, int i2) {
        zzi(str, i);
        return this.zQ[i2].getFloat(i, this.zP.getInt(str));
    }

    public byte[] zzg(String str, int i, int i2) {
        zzi(str, i);
        return this.zQ[i2].getBlob(i, this.zP.getInt(str));
    }

    public int zzgb(int i) {
        int i2 = 0;
        zzac.zzbr(i >= 0 && i < this.zT);
        while (i2 < this.zS.length) {
            if (i < this.zS[i2]) {
                i2--;
                break;
            }
            i2++;
        }
        return i2 == this.zS.length ? i2 - 1 : i2;
    }

    public Uri zzh(String str, int i, int i2) {
        String strZzd = zzd(str, i, i2);
        if (strZzd == null) {
            return null;
        }
        return Uri.parse(strZzd);
    }

    public boolean zzhm(String str) {
        return this.zP.containsKey(str);
    }

    public boolean zzi(String str, int i, int i2) {
        zzi(str, i);
        return this.zQ[i2].isNull(i, this.zP.getInt(str));
    }
}
