package kotlinx.collections.immutable.implementations.immutableMap;

public final class x extends v {
    public x() {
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

