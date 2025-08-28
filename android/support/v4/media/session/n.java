package android.support.v4.media.session;

import androidx.media.AudioAttributesCompat;

public final class n {
    public static final int PLAYBACK_TYPE_LOCAL = 1;
    public static final int PLAYBACK_TYPE_REMOTE = 2;
    public final int a;
    public final AudioAttributesCompat b;
    public final int c;
    public final int d;
    public final int e;

    public n(int v, AudioAttributesCompat audioAttributesCompat0, int v1, int v2, int v3) {
        super();
        this.a = v;
        this.b = audioAttributesCompat0;
        this.c = v1;
        this.d = v2;
        this.e = v3;
    }

    public AudioAttributesCompat getAudioAttributes() {
        return this.b;
    }

    @Deprecated
    public int getAudioStream() {
        return this.b.getLegacyStreamType();
    }

    public int getCurrentVolume() {
        return this.e;
    }

    public int getMaxVolume() {
        return this.d;
    }

    public int getPlaybackType() {
        return this.a;
    }

    public int getVolumeControl() {
        return this.c;
    }
}

