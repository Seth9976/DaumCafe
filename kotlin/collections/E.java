package kotlin.collections;

import java.util.ListIterator;
import java.util.NoSuchElementException;

public final class e extends d implements ListIterator {
    public final g d;

    public e(g g0, int v) {
        this.d = g0;
        super(g0);
        g.Companion.checkPositionIndex$kotlin_stdlib(v, g0.size());
        this.b = v;
    }

    @Override
    public void add(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean hasPrevious() {
        return this.b > 0;
    }

    @Override
    public int nextIndex() {
        return this.b;
    }

    @Override
    public Object previous() {
        if(!this.hasPrevious()) {
            throw new NoSuchElementException();
        }
        int v = this.b - 1;
        this.b = v;
        return this.d.get(v);
    }

    @Override
    public int previousIndex() {
        return this.b - 1;
    }

    @Override
    public void set(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

