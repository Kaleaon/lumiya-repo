package com.lumiyaviewer.lumiya.render.glres;

import com.lumiyaviewer.lumiya.Debug;
import com.lumiyaviewer.lumiya.render.RenderContext;
import com.lumiyaviewer.lumiya.render.TextureMemoryTracker;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes.dex */
public class GLSyncLoadQueue extends GLLoadQueue implements GLLoadQueue.GLLoadHandler {
    private static final int MAX_LOADS_PER_FRAME = 16;
    private static final int MAX_SIZE_PER_FRAME = 4194304;
    private static final int WAIT_FRAMES_AFTER_LOAD = 3;
    private int framesWait = 0;

    @Override // com.lumiyaviewer.lumiya.render.glres.GLLoadQueue.GLLoadHandler
    public void GLResourceLoaded(GLLoadQueue.GLLoadable gLLoadable) {
        gLLoadable.GLCompleteLoad();
    }

    @Override // com.lumiyaviewer.lumiya.render.glres.GLLoadQueue
    public void RunLoadQueue(@Nonnull RenderContext renderContext) {
        GLLoadQueue.GLLoadable gLLoadablePoll;
        if (this.framesWait != 0) {
            this.framesWait--;
            return;
        }
        int i = 0;
        int i2 = 0;
        while (TextureMemoryTracker.canAllocateMemory(0) && (gLLoadablePoll = this.loadQueue.poll()) != null) {
            if (!TextureMemoryTracker.canAllocateMemory(gLLoadablePoll.GLGetLoadSize())) {
                TextureMemoryTracker.stall();
                this.loadQueue.add(gLLoadablePoll);
                break;
            }
            int iGLLoad = gLLoadablePoll.GLLoad(renderContext, this) + i;
            this.framesWait = 3;
            int i3 = i2 + 1;
            if (i3 >= 16 || iGLLoad >= 4194304) {
                i2 = i3;
                i = iGLLoad;
                break;
            } else {
                i2 = i3;
                i = iGLLoad;
            }
        }
        if (i2 != 0) {
            Debug.Printf("waitForMemory: loadedCount %d, size %d", Integer.valueOf(i2), Integer.valueOf(i));
        }
    }
}
