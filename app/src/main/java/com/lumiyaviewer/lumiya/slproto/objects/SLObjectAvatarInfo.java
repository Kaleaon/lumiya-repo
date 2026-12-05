package com.lumiyaviewer.lumiya.slproto.objects;

import com.lumiyaviewer.lumiya.render.avatar.AvatarVisualState;
import com.lumiyaviewer.lumiya.render.spatial.DrawListAvatarEntry;
import com.lumiyaviewer.lumiya.render.spatial.DrawListObjectEntry;
import com.lumiyaviewer.lumiya.slproto.messages.AvatarAnimation;
import com.lumiyaviewer.lumiya.slproto.messages.AvatarAppearance;
import com.lumiyaviewer.lumiya.slproto.textures.SLTextureEntry;
import com.lumiyaviewer.lumiya.slproto.types.LLVector3;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes.dex */
public class SLObjectAvatarInfo extends SLObjectInfo {

    @Nonnull
    private final AvatarVisualState avatarVisualState;
    private LLVector3 hoverOffset;
    private final boolean isMyAvatar;
    private final Map<UUID, Integer> simAttachments = new HashMap();

    public SLObjectAvatarInfo(UUID uuid, UUID uuid2, boolean z) {
        this.isMyAvatar = z;
        this.avatarVisualState = new AvatarVisualState(uuid, this, uuid2);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.UUID, long] */
    private synchronized void setAppearanceHoverAndAttachments(AvatarAppearance avatarAppearance) {
        if (!avatarAppearance.HasAppearanceHover || avatarAppearance.AppearanceHover_Fields.size() <= 0) {
            this.hoverOffset = new LLVector3();
        } else {
            this.hoverOffset = new LLVector3(avatarAppearance.AppearanceHover_Fields.get(0).HoverHeight);
        }
        this.simAttachments.clear();
        ?? uuid = new UUID(0L, uuid);
        for (AvatarAppearance.AttachmentBlock attachmentBlock : avatarAppearance.AttachmentBlock_Fields) {
            if (!uuid.equals(attachmentBlock.ID)) {
                this.simAttachments.put(attachmentBlock.ID, Integer.valueOf(attachmentBlock.AttachmentPoint));
            }
        }
    }

    public void ApplyAvatarAnimation(AvatarAnimation avatarAnimation) {
        this.avatarVisualState.ApplyAvatarAnimation(avatarAnimation);
    }

    public void ApplyAvatarAppearance(AvatarAppearance avatarAppearance) {
        this.avatarVisualState.ApplyAvatarAppearance(avatarAppearance);
        setAppearanceHoverAndAttachments(avatarAppearance);
    }

    public void ApplyAvatarTextures(SLTextureEntry sLTextureEntry, boolean z) {
        this.avatarVisualState.ApplyTextures(sLTextureEntry, z);
    }

    public void ApplyAvatarVisualParams(int[] iArr) {
        this.avatarVisualState.ApplyVisualParams(iArr);
    }

    @Override // com.lumiyaviewer.lumiya.slproto.objects.SLObjectInfo
    @Nonnull
    protected DrawListObjectEntry createDrawListEntry() {
        return new DrawListAvatarEntry(this);
    }

    @Nonnull
    public AvatarVisualState getAvatarVisualState() {
        return this.avatarVisualState;
    }

    public synchronized LLVector3 getHoverOffset() {
        LLVector3 lLVector3 = this.hoverOffset;
        if (lLVector3 != null) {
            return new LLVector3(lLVector3);
        }
        return null;
    }

    @Override // com.lumiyaviewer.lumiya.slproto.objects.SLObjectInfo
    public String getName() {
        return this.isMyAvatar ? "(my avatar)" : "(avatar)";
    }

    public synchronized Map<UUID, Integer> getSimAttachments() {
        return new HashMap(this.simAttachments);
    }

    @Override // com.lumiyaviewer.lumiya.slproto.objects.SLObjectInfo
    public boolean isAvatar() {
        return true;
    }

    public boolean isMyAvatar() {
        return this.isMyAvatar;
    }

    @Override // com.lumiyaviewer.lumiya.slproto.objects.SLObjectInfo
    public void onTexturesUpdate(SLTextureEntry sLTextureEntry) {
        this.avatarVisualState.ApplyTextures(sLTextureEntry, false);
    }
}
