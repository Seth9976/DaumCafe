package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.i;
import kotlin.sequences.t;

public final class X implements t {
    public final double[] a;

    public X(double[] arr_f) {
        this.a = arr_f;
        super();
    }

    @Override  // kotlin.sequences.t
    public Iterator iterator() {
        return i.iterator(this.a);
    }
}

