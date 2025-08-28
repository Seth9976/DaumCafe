package r3;

import android.media.AudioManager.OnAudioFocusChangeListener;
import android.os.Handler;

public final class d implements AudioManager.OnAudioFocusChangeListener {
    public final Handler a;
    public final f b;

    public d(f f0, Handler handler0) {
        this.b = f0;
        super();
        this.a = handler0;
    }

    @Override  // android.media.AudioManager$OnAudioFocusChangeListener
    public void onAudioFocusChange(int v) {
        Bd.f f0 = new Bd.f(this, v, 5);
        this.a.post(f0);
    }
}

