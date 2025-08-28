package t3;

import android.media.AudioTrack;

public final class x extends Thread {
    public final AudioTrack b;
    public final E c;

    public x(E e0, AudioTrack audioTrack0) {
        this.c = e0;
        this.b = audioTrack0;
        super();
    }

    @Override
    public void run() {
        E e0;
        try {
            e0 = this.c;
            this.b.flush();
            this.b.release();
        }
        catch(Throwable throwable0) {
            e0.h.open();
            throw throwable0;
        }
        e0.h.open();
    }
}

