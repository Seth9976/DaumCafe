package L7;

import U7.a;
import kotlin.F;
import kotlin.jvm.internal.i;

public final class g implements a {
    public final int b;
    public final long[] c;

    public g(long[] arr_v, int v) {
        this.b = v;
        this.c = arr_v;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        return this.b != 0 ? i.iterator(this.c) : F.iterator-impl(this.c);
    }
}

