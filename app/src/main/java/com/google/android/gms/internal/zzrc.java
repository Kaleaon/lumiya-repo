package com.google.android.gms.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.v4.util.ArrayMap;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
@TargetApi(11)
public final class zzrc extends Fragment implements zzrb {
    private static WeakHashMap<Activity, WeakReference<zzrc>> yZ = new WeakHashMap<>();
    private Bundle zb;
    private Map<String, zzra> za = new ArrayMap();
    private int zzbqm = 0;

    private void zzb(final String str, @NonNull final zzra zzraVar) {
        if (this.zzbqm > 0) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.google.android.gms.internal.zzrc.1
                @Override // java.lang.Runnable
                public void run() {
                    if (zzrc.this.zzbqm >= 1) {
                        zzraVar.onCreate(zzrc.this.zb != null ? zzrc.this.zb.getBundle(str) : null);
                    }
                    if (zzrc.this.zzbqm >= 2) {
                        zzraVar.onStart();
                    }
                    if (zzrc.this.zzbqm >= 3) {
                        zzraVar.onStop();
                    }
                    if (zzrc.this.zzbqm >= 4) {
                        zzraVar.onDestroy();
                    }
                }
            });
        }
    }

    public static zzrc zzt(Activity activity) {
        zzrc zzrcVar;
        WeakReference<zzrc> weakReference = yZ.get(activity);
        if (weakReference == null || (zzrcVar = weakReference.get()) == null) {
            try {
                zzrcVar = (zzrc) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (zzrcVar == null || zzrcVar.isRemoving()) {
                    zzrcVar = new zzrc();
                    activity.getFragmentManager().beginTransaction().add(zzrcVar, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                yZ.put(activity, new WeakReference<>(zzrcVar));
            } catch (ClassCastException e) {
                throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
            }
        }
        return zzrcVar;
    }

    @Override // android.app.Fragment
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator<zzra> it = this.za.values().iterator();
        while (it.hasNext()) {
            it.next().dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // android.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator<zzra> it = this.za.values().iterator();
        while (it.hasNext()) {
            it.next().onActivityResult(i, i2, intent);
        }
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.zzbqm = 1;
        this.zb = bundle;
        for (Map.Entry<String, zzra> entry : this.za.entrySet()) {
            entry.getValue().onCreate(bundle != null ? bundle.getBundle(entry.getKey()) : null);
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onStop();
        this.zzbqm = 4;
        Iterator<zzra> it = this.za.values().iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
    }

    @Override // android.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle == null) {
            return;
        }
        for (Map.Entry<String, zzra> entry : this.za.entrySet()) {
            Bundle bundle2 = new Bundle();
            entry.getValue().onSaveInstanceState(bundle2);
            bundle.putBundle(entry.getKey(), bundle2);
        }
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStop();
        this.zzbqm = 2;
        Iterator<zzra> it = this.za.values().iterator();
        while (it.hasNext()) {
            it.next().onStart();
        }
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.zzbqm = 3;
        Iterator<zzra> it = this.za.values().iterator();
        while (it.hasNext()) {
            it.next().onStop();
        }
    }

    @Override // com.google.android.gms.internal.zzrb
    public <T extends zzra> T zza(String str, Class<T> cls) {
        return cls.cast(this.za.get(str));
    }

    @Override // com.google.android.gms.internal.zzrb
    public void zza(String str, @NonNull zzra zzraVar) {
        if (this.za.containsKey(str)) {
            throw new IllegalArgumentException(new StringBuilder(String.valueOf(str).length() + 59).append("LifecycleCallback with tag ").append(str).append(" already added to this fragment.").toString());
        }
        this.za.put(str, zzraVar);
        zzb(str, zzraVar);
    }

    @Override // com.google.android.gms.internal.zzrb
    public Activity zzasq() {
        return getActivity();
    }
}
