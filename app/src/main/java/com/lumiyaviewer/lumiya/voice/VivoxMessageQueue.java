package com.lumiyaviewer.lumiya.voice;

import com.vivox.service.VxClientProxy;
import com.vivox.service.vx_message_base_t;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class VivoxMessageQueue {
    private final Object messageLock;

    private static class InstanceHolder {
        private static final VivoxMessageQueue instance = new VivoxMessageQueue();

        private InstanceHolder() {
        }
    }

    private VivoxMessageQueue() {
        this.messageLock = new Object();
        VxClientProxy.register_message_notification_handler("com/lumiyaviewer/lumiya/voice/VivoxMessageQueue", "handle_notification");
    }

    public static VivoxMessageQueue getInstance() {
        return InstanceHolder.instance;
    }

    private void handleNotification() {
        synchronized (this.messageLock) {
            this.messageLock.notifyAll();
        }
    }

    public static void handle_notification() {
        getInstance().handleNotification();
    }

    @Nullable
    public vx_message_base_t getMessage() {
        vx_message_base_t result;
        synchronized (this.messageLock) {
            while (true) {
                result = VxClientProxy.get_next_message_no_wait();
                if (result != null) {
                    Debug.Printf("Voice: got message from Vivox", new Object[0]);
                } else {
                    Debug.Printf("Voice: waiting for Vivox event", new Object[0]);
                    try {
                        this.messageLock.wait();
                    } catch (InterruptedException e) {
                    }
                    Debug.Printf("Voice: got Vivox event", new Object[0]);
                }
            }
        }
        return result;
    }
}
