package r1;

import android.media.AudioManager.OnAudioFocusChangeListener;
import android.os.Handler;
import android.os.Looper;
import androidx.media.AudioAttributesCompat;

public final class f {
    public int a;
    public AudioManager.OnAudioFocusChangeListener b;
    public Handler c;
    public AudioAttributesCompat d;
    public boolean e;

    public f(int v) {
        super();
        this.d = g.g;
        this.setFocusGain(v);
    }

    public f(g g0) {
        super();
        this.d = g.g;
        if(g0 == null) {
            throw new IllegalArgumentException("AudioFocusRequestCompat to copy must not be null");
        }
        this.a = g0.getFocusGain();
        this.b = g0.getOnAudioFocusChangeListener();
        this.c = g0.getFocusChangeHandler();
        this.d = g0.getAudioAttributesCompat();
        this.e = g0.willPauseWhenDucked();
    }

    public g build() {
        if(this.b == null) {
            throw new IllegalStateException("Can\'t build an AudioFocusRequestCompat instance without a listener");
        }
        return new g(this.a, this.b, this.c, this.d, this.e);
    }

    public f setAudioAttributes(AudioAttributesCompat audioAttributesCompat0) {
        if(audioAttributesCompat0 == null) {
            throw new NullPointerException("Illegal null AudioAttributes");
        }
        this.d = audioAttributesCompat0;
        return this;
    }

    public f setFocusGain(int v) {
        if(v != 1 && v != 2 && v != 3 && v != 4) {
            throw new IllegalArgumentException("Illegal audio focus gain type " + v);
        }
        this.a = v;
        return this;
    }

    public f setOnAudioFocusChangeListener(AudioManager.OnAudioFocusChangeListener audioManager$OnAudioFocusChangeListener0) {
        return this.setOnAudioFocusChangeListener(audioManager$OnAudioFocusChangeListener0, new Handler(Looper.getMainLooper()));
    }

    public f setOnAudioFocusChangeListener(AudioManager.OnAudioFocusChangeListener audioManager$OnAudioFocusChangeListener0, Handler handler0) {
        if(audioManager$OnAudioFocusChangeListener0 == null) {
            throw new IllegalArgumentException("OnAudioFocusChangeListener must not be null");
        }
        if(handler0 == null) {
            throw new IllegalArgumentException("Handler must not be null");
        }
        this.b = audioManager$OnAudioFocusChangeListener0;
        this.c = handler0;
        return this;
    }

    public f setWillPauseWhenDucked(boolean z) {
        this.e = z;
        return this;
    }
}

