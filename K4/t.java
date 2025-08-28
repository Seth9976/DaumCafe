package k4;

import v3.d;

public final class t implements Runnable {
    public final int b;
    public final v c;
    public final d d;

    public t(v v0, d d0, int v1) {
        this.b = v1;
        this.c = v0;
        this.d = d0;
        super();
    }

    @Override
    public final void run() {
        if(this.b != 0) {
            this.c.b.onVideoEnabled(this.d);
            return;
        }
        this.c.getClass();
        this.d.ensureUpdated();
        this.c.b.onVideoDisabled(this.d);
    }
}

