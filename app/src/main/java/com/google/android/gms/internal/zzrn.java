package com.google.android.gms.internal;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.util.ArrayMap;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzrn extends Fragment implements zzrb {
    private static WeakHashMap<FragmentActivity, WeakReference<zzrn>> yZ = new WeakHashMap<>();
    private Bundle zb;
    private Map<String, zzra> za = new ArrayMap();
    private int zzbqm = 0;

    public static zzrn zza(FragmentActivity fragmentActivity) {
        zzrn zzrnVar;
        WeakReference<zzrn> weakReference = yZ.get(fragmentActivity);
        if (weakReference == null || (zzrnVar = weakReference.get()) == null) {
            try {
                zzrnVar = (zzrn) fragmentActivity.getSupportFragmentManager().findFragmentByTag("SupportLifecycleFragmentImpl");
                if (zzrnVar == null || zzrnVar.isRemoving()) {
                    zzrnVar = new zzrn();
                    fragmentActivity.getSupportFragmentManager().beginTransaction().add(zzrnVar, "SupportLifecycleFragmentImpl").commitAllowingStateLoss();
                }
                yZ.put(fragmentActivity, new WeakReference<>(zzrnVar));
            } catch (ClassCastException e) {
                throw new IllegalStateException("Fragment with tag SupportLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
            }
        }
        return zzrnVar;
    }

    private void zzb(final String str, @NonNull final zzra zzraVar) {
        if (this.zzbqm > 0) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.google.android.gms.internal.zzrn.1
                @Override // java.lang.Runnable
                public void run() {
                    if (zzrn.this.zzbqm >= 1) {
                        zzraVar.onCreate(zzrn.this.zb != null ? zzrn.this.zb.getBundle(str) : null);
                    }
                    if (zzrn.this.zzbqm >= 2) {
                        zzraVar.onStart();
                    }
                    if (zzrn.this.zzbqm >= 3) {
                        zzraVar.onStop();
                    }
                    if (zzrn.this.zzbqm >= 4) {
                        zzraVar.onDestroy();
                    }
                }
            });
        }
    }

    @Override // android.support.v4.app.Fragment
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator<zzra> it = this.za.values().iterator();
        while (it.hasNext()) {
            it.next().dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator<zzra> it = this.za.values().iterator();
        while (it.hasNext()) {
            it.next().onActivityResult(i, i2, intent);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.zzbqm = 1;
        this.zb = bundle;
        for (Map.Entry<String, zzra> entry : this.za.entrySet()) {
            entry.getValue().onCreate(bundle != null ? bundle.getBundle(entry.getKey()) : null);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onStop();
        this.zzbqm = 4;
        Iterator<zzra> it = this.za.values().iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
    }

    @Override // android.support.v4.app.Fragment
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

    @Override // android.support.v4.app.Fragment
    public void onStart() {
        super.onStop();
        this.zzbqm = 2;
        Iterator<zzra> it = this.za.values().iterator();
        while (it.hasNext()) {
            it.next().onStart();
        }
    }

    @Override // android.support.v4.app.Fragment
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
    /* JADX INFO: renamed from: zzass, reason: merged with bridge method [inline-methods] */
    public FragmentActivity zzasq() {
        return getActivity();
    }
}
