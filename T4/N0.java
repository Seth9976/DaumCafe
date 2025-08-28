package t4;

public final class n0 implements Runnable {
    public final int b;
    public final q0 c;

    public n0(q0 q00, int v) {
        super();
        this.c = q00;
        this.b = v;
    }

    @Override
    public final void run() {
        this.c.g(this.b);
    }
}

