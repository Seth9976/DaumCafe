package t3;

public final class l implements Runnable {
    public final m b;
    public final int c;
    public final long d;
    public final long e;

    public l(m m0, int v, long v1, long v2) {
        super();
        this.b = m0;
        this.c = v;
        this.d = v1;
        this.e = v2;
    }

    @Override
    public final void run() {
        this.b.b.onAudioSinkUnderrun(this.c, this.d, this.e);
    }
}

