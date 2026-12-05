package com.lumiyaviewer.lumiya.render.avatar;

import com.lumiyaviewer.lumiya.slproto.avatar.AvatarTextureFaceIndex;
import com.lumiyaviewer.lumiya.slproto.avatar.BakedTextureIndex;
import com.lumiyaviewer.lumiya.slproto.messages.AvatarAppearance;
import com.lumiyaviewer.lumiya.slproto.textures.MutableSLTextureEntryFace;
import com.lumiyaviewer.lumiya.slproto.textures.SLTextureEntry;
import com.lumiyaviewer.lumiya.slproto.textures.SLTextureEntryFace;
import java.nio.ByteBuffer;
import java.util.EnumMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class AvatarTextures {
    public static final UUID DEFAULT_AVATAR_TEXTURE = UUID.fromString("c228d1cf-4b5d-4ba8-84f4-899a0796aa97");
    public static final UUID IMG_DEFAULT_TEXTURE = UUID.fromString("d2114404-dd59-4a4d-8e6c-49359e91bbf0");
    private final Map<AvatarTextureFaceIndex, UUID> avatarTextures = new EnumMap(AvatarTextureFaceIndex.class);

    private static boolean uuidEquals(UUID uuid, UUID uuid2) {
        return uuid == uuid2 || (uuid != null && uuid.equals(uuid2));
    }

    private static SLTextureEntryFace withTextureId(SLTextureEntryFace sLTextureEntryFace, UUID uuid) {
        int iHasAttribute = sLTextureEntryFace.hasAttribute();
        MutableSLTextureEntryFace mutableSLTextureEntryFace = new MutableSLTextureEntryFace(iHasAttribute);
        mutableSLTextureEntryFace.setTextureID(uuid);
        if ((iHasAttribute & 2) != 0) {
            mutableSLTextureEntryFace.setRGBA(sLTextureEntryFace.rgba());
        }
        if ((iHasAttribute & 4) != 0) {
            mutableSLTextureEntryFace.setRepeatU(sLTextureEntryFace.repeatU());
        }
        if ((iHasAttribute & 8) != 0) {
            mutableSLTextureEntryFace.setRepeatV(sLTextureEntryFace.repeatV());
        }
        if ((iHasAttribute & 16) != 0) {
            mutableSLTextureEntryFace.setOffsetU(sLTextureEntryFace.offsetU());
        }
        if ((iHasAttribute & 32) != 0) {
            mutableSLTextureEntryFace.setOffsetV(sLTextureEntryFace.offsetV());
        }
        if ((iHasAttribute & 64) != 0) {
            mutableSLTextureEntryFace.setRotation(sLTextureEntryFace.rotation());
        }
        if ((iHasAttribute & 128) != 0) {
            mutableSLTextureEntryFace.setMaterial(sLTextureEntryFace.materialb());
        }
        if ((iHasAttribute & 256) != 0) {
            mutableSLTextureEntryFace.setMedia(sLTextureEntryFace.mediab());
        }
        if ((iHasAttribute & 512) != 0) {
            mutableSLTextureEntryFace.setGlow(sLTextureEntryFace.glow());
        }
        return SLTextureEntryFace.create(mutableSLTextureEntryFace);
    }

    public synchronized boolean ApplyAvatarAppearance(AvatarAppearance avatarAppearance) {
        return ApplyTextures(SLTextureEntry.create(ByteBuffer.wrap(avatarAppearance.ObjectData_Field.TextureEntry), avatarAppearance.ObjectData_Field.TextureEntry.length), false);
    }

    public synchronized boolean ApplyTextures(SLTextureEntry sLTextureEntry, boolean z) {
        boolean z2;
        UUID textureID;
        if (sLTextureEntry.getFaceMask() == 0) {
            return false;
        }
        SLTextureEntryFace sLTextureEntryFaceGetDefaultTexture = sLTextureEntry.GetDefaultTexture();
        AvatarTextureFaceIndex[] avatarTextureFaceIndexArrValuesCustom = AvatarTextureFaceIndex.valuesCustom();
        int length = avatarTextureFaceIndexArrValuesCustom.length;
        int i = 0;
        boolean z3 = false;
        while (i < length) {
            AvatarTextureFaceIndex avatarTextureFaceIndex = avatarTextureFaceIndexArrValuesCustom[i];
            SLTextureEntryFace sLTextureEntryFaceGetFace = sLTextureEntry.GetFace(avatarTextureFaceIndex.ordinal());
            if (sLTextureEntryFaceGetFace == null || (textureID = sLTextureEntryFaceGetFace.getTextureID(sLTextureEntryFaceGetDefaultTexture)) == null) {
                z2 = z3;
            } else {
                UUID uuid = this.avatarTextures.get(avatarTextureFaceIndex);
                if (z && uuid != null) {
                    z2 = z3;
                } else if (uuid == null || !textureID.equals(uuid)) {
                    this.avatarTextures.put(avatarTextureFaceIndex, textureID);
                    z2 = true;
                } else {
                    z2 = z3;
                }
            }
            i++;
            z3 = z2;
        }
        return z3;
    }

    public synchronized UUID getTexture(AvatarTextureFaceIndex avatarTextureFaceIndex) {
        return this.avatarTextures.get(avatarTextureFaceIndex);
    }

    public synchronized UUID resolveBakedTextureId(UUID uuid) {
        BakedTextureIndex byUseBakedTextureId = BakedTextureIndex.getByUseBakedTextureId(uuid);
        if (byUseBakedTextureId == null) {
            return uuid;
        }
        UUID texture = getTexture(byUseBakedTextureId.getFaceIndex());
        if (texture == null) {
            texture = IMG_DEFAULT_TEXTURE;
        }
        return texture;
    }

    public synchronized SLTextureEntry substituteBakedTextures(SLTextureEntry sLTextureEntry) {
        long j;
        long j2;
        if (sLTextureEntry == null) {
            return null;
        }
        SLTextureEntryFace sLTextureEntryFaceGetDefaultTexture = sLTextureEntry.GetDefaultTexture();
        UUID uuidTextureID = sLTextureEntryFaceGetDefaultTexture.textureID();
        UUID uuidResolveBakedTextureId = resolveBakedTextureId(uuidTextureID);
        int i = 0;
        boolean z = !uuidEquals(uuidResolveBakedTextureId, uuidTextureID);
        long faceMask = sLTextureEntry.getFaceMask();
        int i2 = 63;
        while (true) {
            j = 0;
            j2 = 1;
            if (i2 < 0) {
                i2 = -1;
                break;
            }
            if (((1 << i2) & faceMask) != 0) {
                break;
            }
            i2--;
        }
        SLTextureEntryFace[] sLTextureEntryFaceArr = new SLTextureEntryFace[i2 + 1];
        boolean z2 = z;
        while (i <= i2) {
            if ((faceMask & (j2 << i)) != j) {
                SLTextureEntryFace sLTextureEntryFaceGetFace = sLTextureEntry.GetFace(i);
                UUID textureID = sLTextureEntryFaceGetFace.getTextureID(sLTextureEntryFaceGetDefaultTexture);
                UUID uuidResolveBakedTextureId2 = resolveBakedTextureId(textureID);
                if (uuidEquals(uuidResolveBakedTextureId2, textureID) || (sLTextureEntryFaceGetFace.hasAttribute() & 1) == 0) {
                    sLTextureEntryFaceArr[i] = sLTextureEntryFaceGetFace;
                } else {
                    sLTextureEntryFaceArr[i] = withTextureId(sLTextureEntryFaceGetFace, uuidResolveBakedTextureId2);
                    z2 = true;
                }
            }
            i++;
            j = 0;
            j2 = 1;
        }
        if (!z2) {
            return sLTextureEntry;
        }
        if (z) {
            sLTextureEntryFaceGetDefaultTexture = withTextureId(sLTextureEntryFaceGetDefaultTexture, uuidResolveBakedTextureId);
        }
        return SLTextureEntry.create(sLTextureEntryFaceGetDefaultTexture, sLTextureEntryFaceArr);
    }
}
