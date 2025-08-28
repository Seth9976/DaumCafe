package t;

public final class b extends e {
    public final int d;

    public b(c c0, c c1, int v) {
        this.d = v;
        super();
        this.b = c1;
        this.c = c0;
    }

    @Override  // t.e
    public final c a(c c0) {
        return this.d == 0 ? c0.e : c0.d;
    }

    @Override  // t.e
    public final c b(c c0) {
        return this.d == 0 ? c0.d : c0.e;
    }
}

