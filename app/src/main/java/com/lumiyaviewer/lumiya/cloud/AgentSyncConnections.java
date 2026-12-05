package com.lumiyaviewer.lumiya.cloud;

import android.os.Messenger;
import com.lumiyaviewer.lumiya.cloud.common.Bundleable;
import com.lumiyaviewer.lumiya.cloud.common.CloudSyncMessenger;
import com.lumiyaviewer.lumiya.cloud.common.MessageType;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public class AgentSyncConnections {
    private final Map<UUID, Messenger> messengers = new HashMap();

    public void addSyncConnection(UUID agentUUID, Messenger messenger) {
        this.messengers.put(agentUUID, messenger);
    }

    public boolean sendMessage(UUID agentUUID, MessageType type, Bundleable message, Messenger replyTo) {
        Messenger messenger = this.messengers.get(agentUUID);
        if (messenger == null) {
            return false;
        }
        if (!CloudSyncMessenger.sendMessage(messenger, type, message, replyTo)) {
            this.messengers.remove(agentUUID);
            return false;
        }
        return true;
    }
}
