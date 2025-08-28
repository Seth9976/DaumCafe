package k4;

import j4.Y;
import t3.m;
import t3.n;

public final class u implements Runnable {
    public final int b;
    public final String c;
    public final long d;
    public final long e;
    public final Object f;

    public u(Object object0, String s, long v, long v1, int v2) {
        this.b = v2;
        this.f = object0;
        this.c = s;
        this.d = v;
        this.e = v1;
        super();
    }

    @Override
    public final void run() {
        if(this.b != 0) {
            ((n)Y.castNonNull(((m)this.f).b)).onAudioDecoderInitialized(this.c, this.d, this.e);
            return;
        }
        ((w)Y.castNonNull(((v)this.f).b)).onVideoDecoderInitialized(this.c, this.d, this.e);
    }
}

