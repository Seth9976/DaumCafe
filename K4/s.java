package k4;

public final class s implements Runnable {
    public final v b;
    public final int c;
    public final long d;

    public s(v v0, int v1, long v2) {
        super();
        this.b = v0;
        this.c = v1;
        this.d = v2;
    }

    @Override
    public final void run() {
        this.b.b.onDroppedFrames(this.c, this.d);
    }
}

