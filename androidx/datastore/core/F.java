package androidx.datastore.core;

public final class f extends H {
    public final Object b;
    public final int c;

    public f(Object object0, int v, int v1) {
        super(v1, null);
        this.b = object0;
        this.c = v;
    }

    public final void checkHashCode() {
        if((this.b == null ? 0 : this.b.hashCode()) != this.c) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
        }
    }

    public final int getHashCode() {
        return this.c;
    }

    public final Object getValue() {
        return this.b;
    }
}

