package androidx.media;

import android.annotation.SuppressLint;
import android.media.AudioAttributes;

public class AudioAttributesImplApi21 implements AudioAttributesImpl {
    public AudioAttributes mAudioAttributes;
    public int mLegacyStreamType;

    public AudioAttributesImplApi21() {
        super();
        this.mLegacyStreamType = -1;
    }

    public AudioAttributesImplApi21(AudioAttributes audioAttributes0) {
        super();
        this.mAudioAttributes = audioAttributes0;
        this.mLegacyStreamType = -1;
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof AudioAttributesImplApi21 ? this.mAudioAttributes.equals(((AudioAttributesImplApi21)object0).mAudioAttributes) : false;
    }

    @Override  // androidx.media.AudioAttributesImpl
    public Object getAudioAttributes() {
        return this.mAudioAttributes;
    }

    @Override  // androidx.media.AudioAttributesImpl
    public int getContentType() {
        return this.mAudioAttributes.getContentType();
    }

    @Override  // androidx.media.AudioAttributesImpl
    public int getFlags() {
        return this.mAudioAttributes.getFlags();
    }

    @Override  // androidx.media.AudioAttributesImpl
    public int getLegacyStreamType() {
        int v = this.mLegacyStreamType;
        return v == -1 ? AudioAttributesCompat.a(this.getFlags(), this.getUsage(), false) : v;
    }

    @Override  // androidx.media.AudioAttributesImpl
    public int getRawLegacyStreamType() {
        return this.mLegacyStreamType;
    }

    @Override  // androidx.media.AudioAttributesImpl
    public int getUsage() {
        return this.mAudioAttributes.getUsage();
    }

    @Override  // androidx.media.AudioAttributesImpl
    @SuppressLint({"NewApi"})
    public int getVolumeControlStream() {
        return AudioAttributesCompat.a(this.getFlags(), this.getUsage(), true);
    }

    @Override
    public int hashCode() {
        return this.mAudioAttributes.hashCode();
    }

    @Override
    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.mAudioAttributes;
    }
}

