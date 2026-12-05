package com.lumiyaviewer.lumiya.slproto.messages;

import com.google.common.primitives.UnsignedBytes;
import com.lumiyaviewer.lumiya.slproto.SLMessage;
import com.lumiyaviewer.lumiya.slproto.types.LLVector3;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class AvatarAppearance extends SLMessage {
    public boolean HasAppearanceHover;
    public ObjectData ObjectData_Field;
    public Sender Sender_Field;
    public ArrayList<VisualParam> VisualParam_Fields = new ArrayList<>();
    public ArrayList<AppearanceData> AppearanceData_Fields = new ArrayList<>();
    public ArrayList<AppearanceHover> AppearanceHover_Fields = new ArrayList<>();
    public ArrayList<AttachmentBlock> AttachmentBlock_Fields = new ArrayList<>();

    public static class AppearanceData {
        public int AppearanceVersion;
        public int CofVersion;
        public int Flags;
    }

    public static class AppearanceHover {
        public LLVector3 HoverHeight;
    }

    public static class AttachmentBlock {
        public int AttachmentPoint;
        public UUID ID;
    }

    public static class ObjectData {
        public byte[] TextureEntry;
    }

    public static class Sender {
        public UUID ID;
        public boolean IsTrial;
    }

    public static class VisualParam {
        public int ParamValue;
    }

    public AvatarAppearance() {
        this.zeroCoded = true;
        this.Sender_Field = new Sender();
        this.ObjectData_Field = new ObjectData();
    }

    @Override // com.lumiyaviewer.lumiya.slproto.SLMessage
    public int CalcPayloadSize() {
        return this.ObjectData_Field.TextureEntry.length + 2 + 21 + 1 + (this.VisualParam_Fields.size() * 1) + 1 + (this.AppearanceData_Fields.size() * 9) + 1 + (this.AppearanceHover_Fields.size() * 12) + 1 + (this.AttachmentBlock_Fields.size() * 17);
    }

    @Override // com.lumiyaviewer.lumiya.slproto.SLMessage
    public void Handle(SLMessageHandler sLMessageHandler) {
        sLMessageHandler.HandleAvatarAppearance(this);
    }

    @Override // com.lumiyaviewer.lumiya.slproto.SLMessage
    public void PackPayload(ByteBuffer byteBuffer) {
        byteBuffer.putShort((short) -1);
        byteBuffer.put((byte) 0);
        byteBuffer.put((byte) -98);
        packUUID(byteBuffer, this.Sender_Field.ID);
        packBoolean(byteBuffer, this.Sender_Field.IsTrial);
        packVariable(byteBuffer, this.ObjectData_Field.TextureEntry, 2);
        byteBuffer.put((byte) this.VisualParam_Fields.size());
        Iterator<T> it = this.VisualParam_Fields.iterator();
        while (it.hasNext()) {
            packByte(byteBuffer, (byte) ((VisualParam) it.next()).ParamValue);
        }
        byteBuffer.put((byte) this.AppearanceData_Fields.size());
        for (AppearanceData appearanceData : this.AppearanceData_Fields) {
            packByte(byteBuffer, (byte) appearanceData.AppearanceVersion);
            packInt(byteBuffer, appearanceData.CofVersion);
            packInt(byteBuffer, appearanceData.Flags);
        }
        byteBuffer.put((byte) this.AppearanceHover_Fields.size());
        Iterator<T> it2 = this.AppearanceHover_Fields.iterator();
        while (it2.hasNext()) {
            packLLVector3(byteBuffer, ((AppearanceHover) it2.next()).HoverHeight);
        }
        byteBuffer.put((byte) this.AttachmentBlock_Fields.size());
        for (AttachmentBlock attachmentBlock : this.AttachmentBlock_Fields) {
            packUUID(byteBuffer, attachmentBlock.ID);
            packByte(byteBuffer, (byte) attachmentBlock.AttachmentPoint);
        }
    }

    @Override // com.lumiyaviewer.lumiya.slproto.SLMessage
    public void UnpackPayload(ByteBuffer byteBuffer) {
        this.Sender_Field.ID = unpackUUID(byteBuffer);
        this.Sender_Field.IsTrial = unpackBoolean(byteBuffer);
        this.ObjectData_Field.TextureEntry = unpackVariable(byteBuffer, 2);
        int i = byteBuffer.get() & UnsignedBytes.MAX_VALUE;
        for (int i2 = 0; i2 < i; i2++) {
            VisualParam visualParam = new VisualParam();
            visualParam.ParamValue = unpackByte(byteBuffer) & UnsignedBytes.MAX_VALUE;
            this.VisualParam_Fields.add(visualParam);
        }
        int i3 = byteBuffer.get() & UnsignedBytes.MAX_VALUE;
        for (int i4 = 0; i4 < i3; i4++) {
            AppearanceData appearanceData = new AppearanceData();
            appearanceData.AppearanceVersion = unpackByte(byteBuffer) & UnsignedBytes.MAX_VALUE;
            appearanceData.CofVersion = unpackInt(byteBuffer);
            appearanceData.Flags = unpackInt(byteBuffer);
            this.AppearanceData_Fields.add(appearanceData);
        }
        if (byteBuffer.remaining() > 0) {
            this.HasAppearanceHover = true;
            int i5 = byteBuffer.get() & UnsignedBytes.MAX_VALUE;
            for (int i6 = 0; i6 < i5; i6++) {
                AppearanceHover appearanceHover = new AppearanceHover();
                appearanceHover.HoverHeight = unpackLLVector3(byteBuffer);
                this.AppearanceHover_Fields.add(appearanceHover);
            }
        }
        if (byteBuffer.remaining() > 0) {
            int i7 = byteBuffer.get() & UnsignedBytes.MAX_VALUE;
            for (int i8 = 0; i8 < i7; i8++) {
                AttachmentBlock attachmentBlock = new AttachmentBlock();
                attachmentBlock.ID = unpackUUID(byteBuffer);
                attachmentBlock.AttachmentPoint = unpackByte(byteBuffer) & UnsignedBytes.MAX_VALUE;
                this.AttachmentBlock_Fields.add(attachmentBlock);
            }
        }
    }
}
