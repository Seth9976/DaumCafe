package L7;

import U7.a;
import kotlin.jvm.internal.i;
import kotlin.x;

public final class h implements a {
    public final int b;
    public final byte[] c;

    public h(byte[] arr_b, int v) {
        this.b = v;
        this.c = arr_b;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        return this.b != 0 ? i.iterator(this.c) : x.iterator-impl(this.c);
    }
}

