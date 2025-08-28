package kotlin.reflect.jvm.internal.impl.util;

import V7.a;
import java.util.Iterator;
import kotlin.jvm.internal.s;

public abstract class d implements a, Iterable {
    public d(s s0) {
        super();
    }

    public abstract Object get(int arg1);

    public abstract int getSize();

    @Override
    public Iterator iterator() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public abstract void set(int arg1, Object arg2);
}

