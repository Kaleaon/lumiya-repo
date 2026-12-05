package com.lumiyaviewer.lumiya.slproto.textures;

import android.support.v4.internal.view.SupportMenu;
import com.google.common.base.Ascii;
import com.google.common.logging.nano.Vr;
import com.lumiyaviewer.lumiya.Debug;
import com.lumiyaviewer.lumiya.utils.InternPool;
import com.lumiyaviewer.lumiya.utils.UUIDPool;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class SLTextureEntry {
    public static final int MAX_FACES = 64;
    private static final SLTextureEntryFace[] emptyFaces = new SLTextureEntryFace[0];
    private static final InternPool<SLTextureEntry> pool = new InternPool<>();
    private final SLTextureEntryFace DefaultTexture;
    private final SLTextureEntryFace[] FaceTextures;
    private final long faceMask;
    private final int hashValue;

    private SLTextureEntry(SLTextureEntryFace sLTextureEntryFace, SLTextureEntryFace[] sLTextureEntryFaceArr) {
        this.DefaultTexture = sLTextureEntryFace;
        this.FaceTextures = sLTextureEntryFaceArr;
        long j = 0;
        for (int i = 0; i < sLTextureEntryFaceArr.length; i++) {
            if (sLTextureEntryFaceArr[i] != null) {
                j |= 1 << i;
            }
        }
        this.faceMask = j;
    }

    /* JADX WARN: Type inference failed for: r11v11, types: [long] */
    /* JADX WARN: Type inference failed for: r11v14, types: [long] */
    /* JADX WARN: Type inference failed for: r11v18, types: [long] */
    /* JADX WARN: Type inference failed for: r11v22, types: [long] */
    /* JADX WARN: Type inference failed for: r11v26, types: [long] */
    /* JADX WARN: Type inference failed for: r11v30, types: [long] */
    /* JADX WARN: Type inference failed for: r11v34, types: [long] */
    /* JADX WARN: Type inference failed for: r11v38, types: [long] */
    /* JADX WARN: Type inference failed for: r11v42, types: [long] */
    /* JADX WARN: Type inference failed for: r11v46, types: [long] */
    /* JADX WARN: Type inference failed for: r11v50, types: [long] */
    private SLTextureEntry(ByteBuffer byteBuffer, int i) {
        MutableSLTextureEntryFace mutableSLTextureEntryFace = new MutableSLTextureEntryFace(-1);
        if (byteBuffer.limit() - byteBuffer.position() < 16) {
            this.DefaultTexture = SLTextureEntryFace.create(mutableSLTextureEntryFace);
            this.FaceTextures = emptyFaces;
            this.faceMask = 0L;
            this.hashValue = getHashValue();
            return;
        }
        MutableSLTextureEntryFace[] mutableSLTextureEntryFaceArr = new MutableSLTextureEntryFace[64];
        long[] jArr = new long[1];
        int[] iArr = new int[1];
        mutableSLTextureEntryFace.setTextureID(UUIDPool.getUUID(getUUID(byteBuffer)));
        while (true) {
            long jReadFaceBitfield = ReadFaceBitfield(byteBuffer, iArr);
            if (jReadFaceBitfield == 0) {
                break;
            }
            UUID uuid = UUIDPool.getUUID(getUUID(byteBuffer));
            for (int i2 = 0; i2 < iArr[0]; i2++) {
                if (((jReadFaceBitfield >>> i2) & 1) != 0) {
                    CreateFace(mutableSLTextureEntryFaceArr, i2, jArr).setTextureID(uuid);
                }
            }
        }
        mutableSLTextureEntryFace.setRGBA(byteBuffer.getInt());
        while (true) {
            long jReadFaceBitfield2 = ReadFaceBitfield(byteBuffer, iArr);
            if (jReadFaceBitfield2 == 0) {
                break;
            }
            int i3 = byteBuffer.getInt();
            for (int i4 = 0; i4 < iArr[0]; i4++) {
                if (((jReadFaceBitfield2 >>> i4) & 1) != 0) {
                    CreateFace(mutableSLTextureEntryFaceArr, i4, jArr).setRGBA(i3);
                }
            }
        }
        mutableSLTextureEntryFace.setRepeatU(byteBuffer.getFloat());
        while (true) {
            long jReadFaceBitfield3 = ReadFaceBitfield(byteBuffer, iArr);
            if (jReadFaceBitfield3 == 0) {
                break;
            }
            float f = byteBuffer.getFloat();
            for (int i5 = 0; i5 < iArr[0]; i5++) {
                if (((jReadFaceBitfield3 >>> i5) & 1) != 0) {
                    CreateFace(mutableSLTextureEntryFaceArr, i5, jArr).setRepeatU(f);
                }
            }
        }
        mutableSLTextureEntryFace.setRepeatV(byteBuffer.getFloat());
        while (true) {
            long jReadFaceBitfield4 = ReadFaceBitfield(byteBuffer, iArr);
            if (jReadFaceBitfield4 == 0) {
                break;
            }
            float f2 = byteBuffer.getFloat();
            for (int i6 = 0; i6 < iArr[0]; i6++) {
                if (((jReadFaceBitfield4 >>> i6) & 1) != 0) {
                    CreateFace(mutableSLTextureEntryFaceArr, i6, jArr).setRepeatV(f2);
                }
            }
        }
        mutableSLTextureEntryFace.setOffsetU(getOffset(byteBuffer));
        while (true) {
            long jReadFaceBitfield5 = ReadFaceBitfield(byteBuffer, iArr);
            if (jReadFaceBitfield5 == 0) {
                break;
            }
            float offset = getOffset(byteBuffer);
            for (int i7 = 0; i7 < iArr[0]; i7++) {
                if (((jReadFaceBitfield5 >>> i7) & 1) != 0) {
                    CreateFace(mutableSLTextureEntryFaceArr, i7, jArr).setOffsetU(offset);
                }
            }
        }
        mutableSLTextureEntryFace.setOffsetV(getOffset(byteBuffer));
        while (true) {
            long jReadFaceBitfield6 = ReadFaceBitfield(byteBuffer, iArr);
            if (jReadFaceBitfield6 == 0) {
                break;
            }
            float offset2 = getOffset(byteBuffer);
            for (int i8 = 0; i8 < iArr[0]; i8++) {
                if (((jReadFaceBitfield6 >>> i8) & 1) != 0) {
                    CreateFace(mutableSLTextureEntryFaceArr, i8, jArr).setOffsetV(offset2);
                }
            }
        }
        mutableSLTextureEntryFace.setRotation(getRotation(byteBuffer));
        while (true) {
            long jReadFaceBitfield7 = ReadFaceBitfield(byteBuffer, iArr);
            if (jReadFaceBitfield7 == 0) {
                break;
            }
            float rotation = getRotation(byteBuffer);
            for (int i9 = 0; i9 < iArr[0]; i9++) {
                if (((jReadFaceBitfield7 >>> i9) & 1) != 0) {
                    CreateFace(mutableSLTextureEntryFaceArr, i9, jArr).setRotation(rotation);
                }
            }
        }
        mutableSLTextureEntryFace.setMaterial(byteBuffer.get());
        while (true) {
            long jReadFaceBitfield8 = ReadFaceBitfield(byteBuffer, iArr);
            if (jReadFaceBitfield8 == 0) {
                break;
            }
            byte b = byteBuffer.get();
            for (int i10 = 0; i10 < iArr[0]; i10++) {
                if (((jReadFaceBitfield8 >>> i10) & 1) != 0) {
                    CreateFace(mutableSLTextureEntryFaceArr, i10, jArr).setMaterial(b);
                }
            }
        }
        mutableSLTextureEntryFace.setMedia(byteBuffer.get());
        while (true) {
            long jReadFaceBitfield9 = ReadFaceBitfield(byteBuffer, iArr);
            if (jReadFaceBitfield9 == 0) {
                break;
            }
            byte b2 = byteBuffer.get();
            for (int i11 = 0; i11 < iArr[0]; i11++) {
                if (((jReadFaceBitfield9 >>> i11) & 1) != 0) {
                    CreateFace(mutableSLTextureEntryFaceArr, i11, jArr).setMedia(b2);
                }
            }
        }
        mutableSLTextureEntryFace.setGlow(getGlow(byteBuffer));
        while (true) {
            long jReadFaceBitfield10 = ReadFaceBitfield(byteBuffer, iArr);
            if (jReadFaceBitfield10 == 0) {
                break;
            }
            float glow = getGlow(byteBuffer);
            for (int i12 = 0; i12 < iArr[0]; i12++) {
                if (((jReadFaceBitfield10 >>> i12) & 1) != 0) {
                    CreateFace(mutableSLTextureEntryFaceArr, i12, jArr).setGlow(glow);
                }
            }
        }
        this.faceMask = jArr[0];
        int i13 = 0;
        while (true) {
            if (i13 >= 65) {
                i13 = 0;
                break;
            } else if (((this.faceMask >>> i13) & 1) == 0) {
                break;
            } else {
                i13++;
            }
        }
        this.DefaultTexture = SLTextureEntryFace.create(mutableSLTextureEntryFace);
        if (i13 == 0) {
            this.FaceTextures = emptyFaces;
        } else {
            this.FaceTextures = new SLTextureEntryFace[i13];
            for (int i14 = 0; i14 < i13; i14++) {
                this.FaceTextures[i14] = SLTextureEntryFace.create(mutableSLTextureEntryFaceArr[i14]);
            }
        }
        this.hashValue = getHashValue();
    }

    private static MutableSLTextureEntryFace CreateFace(MutableSLTextureEntryFace[] mutableSLTextureEntryFaceArr, int i, long[] jArr) {
        if (i >= 64) {
            return null;
        }
        if (mutableSLTextureEntryFaceArr[i] != null) {
            return mutableSLTextureEntryFaceArr[i];
        }
        jArr[0] = jArr[0] | (1 << i);
        mutableSLTextureEntryFaceArr[i] = new MutableSLTextureEntryFace(0);
        return mutableSLTextureEntryFaceArr[i];
    }

    private long ReadFaceBitfield(ByteBuffer byteBuffer, int[] iArr) {
        byte b;
        iArr[0] = 0;
        if (byteBuffer.position() >= byteBuffer.limit()) {
            return 0L;
        }
        long j = 0;
        do {
            b = byteBuffer.get();
            j = (j << 7) | ((long) (b & Ascii.DEL));
            iArr[0] = iArr[0] + 7;
        } while ((b & 128) != 0);
        return j;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [long] */
    private void WriteFaceBitfield(ByteBuffer byteBuffer, long j) {
        int i;
        int i2 = 0;
        long j2 = j;
        while (true) {
            if (i2 >= 10) {
                i = 0;
                break;
            } else if (j2 < 128) {
                i = i2 + 1;
                break;
            } else {
                j2 >>>= 7;
                i2++;
            }
        }
        Debug.Log(String.format("WriteFaceBitfield: faceBits = 0x%016x, count %d", Long.valueOf(j), Integer.valueOf(i)));
        int i3 = (i - 1) * 7;
        for (int i4 = 0; i4 < i; i4++) {
            byte b = (byte) ((j >> i3) & Vr.VREvent.VrCore.ErrorCode.CONTROLLER_UNSTUCK);
            if (i4 != i - 1) {
                b = (byte) (b | 128);
            }
            Debug.Log(String.format("WriteFaceBitfield: i = %d, shift = %d, byte 0x%02x", Integer.valueOf(i4), Integer.valueOf(i3), Byte.valueOf(b)));
            byteBuffer.put(b);
            i3 -= 7;
        }
    }

    public static SLTextureEntry create(SLTextureEntryFace sLTextureEntryFace, SLTextureEntryFace[] sLTextureEntryFaceArr) {
        return pool.intern(new SLTextureEntry(sLTextureEntryFace, sLTextureEntryFaceArr));
    }

    public static SLTextureEntry create(ByteBuffer byteBuffer, int i) {
        return pool.intern(new SLTextureEntry(byteBuffer, i));
    }

    private static float getGlow(ByteBuffer byteBuffer) {
        return byteBuffer.get() / 255.0f;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int, long] */
    /* JADX WARN: Type inference failed for: r4v3, types: [long] */
    private int getHashValue() {
        int length = this.FaceTextures.length + this.faceMask + this.DefaultTexture.hashCode();
        long j = 1;
        for (int i = 0; i < this.FaceTextures.length; i++) {
            if (((this.faceMask >>> i) & 1) != 0) {
                length += this.FaceTextures[i].hashCode();
            }
            j <<= 1;
        }
        return length;
    }

    private static float getOffset(ByteBuffer byteBuffer) {
        return byteBuffer.getShort() / 32767.0f;
    }

    private static float getRotation(ByteBuffer byteBuffer) {
        return (byteBuffer.getShort() / 32767.0f) * 3.1415927f * 2.0f;
    }

    private static UUID getUUID(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
        UUID uuid = new UUID(byteBuffer.getLong(), byteBuffer.getLong());
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return uuid;
    }

    private static void putGlow(ByteBuffer byteBuffer, float f) {
        byteBuffer.put((byte) (255.0f * f));
    }

    private static void putOffset(ByteBuffer byteBuffer, float f) {
        byteBuffer.putShort((short) (32767.0f * f));
    }

    private static void putRotation(ByteBuffer byteBuffer, float f) {
        byteBuffer.putShort((short) ((f / 6.2831855f) * 32767.0f));
    }

    private static void putUUID(ByteBuffer byteBuffer, UUID uuid) {
        long mostSignificantBits;
        long leastSignificantBits = 0;
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
        if (uuid != null) {
            mostSignificantBits = uuid.getMostSignificantBits();
            leastSignificantBits = uuid.getLeastSignificantBits();
        } else {
            mostSignificantBits = 0;
        }
        byteBuffer.putLong(mostSignificantBits);
        byteBuffer.putLong(leastSignificantBits);
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final SLTextureEntryFace GetDefaultTexture() {
        return this.DefaultTexture;
    }

    public final SLTextureEntryFace GetFace(int i) {
        if (i >= 64) {
            return null;
        }
        if (i < this.FaceTextures.length && this.FaceTextures[i] != null) {
            return this.FaceTextures[i];
        }
        return this.DefaultTexture;
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [long] */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof SLTextureEntry)) {
            return false;
        }
        SLTextureEntry sLTextureEntry = (SLTextureEntry) obj;
        if (this.faceMask != sLTextureEntry.faceMask || this.FaceTextures.length != sLTextureEntry.FaceTextures.length || !this.DefaultTexture.equals(sLTextureEntry.DefaultTexture)) {
            return false;
        }
        for (int i = 0; i < this.FaceTextures.length; i++) {
            if (((this.faceMask >>> i) & 1) != 0 && !this.FaceTextures[i].equals(sLTextureEntry.FaceTextures[i])) {
                return false;
            }
        }
        return true;
    }

    public long getFaceMask() {
        return this.faceMask;
    }

    public final int hashCode() {
        return this.hashValue;
    }

    public boolean isSingleFace() {
        return this.faceMask == 0;
    }

    public byte[] packByteArray() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(SupportMenu.USER_MASK);
        putUUID(byteBufferAllocate, this.DefaultTexture.textureID());
        for (int i = 0; i < this.FaceTextures.length; i++) {
            if (this.FaceTextures[i] != null) {
                boolean z = this.DefaultTexture.textureID() == null || !this.FaceTextures[i].getTextureID(this.DefaultTexture).equals(this.DefaultTexture.textureID());
                if (z) {
                    WriteFaceBitfield(byteBufferAllocate, 1 << i);
                    putUUID(byteBufferAllocate, this.FaceTextures[i].getTextureID(this.DefaultTexture));
                }
            }
        }
        WriteFaceBitfield(byteBufferAllocate, 0L);
        byteBufferAllocate.putInt(this.DefaultTexture.rgba());
        for (int i2 = 0; i2 < this.FaceTextures.length; i2++) {
            if (this.FaceTextures[i2] != null && this.FaceTextures[i2].getRGBA(this.DefaultTexture) != this.DefaultTexture.rgba()) {
                WriteFaceBitfield(byteBufferAllocate, 1 << i2);
                byteBufferAllocate.putInt(this.FaceTextures[i2].getRGBA(this.DefaultTexture));
            }
        }
        WriteFaceBitfield(byteBufferAllocate, 0L);
        byteBufferAllocate.putFloat(this.DefaultTexture.repeatU());
        for (int i3 = 0; i3 < this.FaceTextures.length; i3++) {
            if (this.FaceTextures[i3] != null && this.FaceTextures[i3].getRepeatU(this.DefaultTexture) != this.DefaultTexture.repeatU()) {
                WriteFaceBitfield(byteBufferAllocate, 1 << i3);
                byteBufferAllocate.putFloat(this.FaceTextures[i3].getRepeatU(this.DefaultTexture));
            }
        }
        WriteFaceBitfield(byteBufferAllocate, 0L);
        byteBufferAllocate.putFloat(this.DefaultTexture.repeatV());
        for (int i4 = 0; i4 < this.FaceTextures.length; i4++) {
            if (this.FaceTextures[i4] != null && this.FaceTextures[i4].getRepeatV(this.DefaultTexture) != this.DefaultTexture.repeatV()) {
                WriteFaceBitfield(byteBufferAllocate, 1 << i4);
                byteBufferAllocate.putFloat(this.FaceTextures[i4].getRepeatV(this.DefaultTexture));
            }
        }
        WriteFaceBitfield(byteBufferAllocate, 0L);
        putOffset(byteBufferAllocate, this.DefaultTexture.offsetU());
        for (int i5 = 0; i5 < this.FaceTextures.length; i5++) {
            if (this.FaceTextures[i5] != null && this.FaceTextures[i5].getOffsetU(this.DefaultTexture) != this.DefaultTexture.offsetU()) {
                WriteFaceBitfield(byteBufferAllocate, 1 << i5);
                putOffset(byteBufferAllocate, this.FaceTextures[i5].getOffsetU(this.DefaultTexture));
            }
        }
        WriteFaceBitfield(byteBufferAllocate, 0L);
        putOffset(byteBufferAllocate, this.DefaultTexture.offsetV());
        for (int i6 = 0; i6 < this.FaceTextures.length; i6++) {
            if (this.FaceTextures[i6] != null && this.FaceTextures[i6].getOffsetV(this.DefaultTexture) != this.DefaultTexture.offsetV()) {
                WriteFaceBitfield(byteBufferAllocate, 1 << i6);
                putOffset(byteBufferAllocate, this.FaceTextures[i6].getOffsetV(this.DefaultTexture));
            }
        }
        WriteFaceBitfield(byteBufferAllocate, 0L);
        putRotation(byteBufferAllocate, this.DefaultTexture.rotation());
        for (int i7 = 0; i7 < this.FaceTextures.length; i7++) {
            if (this.FaceTextures[i7] != null && this.FaceTextures[i7].getRotation(this.DefaultTexture) != this.DefaultTexture.rotation()) {
                WriteFaceBitfield(byteBufferAllocate, 1 << i7);
                putRotation(byteBufferAllocate, this.FaceTextures[i7].getRotation(this.DefaultTexture));
            }
        }
        WriteFaceBitfield(byteBufferAllocate, 0L);
        byteBufferAllocate.put(this.DefaultTexture.materialb());
        for (int i8 = 0; i8 < this.FaceTextures.length; i8++) {
            if (this.FaceTextures[i8] != null && this.FaceTextures[i8].getMaterial(this.DefaultTexture) != this.DefaultTexture.materialb()) {
                WriteFaceBitfield(byteBufferAllocate, 1 << i8);
                byteBufferAllocate.put(this.FaceTextures[i8].getMaterial(this.DefaultTexture));
            }
        }
        WriteFaceBitfield(byteBufferAllocate, 0L);
        byteBufferAllocate.put(this.DefaultTexture.mediab());
        for (int i9 = 0; i9 < this.FaceTextures.length; i9++) {
            if (this.FaceTextures[i9] != null && this.FaceTextures[i9].getMedia(this.DefaultTexture) != this.DefaultTexture.mediab()) {
                WriteFaceBitfield(byteBufferAllocate, 1 << i9);
                byteBufferAllocate.put(this.FaceTextures[i9].getMedia(this.DefaultTexture));
            }
        }
        WriteFaceBitfield(byteBufferAllocate, 0L);
        putGlow(byteBufferAllocate, this.DefaultTexture.glow());
        for (int i10 = 0; i10 < this.FaceTextures.length; i10++) {
            if (this.FaceTextures[i10] != null && this.FaceTextures[i10].getGlow(this.DefaultTexture) != this.DefaultTexture.glow()) {
                WriteFaceBitfield(byteBufferAllocate, 1 << i10);
                putGlow(byteBufferAllocate, this.FaceTextures[i10].getGlow(this.DefaultTexture));
            }
        }
        WriteFaceBitfield(byteBufferAllocate, 0L);
        byte[] bArr = new byte[byteBufferAllocate.position()];
        byteBufferAllocate.position(0);
        byteBufferAllocate.get(bArr);
        Debug.DumpBuffer("Baking: TEpacked: ", bArr);
        return bArr;
    }
}
