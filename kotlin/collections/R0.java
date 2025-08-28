package kotlin.collections;

import U7.l;
import java.util.Iterator;

public final class r0 implements w0 {
    public final Iterable a;
    public final l b;

    public r0(Iterable iterable0, l l0) {
        this.a = iterable0;
        this.b = l0;
        super();
    }

    @Override  // kotlin.collections.w0
    public Object keyOf(Object object0) {
        return this.b.invoke(object0);
    }

    @Override  // kotlin.collections.w0
    public Iterator sourceIterator() {
        return this.a.iterator();
    }
}

