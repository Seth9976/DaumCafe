package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import java.util.ListIterator;
import java.util.NoSuchElementException;

public abstract class a implements V7.a, ListIterator {
    public static final int $stable = 8;
    public int b;
    public int c;

    public a(int v, int v1) {
        super();
        this.b = v;
        this.c = v1;
    }

    @Override
    public void add(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void checkHasNext$runtime_release() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
    }

    public final void checkHasPrevious$runtime_release() {
        if(!this.hasPrevious()) {
            throw new NoSuchElementException();
        }
    }

    public final int getIndex() {
        return this.b;
    }

    public final int getSize() {
        return this.c;
    }

    @Override
    public boolean hasNext() {
        return this.b < this.c;
    }

    @Override
    public boolean hasPrevious() {
        return this.b > 0;
    }

    @Override
    public Object next() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public int nextIndex() {
        return this.b;
    }

    @Override
    public int previousIndex() {
        return this.b - 1;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public void set(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setIndex(int v) {
        this.b = v;
    }

    public final void setSize(int v) {
        this.c = v;
    }
}

