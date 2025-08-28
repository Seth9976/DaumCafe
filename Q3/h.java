package Q3;

import java.io.IOException;

public final class H implements Runnable {
    public final M b;
    public final P c;
    public final N d;
    public final O e;
    public final IOException f;
    public final boolean g;

    public H(M m0, P p0, N n0, O o0, IOException iOException0, boolean z) {
        super();
        this.b = m0;
        this.c = p0;
        this.d = n0;
        this.e = o0;
        this.f = iOException0;
        this.g = z;
    }

    @Override
    public final void run() {
        this.c.onLoadError(this.b.windowIndex, this.b.mediaPeriodId, this.d, this.e, this.f, this.g);
    }
}

