package S1;

public final class g implements Runnable {
    public final int b;
    public final h c;

    public g(h h0, int v) {
        this.b = v;
        this.c = h0;
        super();
    }

    @Override
    public final void run() {
        if(this.b != 0) {
            h.b(this.c);
            return;
        }
        h.a(this.c);
    }
}

