package com.lumiyaviewer.lumiya.res.anim;

import android.content.res.AssetManager;
import com.google.common.collect.ImmutableSet;
import com.lumiyaviewer.lumiya.Debug;
import com.lumiyaviewer.lumiya.LumiyaApp;
import com.lumiyaviewer.lumiya.react.Subscription;
import com.lumiyaviewer.lumiya.render.avatar.AnimationData;
import com.lumiyaviewer.lumiya.res.ResourceManager;
import com.lumiyaviewer.lumiya.res.ResourceMemoryCache;
import com.lumiyaviewer.lumiya.res.ResourceRequest;
import com.lumiyaviewer.lumiya.res.executors.LoaderExecutor;
import com.lumiyaviewer.lumiya.slproto.users.manager.assets.AssetData;
import com.lumiyaviewer.lumiya.slproto.users.manager.assets.AssetKey;
import com.lumiyaviewer.lumiya.slproto.users.manager.assets.AssetResponseCacher;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class AnimationCache extends ResourceMemoryCache<UUID, AnimationData> {
    private final ImmutableSet<String> assetAnimations;
    private final AtomicReference<AssetResponseCacher> assetResponseCacher;

    private static class AssetLoadRequest extends ResourceRequest<UUID, AnimationData> implements Runnable {
        private final String assetName;

        AssetLoadRequest(UUID uuid, ResourceManager<UUID, AnimationData> resourceManager, String str) {
            super(uuid, resourceManager);
            this.assetName = str;
        }

        @Override // com.lumiyaviewer.lumiya.res.ResourceRequest
        public void cancelRequest() {
            LoaderExecutor.getInstance().remove(this);
            super.cancelRequest();
        }

        @Override // com.lumiyaviewer.lumiya.res.ResourceRequest
        public void execute() {
            LoaderExecutor.getInstance().execute(this);
        }

        /* JADX WARN: Code duplicated, block: B:45:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // java.lang.Runnable
        public void run() throws Throwable {
            InputStream inputStreamOpen;
            AnimationData animationData;
            InputStream inputStream = null;
            AssetManager assetManager = LumiyaApp.getAssetManager();
            if (assetManager != null) {
                try {
                    inputStreamOpen = assetManager.open("anims/" + this.assetName);
                    if (inputStreamOpen != null) {
                        try {
                            try {
                                animationData = new AnimationData(getParams(), inputStreamOpen);
                                try {
                                    if (animationData.getPriority() >= 6) {
                                        Debug.Printf("Animation: priority %d loaded from asset %s", Integer.valueOf(animationData.getPriority()), this.assetName);
                                    }
                                } catch (IOException e) {
                                    e = e;
                                    inputStream = inputStreamOpen;
                                    try {
                                        Debug.Warning(e);
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (IOException e2) {
                                                Debug.Warning(e2);
                                            }
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        inputStreamOpen = inputStream;
                                        if (inputStreamOpen != null) {
                                            try {
                                                inputStreamOpen.close();
                                            } catch (IOException e3) {
                                                Debug.Warning(e3);
                                            }
                                        }
                                        throw th;
                                    }
                                }
                            } catch (IOException e4) {
                                e = e4;
                                animationData = null;
                                inputStream = inputStreamOpen;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (inputStreamOpen != null) {
                                inputStreamOpen.close();
                            }
                            throw th;
                        }
                    } else {
                        animationData = null;
                    }
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException e5) {
                            Debug.Warning(e5);
                        }
                    }
                } catch (IOException e6) {
                    e = e6;
                    animationData = null;
                } catch (Throwable th3) {
                    th = th3;
                    inputStreamOpen = null;
                }
            } else {
                animationData = null;
            }
            completeRequest(animationData);
        }
    }

    private class DownloadRequest extends ResourceRequest<UUID, AnimationData> implements Subscription.OnData<AssetData>, Subscription.OnError {
        private Subscription<AssetKey, AssetData> assetSubscription;

        DownloadRequest(UUID uuid, ResourceManager<UUID, AnimationData> resourceManager) {
            super(uuid, resourceManager);
        }

        @Override // com.lumiyaviewer.lumiya.res.ResourceRequest
        public void cancelRequest() {
            Subscription<AssetKey, AssetData> subscription = this.assetSubscription;
            if (subscription != null) {
                subscription.unsubscribe();
            }
            super.cancelRequest();
        }

        @Override // com.lumiyaviewer.lumiya.res.ResourceRequest
        public void completeRequest(AnimationData animationData) {
            Subscription<AssetKey, AssetData> subscription = this.assetSubscription;
            if (subscription != null) {
                subscription.unsubscribe();
            }
            super.completeRequest(animationData);
        }

        @Override // com.lumiyaviewer.lumiya.res.ResourceRequest
        public void execute() {
            AssetResponseCacher assetResponseCacher = (AssetResponseCacher) AnimationCache.this.assetResponseCacher.get();
            if (assetResponseCacher != null) {
                this.assetSubscription = assetResponseCacher.getPool().subscribe(AssetKey.createAssetKey(null, null, getParams(), 20), LoaderExecutor.getInstance(), this, this);
            } else {
                completeRequest((AnimationData) null);
            }
        }

        @Override // com.lumiyaviewer.lumiya.react.Subscription.OnData
        public void onData(AssetData assetData) {
            AnimationData animationData;
            if (assetData == null || assetData.getData() == null || assetData.getStatus() != 1) {
                completeRequest((AnimationData) null);
                return;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(assetData.getData());
            try {
                animationData = new AnimationData(getParams(), byteArrayInputStream);
                try {
                    byteArrayInputStream.close();
                } catch (IOException e) {
                    e = e;
                    Debug.Warning(e);
                }
            } catch (IOException e2) {
                e = e2;
                animationData = null;
            }
            completeRequest(animationData);
        }

        @Override // com.lumiyaviewer.lumiya.react.Subscription.OnError
        public void onError(Throwable th) {
            completeRequest((AnimationData) null);
        }
    }

    private static class InstanceHolder {
        private static final AnimationCache Instance = new AnimationCache(null);

        private InstanceHolder() {
        }
    }

    private AnimationCache() {
        this.assetResponseCacher = new AtomicReference<>(null);
        ImmutableSet.Builder builder = ImmutableSet.builder();
        AssetManager assetManager = LumiyaApp.getAssetManager();
        if (assetManager != null) {
            try {
                String[] list = assetManager.list("anims");
                if (list != null) {
                    builder.addAll((Iterable) Arrays.asList(list));
                }
            } catch (IOException e) {
                Debug.Warning(e);
            }
        }
        this.assetAnimations = builder.build();
    }

    /* synthetic */ AnimationCache(AnimationCache animationCache) {
        this();
    }

    public static AnimationCache getInstance() {
        return InstanceHolder.Instance;
    }

    @Override // com.lumiyaviewer.lumiya.res.ResourceManager
    protected /* bridge */ /* synthetic */ ResourceRequest CreateNewRequest(Object obj, ResourceManager resourceManager) {
        return CreateNewRequest((UUID) obj, (ResourceManager<UUID, AnimationData>) resourceManager);
    }

    protected ResourceRequest<UUID, AnimationData> CreateNewRequest(UUID uuid, ResourceManager<UUID, AnimationData> resourceManager) {
        String string = uuid.toString();
        return this.assetAnimations.contains(string) ? new AssetLoadRequest(uuid, resourceManager, string) : new DownloadRequest(uuid, resourceManager);
    }

    public void setAssetResponseCacher(AssetResponseCacher assetResponseCacher) {
        this.assetResponseCacher.set(assetResponseCacher);
    }
}
