package com.lumiyaviewer.lumiya.voice;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes2.dex */
public class AudioStreamVolumeObserver {
    private AudioStreamVolumeContentObserver mAudioStreamVolumeContentObserver;
    private final Context mContext;

    public interface OnAudioStreamVolumeChangedListener {
        void onAudioStreamVolumeChanged(int i, int i2);
    }

    private static class AudioStreamVolumeContentObserver extends ContentObserver {
        private final AudioManager mAudioManager;
        private final int[] mAudioStreamTypes;
        private final int[] mLastVolumes;
        private final OnAudioStreamVolumeChangedListener mListener;

        AudioStreamVolumeContentObserver(@Nonnull Handler handler, @Nonnull AudioManager audioManager, int[] audioStreamTypes, @Nonnull OnAudioStreamVolumeChangedListener listener) {
            super(handler);
            this.mAudioManager = audioManager;
            this.mAudioStreamTypes = audioStreamTypes;
            this.mListener = listener;
            this.mLastVolumes = new int[this.mAudioStreamTypes.length];
            for (int i = 0; i < this.mAudioStreamTypes.length; i++) {
                this.mLastVolumes[i] = this.mAudioManager.getStreamVolume(this.mAudioStreamTypes[i]);
            }
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            for (int i = 0; i < this.mAudioStreamTypes.length; i++) {
                int currentVolume = this.mAudioManager.getStreamVolume(this.mAudioStreamTypes[i]);
                if (currentVolume != this.mLastVolumes[i]) {
                    this.mLastVolumes[i] = currentVolume;
                    this.mListener.onAudioStreamVolumeChanged(this.mAudioStreamTypes[i], currentVolume);
                }
            }
        }
    }

    public AudioStreamVolumeObserver(@Nonnull Context context) {
        this.mContext = context;
    }

    public void start(int[] audioStreamTypes, @Nonnull OnAudioStreamVolumeChangedListener listener) {
        stop();
        Handler handler = new Handler();
        AudioManager audioManager = (AudioManager) this.mContext.getSystemService("audio");
        this.mAudioStreamVolumeContentObserver = new AudioStreamVolumeContentObserver(handler, audioManager, audioStreamTypes, listener);
        this.mContext.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this.mAudioStreamVolumeContentObserver);
    }

    public void stop() {
        if (this.mAudioStreamVolumeContentObserver != null) {
            this.mContext.getContentResolver().unregisterContentObserver(this.mAudioStreamVolumeContentObserver);
            this.mAudioStreamVolumeContentObserver = null;
        }
    }
}
