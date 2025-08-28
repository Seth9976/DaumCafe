package r1;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest.Builder;
import android.media.AudioFocusRequest;
import android.media.AudioManager.OnAudioFocusChangeListener;
import android.os.Handler;
import androidx.core.util.f;
import androidx.media.AudioAttributesCompat;

public final class g {
    public final int a;
    public final AudioManager.OnAudioFocusChangeListener b;
    public final Handler c;
    public final AudioAttributesCompat d;
    public final boolean e;
    public final AudioFocusRequest f;
    public static final AudioAttributesCompat g;

    static {
        g.g = new a().setUsage(1).build();
    }

    public g(int v, AudioManager.OnAudioFocusChangeListener audioManager$OnAudioFocusChangeListener0, Handler handler0, AudioAttributesCompat audioAttributesCompat0, boolean z) {
        super();
        this.a = v;
        this.c = handler0;
        this.d = audioAttributesCompat0;
        this.e = z;
        this.b = audioManager$OnAudioFocusChangeListener0;
        this.f = new AudioFocusRequest.Builder(v).setAudioAttributes((audioAttributesCompat0 == null ? null : ((AudioAttributes)audioAttributesCompat0.unwrap()))).setWillPauseWhenDucked(z).setOnAudioFocusChangeListener(audioManager$OnAudioFocusChangeListener0, handler0).build();
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof g ? this.a == ((g)object0).a && this.e == ((g)object0).e && f.equals(this.b, ((g)object0).b) && f.equals(this.c, ((g)object0).c) && f.equals(this.d, ((g)object0).d) : false;
    }

    public AudioAttributesCompat getAudioAttributesCompat() {
        return this.d;
    }

    public Handler getFocusChangeHandler() {
        return this.c;
    }

    public int getFocusGain() {
        return this.a;
    }

    public AudioManager.OnAudioFocusChangeListener getOnAudioFocusChangeListener() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return f.hash(new Object[]{this.a, this.b, this.c, this.d, Boolean.valueOf(this.e)});
    }

    public boolean willPauseWhenDucked() {
        return this.e;
    }
}

