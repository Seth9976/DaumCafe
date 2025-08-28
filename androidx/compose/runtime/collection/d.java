package androidx.compose.runtime.collection;

import V7.e;
import java.util.List;
import java.util.ListIterator;

public final class d implements e, ListIterator {
    public final List b;
    public int c;

    public d(List list0, int v) {
        super();
        this.b = list0;
        this.c = v;
    }

    @Override
    public void add(Object object0) {
        this.b.add(this.c, object0);
        ++this.c;
    }

    @Override
    public boolean hasNext() {
        return this.c < this.b.size();
    }

    @Override
    public boolean hasPrevious() {
        return this.c > 0;
    }

    @Override
    public Object next() {
        int v = this.c;
        this.c = v + 1;
        return this.b.get(v);
    }

    @Override
    public int nextIndex() {
        return this.c;
    }

    @Override
    public Object previous() {
        int v = this.c - 1;
        this.c = v;
        return this.b.get(v);
    }

    @Override
    public int previousIndex() {
        return this.c - 1;
    }

    @Override
    public void remove() {
        int v = this.c - 1;
        this.c = v;
        this.b.remove(v);
    }

    @Override
    public void set(Object object0) {
        this.b.set(this.c, object0);
    }
}

