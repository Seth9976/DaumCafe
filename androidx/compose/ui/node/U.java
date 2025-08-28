package androidx.compose.ui.node;

import V7.a;
import androidx.compose.ui.v;
import java.util.ListIterator;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class u implements a, ListIterator {
    public int b;
    public final int c;
    public final int d;
    public final w e;

    public u(w w0, int v, int v1, int v2) {
        this.e = w0;
        super();
        this.b = v;
        this.c = v1;
        this.d = v2;
    }

    public u(w w0, int v, int v1, int v2, int v3, s s0) {
        if((v3 & 1) != 0) {
            v = 0;
        }
        if((v3 & 2) != 0) {
            v1 = 0;
        }
        if((v3 & 4) != 0) {
            v2 = w0.size();
        }
        this(w0, v, v1, v2);
    }

    public void add(v v0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public void add(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final int getIndex() {
        return this.b;
    }

    public final int getMaxIndex() {
        return this.d;
    }

    public final int getMinIndex() {
        return this.c;
    }

    @Override
    public boolean hasNext() {
        return this.b < this.d;
    }

    @Override
    public boolean hasPrevious() {
        return this.b > this.c;
    }

    public v next() {
        Object[] arr_object = w.access$getValues$p(this.e);
        int v = this.b;
        this.b = v + 1;
        Object object0 = arr_object[v];
        A.checkNotNull(object0, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (v)object0;
    }

    @Override
    public Object next() {
        return this.next();
    }

    @Override
    public int nextIndex() {
        return this.b - this.c;
    }

    public v previous() {
        int v = this.b - 1;
        this.b = v;
        Object object0 = w.access$getValues$p(this.e)[v];
        A.checkNotNull(object0, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (v)object0;
    }

    @Override
    public Object previous() {
        return this.previous();
    }

    @Override
    public int previousIndex() {
        return this.b - this.c - 1;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public void set(v v0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public void set(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setIndex(int v) {
        this.b = v;
    }
}

