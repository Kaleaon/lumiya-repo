package com.google.android.gms.internal;

import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes3.dex */
public final class zzrt extends Drawable implements Drawable.Callback {
    private int AD;
    private int AE;
    private int AF;
    private int AG;
    private int AH;
    private boolean AI;
    private zzb AJ;
    private Drawable AK;
    private Drawable AL;
    private boolean AM;
    private boolean AN;
    private boolean AO;
    private int AP;
    private boolean Ax;
    private long bZ;
    private int mFrom;

    private static final class zza extends Drawable {
        private static final zza AQ = new zza();
        private static final C0042zza AR = new C0042zza();

        /* JADX INFO: renamed from: com.google.android.gms.internal.zzrt$zza$zza, reason: collision with other inner class name */
        private static final class C0042zza extends Drawable.ConstantState {
            private C0042zza() {
            }

            @Override // android.graphics.drawable.Drawable.ConstantState
            public int getChangingConfigurations() {
                return 0;
            }

            @Override // android.graphics.drawable.Drawable.ConstantState
            public Drawable newDrawable() {
                return zza.AQ;
            }
        }

        private zza() {
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
        }

        @Override // android.graphics.drawable.Drawable
        public Drawable.ConstantState getConstantState() {
            return AR;
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -2;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }
    }

    static final class zzb extends Drawable.ConstantState {
        int AS;
        int mChangingConfigurations;

        zzb(zzb zzbVar) {
            if (zzbVar != null) {
                this.mChangingConfigurations = zzbVar.mChangingConfigurations;
                this.AS = zzbVar.AS;
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.mChangingConfigurations;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new zzrt(this);
        }
    }

    public zzrt(Drawable drawable, Drawable drawable2) {
        this(null);
        drawable = drawable == null ? zza.AQ : drawable;
        this.AK = drawable;
        drawable.setCallback(this);
        this.AJ.AS |= drawable.getChangingConfigurations();
        drawable2 = drawable2 == null ? zza.AQ : drawable2;
        this.AL = drawable2;
        drawable2.setCallback(this);
        this.AJ.AS |= drawable2.getChangingConfigurations();
    }

    zzrt(zzb zzbVar) {
        this.AD = 0;
        this.AF = 255;
        this.AH = 0;
        this.Ax = true;
        this.AJ = new zzb(zzbVar);
    }

    public boolean canConstantState() {
        if (!this.AM) {
            this.AN = (this.AK.getConstantState() == null || this.AL.getConstantState() == null) ? false : true;
            this.AM = true;
        }
        return this.AN;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z = true;
        boolean z2 = false;
        switch (this.AD) {
            case 1:
                this.bZ = SystemClock.uptimeMillis();
                this.AD = 2;
                break;
            case 2:
                if (this.bZ >= 0) {
                    float fUptimeMillis = (SystemClock.uptimeMillis() - this.bZ) / this.AG;
                    z = fUptimeMillis >= 1.0f;
                    if (z) {
                        this.AD = 0;
                    }
                    this.AH = (int) ((Math.min(fUptimeMillis, 1.0f) * (this.AE + 0)) + 0.0f);
                    break;
                }
            default:
                z2 = z;
                break;
        }
        int i = this.AH;
        boolean z3 = this.Ax;
        Drawable drawable = this.AK;
        Drawable drawable2 = this.AL;
        if (z2) {
            if (!z3 || i == 0) {
                drawable.draw(canvas);
            }
            if (i == this.AF) {
                drawable2.setAlpha(this.AF);
                drawable2.draw(canvas);
                return;
            }
            return;
        }
        if (z3) {
            drawable.setAlpha(this.AF - i);
        }
        drawable.draw(canvas);
        if (z3) {
            drawable.setAlpha(this.AF);
        }
        if (i > 0) {
            drawable2.setAlpha(i);
            drawable2.draw(canvas);
            drawable2.setAlpha(this.AF);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.AJ.mChangingConfigurations | this.AJ.AS;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (!canConstantState()) {
            return null;
        }
        this.AJ.mChangingConfigurations = getChangingConfigurations();
        return this.AJ;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return Math.max(this.AK.getIntrinsicHeight(), this.AL.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.max(this.AK.getIntrinsicWidth(), this.AL.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (!this.AO) {
            this.AP = Drawable.resolveOpacity(this.AK.getOpacity(), this.AL.getOpacity());
            this.AO = true;
        }
        return this.AP;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    @TargetApi(11)
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback;
        if (!com.google.android.gms.common.util.zzs.zzaxk() || (callback = getCallback()) == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.AI && super.mutate() == this) {
            if (!canConstantState()) {
                throw new IllegalStateException("One or more children of this LayerDrawable does not have constant state; this drawable cannot be mutated.");
            }
            this.AK.mutate();
            this.AL.mutate();
            this.AI = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.AK.setBounds(rect);
        this.AL.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    @TargetApi(11)
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback;
        if (!com.google.android.gms.common.util.zzs.zzaxk() || (callback = getCallback()) == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.AH == this.AF) {
            this.AH = i;
        }
        this.AF = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.AK.setColorFilter(colorFilter);
        this.AL.setColorFilter(colorFilter);
    }

    public void startTransition(int i) {
        this.mFrom = 0;
        this.AE = this.AF;
        this.AH = 0;
        this.AG = i;
        this.AD = 1;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    @TargetApi(11)
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback;
        if (!com.google.android.gms.common.util.zzs.zzaxk() || (callback = getCallback()) == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public Drawable zzatn() {
        return this.AL;
    }
}
