package k4;

public final class r implements Runnable {
    public final v b;
    public final int c;
    public final int d;
    public final int e;
    public final float f;

    public r(v v0, int v1, int v2, int v3, float f) {
        super();
        this.b = v0;
        this.c = v1;
        this.d = v2;
        this.e = v3;
        this.f = f;
    }

    @Override
    public final void run() {
        this.b.b.onVideoSizeChanged(this.c, this.d, this.e, this.f);
    }
}

