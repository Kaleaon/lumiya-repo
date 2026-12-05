package com.lumiyaviewer.lumiya.voice;

import android.os.Handler;
import android.os.Message;
import com.vivox.service.VxClientProxy;
import com.vivox.service.vx_evt_base_t;
import com.vivox.service.vx_message_base_t;
import com.vivox.service.vx_message_type;
import com.vivox.service.vx_req_base_t;
import com.vivox.service.vx_resp_base_t;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class VivoxMessageController {
    private final OnVivoxMessageListener listener;
    private final AtomicInteger requestId = new AtomicInteger(1);
    private final AtomicBoolean listenForMessages = new AtomicBoolean(true);
    private final Map<String, PendingRequest> pendingRequests = Collections.synchronizedMap(new HashMap());
    private final Handler handler = new Handler() { // from class: com.lumiyaviewer.lumiya.voice.VivoxMessageController.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.obj instanceof vx_message_base_t) {
                vx_message_base_t vxMessage = (vx_message_base_t) msg.obj;
                vx_message_type vxMessageType = vxMessage.getType();
                if (vxMessageType != vx_message_type.msg_event) {
                    VivoxMessageController.this.listener.onVivoxMessage(vxMessage);
                } else {
                    vx_evt_base_t vxEvent = new vx_evt_base_t(vx_message_base_t.getCPtr(vxMessage), false);
                    VivoxMessageController.this.listener.onVivoxEvent(vxEvent);
                }
            }
        }
    };
    private final Runnable receiveMessages = new Runnable() { // from class: com.lumiyaviewer.lumiya.voice.VivoxMessageController.2
        @Override // java.lang.Runnable
        public void run() {
            vx_resp_base_t response;
            vx_req_base_t request;
            VivoxMessageQueue messageQueue = VivoxMessageQueue.getInstance();
            while (VivoxMessageController.this.listenForMessages.get()) {
                vx_message_base_t vxMessage = messageQueue.getMessage();
                if (vxMessage != null) {
                    vx_message_type vxMessageType = vxMessage.getType();
                    Debug.Printf("Voice: got vxMessage (%s)", vxMessageType);
                    boolean handled = false;
                    if (vxMessageType == vx_message_type.msg_response && (request = (response = new vx_resp_base_t(vx_message_base_t.getCPtr(vxMessage), false)).getRequest()) != null) {
                        String requestCookie = request.getCookie();
                        Debug.Printf("Voice: response, requestCookie '%s'", requestCookie);
                        PendingRequest pendingRequest = (PendingRequest) VivoxMessageController.this.pendingRequests.remove(requestCookie);
                        if (pendingRequest != null) {
                            pendingRequest.signalRequestCompleted(response);
                            handled = true;
                        }
                    }
                    if (!handled) {
                        VivoxMessageController.this.handler.sendMessage(VivoxMessageController.this.handler.obtainMessage(1, vxMessage));
                    }
                }
            }
        }
    };
    private final Thread receiverThread = new Thread(this.receiveMessages, "VivoxReceiveThread");

    public interface OnVivoxMessageListener {
        void onVivoxEvent(vx_evt_base_t vx_evt_base_tVar);

        void onVivoxMessage(vx_message_base_t vx_message_base_tVar);
    }

    private static class PendingRequest {
        private final Object monitor;
        private vx_resp_base_t result;

        private PendingRequest() {
            this.monitor = new Object();
            this.result = null;
        }

        public void signalRequestCompleted(vx_resp_base_t response) {
            synchronized (this.monitor) {
                this.result = response;
                this.monitor.notifyAll();
            }
        }

        public vx_resp_base_t waitResult() throws InterruptedException {
            vx_resp_base_t rc;
            synchronized (this.monitor) {
                while (this.result == null) {
                    this.monitor.wait();
                }
                rc = this.result;
            }
            return rc;
        }
    }

    public VivoxMessageController(OnVivoxMessageListener listener) {
        this.listener = listener;
        this.receiverThread.start();
    }

    private String getRequestID() {
        return Integer.toString(this.requestId.getAndIncrement());
    }

    public void stop() {
        this.listenForMessages.set(false);
        this.receiverThread.interrupt();
    }

    @Nullable
    public vx_resp_base_t sendRequestAndWait(vx_req_base_t vxRequest) {
        String requestID = getRequestID();
        Debug.Printf("Voice: sending request with cookie '%s'", requestID);
        VxClientProxy.set_request_cookie(vxRequest, requestID);
        PendingRequest pendingRequest = new PendingRequest();
        this.pendingRequests.put(requestID, pendingRequest);
        int ret = VxClientProxy.vx_issue_request(vxRequest);
        if (ret != 0) {
            Debug.Printf("Voice: vx_issue_request returned %d", Integer.valueOf(ret));
            return null;
        }
        try {
            return pendingRequest.waitResult();
        } catch (InterruptedException e) {
            return null;
        }
    }

    public void sendRequest(vx_req_base_t vxRequest) {
        String requestID = getRequestID();
        Debug.Printf("Voice: sending request with cookie '%s'", requestID);
        VxClientProxy.set_request_cookie(vxRequest, requestID);
        VxClientProxy.vx_issue_request(vxRequest);
    }
}
