package L7;

import U7.a;
import kotlin.K;

public final class i implements a {
    public final int b;
    public final short[] c;

    public i(short[] arr_v, int v) {
        this.b = v;
        this.c = arr_v;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        return this.b != 0 ? kotlin.jvm.internal.i.iterator(this.c) : K.iterator-impl(this.c);
    }
}

