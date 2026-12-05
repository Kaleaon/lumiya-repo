package com.google.android.gms.dynamic;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.internal.zzi;
import com.google.android.gms.dynamic.LifecycleDelegate;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zza<T extends LifecycleDelegate> {
    private T Oi;
    private Bundle Oj;
    private LinkedList<InterfaceC0032zza> Ok;
    private final zzf<T> Ol = (zzf<T>) new zzf<T>() { // from class: com.google.android.gms.dynamic.zza.1
        @Override // com.google.android.gms.dynamic.zzf
        public void zza(T t) {
            zza.this.Oi = t;
            Iterator it = zza.this.Ok.iterator();
            while (it.hasNext()) {
                ((InterfaceC0032zza) it.next()).zzb(zza.this.Oi);
            }
            zza.this.Ok.clear();
            zza.this.Oj = null;
        }
    };

    /* JADX INFO: renamed from: com.google.android.gms.dynamic.zza$zza, reason: collision with other inner class name */
    private interface InterfaceC0032zza {
        int getState();

        void zzb(LifecycleDelegate lifecycleDelegate);
    }

    private void zza(Bundle bundle, InterfaceC0032zza interfaceC0032zza) {
        if (this.Oi != null) {
            interfaceC0032zza.zzb(this.Oi);
            return;
        }
        if (this.Ok == null) {
            this.Ok = new LinkedList<>();
        }
        this.Ok.add(interfaceC0032zza);
        if (bundle != null) {
            if (this.Oj == null) {
                this.Oj = (Bundle) bundle.clone();
            } else {
                this.Oj.putAll(bundle);
            }
        }
        zza(this.Ol);
    }

    public static void zzb(FrameLayout frameLayout) {
        final Context context = frameLayout.getContext();
        final int iIsGooglePlayServicesAvailable = GooglePlayServicesUtil.isGooglePlayServicesAvailable(context);
        String strZzi = zzi.zzi(context, iIsGooglePlayServicesAvailable);
        String strZzk = zzi.zzk(context, iIsGooglePlayServicesAvailable);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(strZzi);
        linearLayout.addView(textView);
        if (strZzk != null) {
            Button button = new Button(context);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(strZzk);
            linearLayout.addView(button);
            button.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.gms.dynamic.zza.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    context.startActivity(GooglePlayServicesUtil.zzfm(iIsGooglePlayServicesAvailable));
                }
            });
        }
    }

    private void zzno(int i) {
        while (!this.Ok.isEmpty() && this.Ok.getLast().getState() >= i) {
            this.Ok.removeLast();
        }
    }

    public void onCreate(final Bundle bundle) {
        zza(bundle, new InterfaceC0032zza() { // from class: com.google.android.gms.dynamic.zza.3
            @Override // com.google.android.gms.dynamic.zza.InterfaceC0032zza
            public int getState() {
                return 1;
            }

            @Override // com.google.android.gms.dynamic.zza.InterfaceC0032zza
            public void zzb(LifecycleDelegate lifecycleDelegate) {
                zza.this.Oi.onCreate(bundle);
            }
        });
    }

    public View onCreateView(final LayoutInflater layoutInflater, final ViewGroup viewGroup, final Bundle bundle) {
        final FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        zza(bundle, new InterfaceC0032zza() { // from class: com.google.android.gms.dynamic.zza.4
            @Override // com.google.android.gms.dynamic.zza.InterfaceC0032zza
            public int getState() {
                return 2;
            }

            @Override // com.google.android.gms.dynamic.zza.InterfaceC0032zza
            public void zzb(LifecycleDelegate lifecycleDelegate) {
                frameLayout.removeAllViews();
                frameLayout.addView(zza.this.Oi.onCreateView(layoutInflater, viewGroup, bundle));
            }
        });
        if (this.Oi == null) {
            zza(frameLayout);
        }
        return frameLayout;
    }

    public void onDestroy() {
        if (this.Oi != null) {
            this.Oi.onDestroy();
        } else {
            zzno(1);
        }
    }

    public void onDestroyView() {
        if (this.Oi != null) {
            this.Oi.onDestroyView();
        } else {
            zzno(2);
        }
    }

    public void onInflate(final Activity activity, final Bundle bundle, final Bundle bundle2) {
        zza(bundle2, new InterfaceC0032zza() { // from class: com.google.android.gms.dynamic.zza.2
            @Override // com.google.android.gms.dynamic.zza.InterfaceC0032zza
            public int getState() {
                return 0;
            }

            @Override // com.google.android.gms.dynamic.zza.InterfaceC0032zza
            public void zzb(LifecycleDelegate lifecycleDelegate) {
                zza.this.Oi.onInflate(activity, bundle, bundle2);
            }
        });
    }

    public void onLowMemory() {
        if (this.Oi != null) {
            this.Oi.onLowMemory();
        }
    }

    public void onPause() {
        if (this.Oi != null) {
            this.Oi.onPause();
        } else {
            zzno(5);
        }
    }

    public void onResume() {
        zza((Bundle) null, new InterfaceC0032zza() { // from class: com.google.android.gms.dynamic.zza.7
            @Override // com.google.android.gms.dynamic.zza.InterfaceC0032zza
            public int getState() {
                return 5;
            }

            @Override // com.google.android.gms.dynamic.zza.InterfaceC0032zza
            public void zzb(LifecycleDelegate lifecycleDelegate) {
                zza.this.Oi.onResume();
            }
        });
    }

    public void onSaveInstanceState(Bundle bundle) {
        if (this.Oi != null) {
            this.Oi.onSaveInstanceState(bundle);
        } else if (this.Oj != null) {
            bundle.putAll(this.Oj);
        }
    }

    public void onStart() {
        zza((Bundle) null, new InterfaceC0032zza() { // from class: com.google.android.gms.dynamic.zza.6
            @Override // com.google.android.gms.dynamic.zza.InterfaceC0032zza
            public int getState() {
                return 4;
            }

            @Override // com.google.android.gms.dynamic.zza.InterfaceC0032zza
            public void zzb(LifecycleDelegate lifecycleDelegate) {
                zza.this.Oi.onStart();
            }
        });
    }

    public void onStop() {
        if (this.Oi != null) {
            this.Oi.onStop();
        } else {
            zzno(4);
        }
    }

    protected void zza(FrameLayout frameLayout) {
        zzb(frameLayout);
    }

    protected abstract void zza(zzf<T> zzfVar);

    public T zzbdt() {
        return this.Oi;
    }
}
