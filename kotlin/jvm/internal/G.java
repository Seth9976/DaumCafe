package kotlin.jvm.internal;

import V7.a;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class g implements a, Iterator {
    public final Object[] b;
    public int c;

    public g(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "array");
        super();
        this.b = arr_object;
    }

    public final Object[] getArray() {
        return this.b;
    }

    @Override
    public boolean hasNext() {
        return this.c < this.b.length;
    }

    @Override
    public Object next() {
        try {
            int v = this.c;
            this.c = v + 1;
            return this.b[v];
        }
        catch(ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException0) {
            --this.c;
            throw new NoSuchElementException(arrayIndexOutOfBoundsException0.getMessage());
        }
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

