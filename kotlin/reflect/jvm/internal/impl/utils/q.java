package kotlin.reflect.jvm.internal.impl.utils;

import V7.c;
import java.util.Iterator;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.h;

public final class q implements c, Iterator {
    public final Iterator b;

    public q(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "array");
        super();
        this.b = h.iterator(arr_object);
    }

    @Override
    public boolean hasNext() {
        return this.b.hasNext();
    }

    @Override
    public Object next() {
        return this.b.next();
    }

    public Void remove() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void remove() {
        this.remove();
    }
}

