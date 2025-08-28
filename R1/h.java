package r1;

import android.media.AudioManager;

public abstract class h {
    public static final int AUDIOFOCUS_GAIN = 1;
    public static final int AUDIOFOCUS_GAIN_TRANSIENT = 2;
    public static final int AUDIOFOCUS_GAIN_TRANSIENT_EXCLUSIVE = 4;
    public static final int AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK = 3;

    public static int abandonAudioFocusRequest(AudioManager audioManager0, g g0) {
        if(audioManager0 == null) {
            throw new IllegalArgumentException("AudioManager must not be null");
        }
        if(g0 == null) {
            throw new IllegalArgumentException("AudioFocusRequestCompat must not be null");
        }
        return audioManager0.abandonAudioFocusRequest(g0.f);
    }

    public static int getStreamMaxVolume(AudioManager audioManager0, int v) {
        return audioManager0.getStreamMaxVolume(v);
    }

    public static int getStreamMinVolume(AudioManager audioManager0, int v) {
        return audioManager0.getStreamMinVolume(v);
    }

    public static int requestAudioFocus(AudioManager audioManager0, g g0) {
        if(audioManager0 == null) {
            throw new IllegalArgumentException("AudioManager must not be null");
        }
        if(g0 == null) {
            throw new IllegalArgumentException("AudioFocusRequestCompat must not be null");
        }
        return audioManager0.requestAudioFocus(g0.f);
    }
}

