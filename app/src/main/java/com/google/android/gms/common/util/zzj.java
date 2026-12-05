package com.google.android.gms.common.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import android.os.SystemClock;
import com.lumiyaviewer.lumiya.render.avatar.AnimationSequenceInfo;

/* JADX INFO: loaded from: classes3.dex */
public final class zzj {
    private static long EQ;
    private static IntentFilter EP = new IntentFilter("android.intent.action.BATTERY_CHANGED");
    private static float ER = Float.NaN;

    @TargetApi(20)
    public static boolean zzb(PowerManager powerManager) {
        return zzs.zzaxs() ? powerManager.isInteractive() : powerManager.isScreenOn();
    }

    @TargetApi(20)
    public static int zzcn(Context context) {
        if (context == null || context.getApplicationContext() == null) {
            return -1;
        }
        Intent intentRegisterReceiver = context.getApplicationContext().registerReceiver(null, EP);
        boolean z = ((intentRegisterReceiver == null ? 0 : intentRegisterReceiver.getIntExtra("plugged", 0)) & 7) != 0;
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            return -1;
        }
        return ((zzb(powerManager) ? 1 : 0) << 1) | (z ? 1 : 0);
    }

    public static synchronized float zzco(Context context) {
        float f;
        if (SystemClock.elapsedRealtime() - EQ >= AnimationSequenceInfo.MAX_ANIMATION_LENGTH || Float.isNaN(ER)) {
            Intent intentRegisterReceiver = context.getApplicationContext().registerReceiver(null, EP);
            if (intentRegisterReceiver != null) {
                ER = intentRegisterReceiver.getIntExtra("level", -1) / intentRegisterReceiver.getIntExtra("scale", -1);
            }
            EQ = SystemClock.elapsedRealtime();
            f = ER;
        } else {
            f = ER;
        }
        return f;
    }
}
