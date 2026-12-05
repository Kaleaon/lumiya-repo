package com.google.android.gms.common.data;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzf<T> extends AbstractDataBuffer<T> {
    private boolean Ab;
    private ArrayList<Integer> Ac;

    protected zzf(DataHolder dataHolder) {
        super(dataHolder);
        this.Ab = false;
    }

    private void zzati() {
        synchronized (this) {
            if (!this.Ab) {
                int count = this.xi.getCount();
                this.Ac = new ArrayList<>();
                if (count > 0) {
                    this.Ac.add(0);
                    String strZzath = zzath();
                    String strZzd = this.xi.zzd(strZzath, 0, this.xi.zzgb(0));
                    int i = 1;
                    while (i < count) {
                        int iZzgb = this.xi.zzgb(i);
                        String strZzd2 = this.xi.zzd(strZzath, i, iZzgb);
                        if (strZzd2 == null) {
                            throw new NullPointerException(new StringBuilder(String.valueOf(strZzath).length() + 78).append("Missing value for markerColumn: ").append(strZzath).append(", at row: ").append(i).append(", for window: ").append(iZzgb).toString());
                        }
                        if (strZzd2.equals(strZzd)) {
                            strZzd2 = strZzd;
                        } else {
                            this.Ac.add(Integer.valueOf(i));
                        }
                        i++;
                        strZzd = strZzd2;
                    }
                }
                this.Ab = true;
            }
        }
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    public final T get(int i) {
        zzati();
        return zzl(zzgf(i), zzgg(i));
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    public int getCount() {
        zzati();
        return this.Ac.size();
    }

    protected abstract String zzath();

    protected String zzatj() {
        return null;
    }

    int zzgf(int i) {
        if (i < 0 || i >= this.Ac.size()) {
            throw new IllegalArgumentException(new StringBuilder(53).append("Position ").append(i).append(" is out of bounds for this buffer").toString());
        }
        return this.Ac.get(i).intValue();
    }

    protected int zzgg(int i) {
        if (i < 0 || i == this.Ac.size()) {
            return 0;
        }
        int count = i == this.Ac.size() + (-1) ? this.xi.getCount() - this.Ac.get(i).intValue() : this.Ac.get(i + 1).intValue() - this.Ac.get(i).intValue();
        if (count != 1) {
            return count;
        }
        int iZzgf = zzgf(i);
        int iZzgb = this.xi.zzgb(iZzgf);
        String strZzatj = zzatj();
        if (strZzatj == null || this.xi.zzd(strZzatj, iZzgf, iZzgb) != null) {
            return count;
        }
        return 0;
    }

    protected abstract T zzl(int i, int i2);
}
