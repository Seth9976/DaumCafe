package t3;

import android.media.AudioTrack;

public final class y extends Thread {
    public final AudioTrack b;

    public y(AudioTrack audioTrack0) {
        this.b = audioTrack0;
        super();
    }

    @Override
    public void run() {
        this.b.release();
    }
}

