package com.kakao.adfit.l;

import android.media.MediaPlayer.OnSeekCompleteListener;
import android.media.MediaPlayer;

public final class e implements MediaPlayer.OnSeekCompleteListener {
    public final a a;

    public e(a a0) {
        super();
        this.a = a0;
    }

    @Override  // android.media.MediaPlayer$OnSeekCompleteListener
    public final void onSeekComplete(MediaPlayer mediaPlayer0) {
        a.c(this.a, mediaPlayer0);
    }
}

