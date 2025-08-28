package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.ListIterator;

public final class V implements ListIterator {
    public final ListIterator b;

    public V(X x0, int v) {
        super();
        this.b = x0.b.listIterator(v);
    }

    @Override
    public void add(Object object0) {
        this.add(((String)object0));
    }

    public void add(String s) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean hasNext() {
        return this.b.hasNext();
    }

    @Override
    public boolean hasPrevious() {
        return this.b.hasPrevious();
    }

    @Override
    public Object next() {
        return this.next();
    }

    public String next() {
        return (String)this.b.next();
    }

    @Override
    public int nextIndex() {
        return this.b.nextIndex();
    }

    @Override
    public Object previous() {
        return this.previous();
    }

    public String previous() {
        return (String)this.b.previous();
    }

    @Override
    public int previousIndex() {
        return this.b.previousIndex();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void set(Object object0) {
        this.set(((String)object0));
    }

    public void set(String s) {
        throw new UnsupportedOperationException();
    }
}

