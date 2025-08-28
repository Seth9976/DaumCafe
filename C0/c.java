package c0;

public abstract class c implements g {
    public static final int $stable;

    public c() {
        super();
    }

    public abstract int next(int arg1);

    @Override  // c0.g
    public int nextEndBoundary(int v) {
        return this.next(v);
    }

    @Override  // c0.g
    public int nextStartBoundary(int v) {
        int v1 = this.next(v);
        if(v1 == -1) {
            return -1;
        }
        return this.next(v1) == -1 ? -1 : v1;
    }

    public abstract int previous(int arg1);

    @Override  // c0.g
    public int previousEndBoundary(int v) {
        int v1 = this.previous(v);
        if(v1 == -1) {
            return -1;
        }
        return this.previous(v1) == -1 ? -1 : v1;
    }

    @Override  // c0.g
    public int previousStartBoundary(int v) {
        return this.previous(v);
    }
}

