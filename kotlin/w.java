package kotlin;

import V7.a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;

public final class w implements a, Iterator {
    public final byte[] b;
    public int c;

    public w(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "array");
        super();
        this.b = arr_b;
    }

    @Override
    public boolean hasNext() {
        return this.c < this.b.length;
    }

    @Override
    public Object next() {
        return v.box-impl(this.next-w2LRezQ());
    }

    public byte next-w2LRezQ() {
        int v = this.c;
        byte[] arr_b = this.b;
        if(v >= arr_b.length) {
            throw new NoSuchElementException(String.valueOf(this.c));
        }
        this.c = v + 1;
        return v.constructor-impl(arr_b[v]);
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

