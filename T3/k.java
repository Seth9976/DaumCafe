package t3;

import v3.d;

public final class k implements Runnable {
    public final int b;
    public final m c;
    public final d d;

    public k(m m0, d d0, int v) {
        this.b = v;
        this.c = m0;
        this.d = d0;
        super();
    }

    @Override
    public final void run() {
        if(this.b != 0) {
            this.c.getClass();
            this.d.ensureUpdated();
            this.c.b.onAudioDisabled(this.d);
            return;
        }
        this.c.b.onAudioEnabled(this.d);
    }
}

