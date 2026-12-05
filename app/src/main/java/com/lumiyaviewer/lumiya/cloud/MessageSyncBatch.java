package com.lumiyaviewer.lumiya.cloud;

import com.google.common.collect.UnmodifiableIterator;
import com.lumiyaviewer.lumiya.cloud.common.LogChatMessage;
import com.lumiyaviewer.lumiya.cloud.common.LogMessageBatch;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class MessageSyncBatch {
    private final OnMessageBatchSyncedListener listener;
    private final Set<Long> messageIDs = new HashSet();

    public interface OnMessageBatchSyncedListener {
        void onMessageBatchSynced(MessageSyncBatch messageSyncBatch);
    }

    public MessageSyncBatch(LogMessageBatch messageBatch, OnMessageBatchSyncedListener listener) {
        this.listener = listener;
        UnmodifiableIterator<LogChatMessage> it = messageBatch.messages.iterator();
        while (it.hasNext()) {
            LogChatMessage message = it.next();
            this.messageIDs.add(Long.valueOf(message.messageID));
        }
    }

    public void onMessageSynced(long messageID) {
        if (this.messageIDs.remove(Long.valueOf(messageID)) && this.messageIDs.isEmpty()) {
            this.listener.onMessageBatchSynced(this);
        }
    }
}
