package kotlin.collections;

import U7.l;
import java.util.Iterator;
import kotlin.jvm.internal.h;

public final class a0 implements w0 {
    public final Object[] a;
    public final l b;

    public a0(Object[] arr_object, l l0) {
        this.a = arr_object;
        this.b = l0;
        super();
    }

    @Override  // kotlin.collections.w0
    public Object keyOf(Object object0) {
        return this.b.invoke(object0);
    }

    @Override  // kotlin.collections.w0
    public Iterator sourceIterator() {
        return h.iterator(this.a);
    }
}

