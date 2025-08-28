package kotlin.collections.builders;

import V7.e;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;

public final class b implements e, ListIterator {
    public final BuilderSubList b;
    public int c;
    public int d;
    public int e;

    public b(BuilderSubList listBuilder$BuilderSubList0, int v) {
        A.checkNotNullParameter(listBuilder$BuilderSubList0, "list");
        super();
        this.b = listBuilder$BuilderSubList0;
        this.c = v;
        this.d = -1;
        this.e = listBuilder$BuilderSubList0.modCount;
    }

    public final void a() {
        if(this.b.root.modCount != this.e) {
            throw new ConcurrentModificationException();
        }
    }

    @Override
    public void add(Object object0) {
        this.a();
        int v = this.c;
        this.c = v + 1;
        this.b.add(v, object0);
        this.d = -1;
        this.e = this.b.modCount;
    }

    @Override
    public boolean hasNext() {
        return this.c < this.b.length;
    }

    @Override
    public boolean hasPrevious() {
        return this.c > 0;
    }

    @Override
    public Object next() {
        this.a();
        BuilderSubList listBuilder$BuilderSubList0 = this.b;
        if(this.c >= listBuilder$BuilderSubList0.length) {
            throw new NoSuchElementException();
        }
        int v = this.c;
        this.c = v + 1;
        this.d = v;
        return listBuilder$BuilderSubList0.backing[listBuilder$BuilderSubList0.offset + this.d];
    }

    @Override
    public int nextIndex() {
        return this.c;
    }

    @Override
    public Object previous() {
        this.a();
        int v = this.c;
        if(v <= 0) {
            throw new NoSuchElementException();
        }
        this.c = v - 1;
        this.d = v - 1;
        return this.b.backing[this.b.offset + this.d];
    }

    @Override
    public int previousIndex() {
        return this.c - 1;
    }

    @Override
    public void remove() {
        this.a();
        int v = this.d;
        if(v == -1) {
            throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
        }
        this.b.removeAt(v);
        this.c = this.d;
        this.d = -1;
        this.e = this.b.modCount;
    }

    @Override
    public void set(Object object0) {
        this.a();
        int v = this.d;
        if(v == -1) {
            throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
        }
        this.b.set(v, object0);
    }
}

