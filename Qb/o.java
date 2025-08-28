package Qb;

public final class o implements Runnable {
    public final t b;
    public final long c;
    public final long d;

    public o(t t0, long v, long v1) {
        super();
        this.b = t0;
        this.c = v;
        this.d = v1;
    }

    @Override
    public final void run() {
        this.b.onProgressChanged(((int)(((float)this.c) * 100.0f / ((float)this.d))));
    }
}

