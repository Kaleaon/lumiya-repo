package com.lumiyaviewer.lumiya.slproto.messages;

import com.lumiyaviewer.lumiya.slproto.SLMessage;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class GenericStreamingMessage extends SLMessage {
    public DataBlock DataBlock_Field;
    public MethodData MethodData_Field;

    public static class DataBlock {
        public byte[] Data;
    }

    public static class MethodData {
        public short Method;
    }

    public GenericStreamingMessage() {
        this.zeroCoded = false;
        this.MethodData_Field = new MethodData();
        this.DataBlock_Field = new DataBlock();
    }

    @Override // com.lumiyaviewer.lumiya.slproto.SLMessage
    public int CalcPayloadSize() {
        return this.DataBlock_Field.Data.length + 5;
    }

    @Override // com.lumiyaviewer.lumiya.slproto.SLMessage
    public void Handle(SLMessageHandler sLMessageHandler) {
        sLMessageHandler.HandleGenericStreamingMessage(this);
    }

    @Override // com.lumiyaviewer.lumiya.slproto.SLMessage
    public void PackPayload(ByteBuffer byteBuffer) {
        byteBuffer.put((byte) 31);
        packShort(byteBuffer, this.MethodData_Field.Method);
        packVariable(byteBuffer, this.DataBlock_Field.Data, 2);
    }

    @Override // com.lumiyaviewer.lumiya.slproto.SLMessage
    public void UnpackPayload(ByteBuffer byteBuffer) {
        this.MethodData_Field.Method = unpackShort(byteBuffer);
        this.DataBlock_Field.Data = unpackVariable(byteBuffer, 2);
    }
}
