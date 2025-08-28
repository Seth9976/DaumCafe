package com.kakao.adfit.l;

import android.media.MediaPlayer.OnCompletionListener;
import android.media.MediaPlayer;

public final class c implements MediaPlayer.OnCompletionListener {
    public final a a;

    public c(a a0) {
        super();
        this.a = a0;
    }

    @Override  // android.media.MediaPlayer$OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer0) {
        a.b(this.a, mediaPlayer0);
    }
}

