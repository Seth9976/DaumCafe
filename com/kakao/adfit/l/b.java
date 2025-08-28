package com.kakao.adfit.l;

import android.media.MediaPlayer.OnPreparedListener;
import android.media.MediaPlayer;

public final class b implements MediaPlayer.OnPreparedListener {
    public final a a;

    public b(a a0) {
        super();
        this.a = a0;
    }

    @Override  // android.media.MediaPlayer$OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer0) {
        a.a(this.a, mediaPlayer0);
    }
}

