package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.i;
import kotlin.sequences.t;

public final class W implements t {
    public final float[] a;

    public W(float[] arr_f) {
        this.a = arr_f;
        super();
    }

    @Override  // kotlin.sequences.t
    public Iterator iterator() {
        return i.iterator(this.a);
    }
}

