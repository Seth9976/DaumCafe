package androidx.collection;

import V7.e;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.A;

public final class Z implements e, ListIterator {
    public final List b;
    public int c;

    public Z(List list0, int v) {
        A.checkNotNullParameter(list0, "list");
        super();
        this.b = list0;
        this.c = v - 1;
    }

    @Override
    public void add(Object object0) {
        int v = this.c + 1;
        this.c = v;
        this.b.add(v, object0);
    }

    @Override
    public boolean hasNext() {
        return this.c < this.b.size() - 1;
    }

    @Override
    public boolean hasPrevious() {
        return this.c >= 0;
    }

    @Override
    public Object next() {
        int v = this.c + 1;
        this.c = v;
        return this.b.get(v);
    }

    @Override
    public int nextIndex() {
        return this.c + 1;
    }

    @Override
    public Object previous() {
        int v = this.c;
        this.c = v - 1;
        return this.b.get(v);
    }

    @Override
    public int previousIndex() {
        return this.c;
    }

    @Override
    public void remove() {
        this.b.remove(this.c);
        --this.c;
    }

    @Override
    public void set(Object object0) {
        this.b.set(this.c, object0);
    }
}

