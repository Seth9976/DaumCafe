package kotlin.collections;

import V7.a;
import java.util.Iterator;
import kotlin.jvm.internal.i;

public final class O implements a, Iterable {
    public final boolean[] b;

    public O(boolean[] arr_z) {
        this.b = arr_z;
        super();
    }

    @Override
    public Iterator iterator() {
        return i.iterator(this.b);
    }
}

