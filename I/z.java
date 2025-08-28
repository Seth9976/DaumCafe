package I;

public final class z extends x {
    public static final int $stable;

    public z() {
        super();
    }

    @Override
    public Object next() {
        this.hasNextKey();
        int v = this.d;
        this.d = v + 2;
        return this.b[v];
    }
}

