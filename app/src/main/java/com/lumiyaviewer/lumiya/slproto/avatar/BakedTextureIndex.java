package com.lumiyaviewer.lumiya.slproto.avatar;

import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public enum BakedTextureIndex {
    BAKED_HEAD(AvatarTextureFaceIndex.TEX_HEAD_BAKED),
    BAKED_UPPER(AvatarTextureFaceIndex.TEX_UPPER_BAKED),
    BAKED_LOWER(AvatarTextureFaceIndex.TEX_LOWER_BAKED),
    BAKED_EYES(AvatarTextureFaceIndex.TEX_EYES_BAKED),
    BAKED_SKIRT(AvatarTextureFaceIndex.TEX_SKIRT_BAKED),
    BAKED_HAIR(AvatarTextureFaceIndex.TEX_HAIR_BAKED),
    BAKED_LEFT_ARM(AvatarTextureFaceIndex.TEX_LEFT_ARM_BAKED),
    BAKED_LEFT_LEG(AvatarTextureFaceIndex.TEX_LEFT_LEG_BAKED),
    BAKED_AUX1(AvatarTextureFaceIndex.TEX_AUX1_BAKED),
    BAKED_AUX2(AvatarTextureFaceIndex.TEX_AUX2_BAKED),
    BAKED_AUX3(AvatarTextureFaceIndex.TEX_AUX3_BAKED);

    private static final UUID[] USE_BAKED_TEXTURE_IDS = {UUID.fromString("5a9f4a74-30f2-821c-b88d-70499d3e7183"), UUID.fromString("ae2de45c-d252-50b8-5c6e-19f39ce79317"), UUID.fromString("24daea5f-0539-cfcf-047f-fbc40b2786ba"), UUID.fromString("52cc6bb6-2ee5-e632-d3ad-50197b1dcb8a"), UUID.fromString("43529ce8-7faa-ad92-165a-bc4078371687"), UUID.fromString("09aac1fb-6bce-0bee-7d44-caac6dbb6c63"), UUID.fromString("ff62763f-d60a-9855-890b-0c96f8f8cd98"), UUID.fromString("8e915e25-31d1-cc95-ae08-d58a47488251"), UUID.fromString("9742065b-19b5-297c-858a-29711d539043"), UUID.fromString("03642e83-2bd1-4eb9-34b4-4c47ed586d2d"), UUID.fromString("edd51b77-fc10-ce7a-4b3d-011dfc349e4f")};
    private AvatarTextureFaceIndex faceIndex;

    BakedTextureIndex(AvatarTextureFaceIndex avatarTextureFaceIndex) {
        this.faceIndex = avatarTextureFaceIndex;
    }

    public static BakedTextureIndex getByUseBakedTextureId(UUID uuid) {
        if (uuid == null) {
            return null;
        }
        UUID[] uuidArr = USE_BAKED_TEXTURE_IDS;
        int length = uuidArr.length;
        for (int i = 0; i < length; i++) {
            if (uuidArr[i].equals(uuid)) {
                return values()[i];
            }
        }
        return null;
    }

    public static boolean isUseBakedTextureId(UUID uuid) {
        return getByUseBakedTextureId(uuid) != null;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static BakedTextureIndex[] valuesCustom() {
        return values();
    }

    public AvatarTextureFaceIndex getFaceIndex() {
        return this.faceIndex;
    }

    public UUID getUseBakedTextureId() {
        return USE_BAKED_TEXTURE_IDS[ordinal()];
    }
}
