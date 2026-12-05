package com.google.android.gms.drive.events;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import com.google.android.gms.common.util.zzy;
import com.google.android.gms.drive.internal.OnEventResponse;
import com.google.android.gms.drive.internal.zzao;
import com.google.android.gms.drive.internal.zzz;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public abstract class DriveEventService extends Service implements ChangeListener, CompletionListener, zzc, zzq {
    public static final String ACTION_HANDLE_EVENT = "com.google.android.gms.drive.events.HANDLE_EVENT";
    int AV;
    private CountDownLatch Iu;
    zza Iv;
    boolean Iw;
    private final String mName;

    final class zza extends Handler {
        zza() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Message zzb(OnEventResponse onEventResponse) {
            return obtainMessage(1, onEventResponse);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Message zzbbv() {
            return obtainMessage(2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            zzz.zzae("DriveEventService", new StringBuilder(38).append("handleMessage message type:").append(message.what).toString());
            switch (message.what) {
                case 1:
                    DriveEventService.this.zza((OnEventResponse) message.obj);
                    break;
                case 2:
                    getLooper().quit();
                    break;
                default:
                    zzz.zzaf("DriveEventService", new StringBuilder(35).append("Unexpected message type:").append(message.what).toString());
                    break;
            }
        }
    }

    final class zzb extends zzao.zza {
        zzb() {
        }

        @Override // com.google.android.gms.drive.internal.zzao
        public void zzc(OnEventResponse onEventResponse) throws RemoteException {
            synchronized (DriveEventService.this) {
                String strValueOf = String.valueOf(onEventResponse);
                zzz.zzae("DriveEventService", new StringBuilder(String.valueOf(strValueOf).length() + 9).append("onEvent: ").append(strValueOf).toString());
                DriveEventService.this.zzbbu();
                if (DriveEventService.this.Iv != null) {
                    DriveEventService.this.Iv.sendMessage(DriveEventService.this.Iv.zzb(onEventResponse));
                } else {
                    zzz.zzag("DriveEventService", "Receiving event before initialize is completed.");
                }
            }
        }
    }

    protected DriveEventService() {
        this("DriveEventService");
    }

    protected DriveEventService(String str) {
        this.Iw = false;
        this.AV = -1;
        this.mName = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zza(OnEventResponse onEventResponse) {
        DriveEvent driveEventZzbco = onEventResponse.zzbco();
        String strValueOf = String.valueOf(driveEventZzbco);
        zzz.zzae("DriveEventService", new StringBuilder(String.valueOf(strValueOf).length() + 20).append("handleEventMessage: ").append(strValueOf).toString());
        try {
            switch (driveEventZzbco.getType()) {
                case 1:
                    onChange((ChangeEvent) driveEventZzbco);
                    break;
                case 2:
                    onCompletion((CompletionEvent) driveEventZzbco);
                    break;
                case 3:
                case 5:
                case 6:
                default:
                    String str = this.mName;
                    String strValueOf2 = String.valueOf(driveEventZzbco);
                    zzz.zzaf(str, new StringBuilder(String.valueOf(strValueOf2).length() + 17).append("Unhandled event: ").append(strValueOf2).toString());
                    break;
                case 4:
                    zza((ChangesAvailableEvent) driveEventZzbco);
                    break;
                case 7:
                    zza((TransferStateEvent) driveEventZzbco);
                    break;
            }
        } catch (Exception e) {
            String str2 = this.mName;
            String strValueOf3 = String.valueOf(driveEventZzbco);
            zzz.zza(str2, e, new StringBuilder(String.valueOf(strValueOf3).length() + 22).append("Error handling event: ").append(strValueOf3).toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzbbu() throws SecurityException {
        int callingUid = getCallingUid();
        if (callingUid == this.AV) {
            return;
        }
        if (!zzy.zzf(this, callingUid)) {
            throw new SecurityException("Caller is not GooglePlayServices");
        }
        this.AV = callingUid;
    }

    protected int getCallingUid() {
        return Binder.getCallingUid();
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.google.android.gms.drive.events.DriveEventService$1] */
    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        IBinder iBinderAsBinder;
        if (ACTION_HANDLE_EVENT.equals(intent.getAction())) {
            if (this.Iv == null && !this.Iw) {
                this.Iw = true;
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                this.Iu = new CountDownLatch(1);
                new Thread() { // from class: com.google.android.gms.drive.events.DriveEventService.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            Looper.prepare();
                            DriveEventService.this.Iv = DriveEventService.this.new zza();
                            DriveEventService.this.Iw = false;
                            countDownLatch.countDown();
                            zzz.zzae("DriveEventService", "Bound and starting loop");
                            Looper.loop();
                            zzz.zzae("DriveEventService", "Finished loop");
                        } finally {
                            if (DriveEventService.this.Iu != null) {
                                DriveEventService.this.Iu.countDown();
                            }
                        }
                    }
                }.start();
                try {
                    if (!countDownLatch.await(5000L, TimeUnit.MILLISECONDS)) {
                        zzz.zzag("DriveEventService", "Failed to synchronously initialize event handler.");
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException("Unable to start event handler", e);
                }
            }
            iBinderAsBinder = new zzb().asBinder();
        } else {
            iBinderAsBinder = null;
        }
        return iBinderAsBinder;
    }

    @Override // com.google.android.gms.drive.events.ChangeListener
    public void onChange(ChangeEvent changeEvent) {
        String str = this.mName;
        String strValueOf = String.valueOf(changeEvent);
        zzz.zzaf(str, new StringBuilder(String.valueOf(strValueOf).length() + 24).append("Unhandled change event: ").append(strValueOf).toString());
    }

    @Override // com.google.android.gms.drive.events.CompletionListener
    public void onCompletion(CompletionEvent completionEvent) {
        String str = this.mName;
        String strValueOf = String.valueOf(completionEvent);
        zzz.zzaf(str, new StringBuilder(String.valueOf(strValueOf).length() + 28).append("Unhandled completion event: ").append(strValueOf).toString());
    }

    @Override // android.app.Service
    public synchronized void onDestroy() {
        zzz.zzae("DriveEventService", "onDestroy");
        if (this.Iv != null) {
            this.Iv.sendMessage(this.Iv.zzbbv());
            this.Iv = null;
            try {
                if (!this.Iu.await(5000L, TimeUnit.MILLISECONDS)) {
                    zzz.zzaf("DriveEventService", "Failed to synchronously quit event handler. Will quit itself");
                }
            } catch (InterruptedException e) {
            }
            this.Iu = null;
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        return true;
    }

    @Override // com.google.android.gms.drive.events.zzc
    public void zza(ChangesAvailableEvent changesAvailableEvent) {
        String str = this.mName;
        String strValueOf = String.valueOf(changesAvailableEvent);
        zzz.zzaf(str, new StringBuilder(String.valueOf(strValueOf).length() + 35).append("Unhandled changes available event: ").append(strValueOf).toString());
    }

    public void zza(TransferStateEvent transferStateEvent) {
        String str = this.mName;
        String strValueOf = String.valueOf(transferStateEvent);
        zzz.zzaf(str, new StringBuilder(String.valueOf(strValueOf).length() + 32).append("Unhandled transfer state event: ").append(strValueOf).toString());
    }
}
