package L7;

import U7.a;
import kotlin.B;
import kotlin.jvm.internal.i;

public final class f implements a {
    public final int b;
    public final int[] c;

    public f(int[] arr_v, int v) {
        this.b = v;
        this.c = arr_v;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        return this.b != 0 ? i.iterator(this.c) : B.iterator-impl(this.c);
    }
}

