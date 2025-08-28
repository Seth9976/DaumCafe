package kotlin.sequences;

import U7.a;
import U7.l;
import java.util.Iterator;
import kotlin.jvm.internal.A;

public final class o implements t {
    public final a a;
    public final l b;

    public o(a a0, l l0) {
        A.checkNotNullParameter(a0, "getInitialValue");
        A.checkNotNullParameter(l0, "getNextValue");
        super();
        this.a = a0;
        this.b = l0;
    }

    public static final a access$getGetInitialValue$p(o o0) {
        return o0.a;
    }

    public static final l access$getGetNextValue$p(o o0) {
        return o0.b;
    }

    @Override  // kotlin.sequences.t
    public Iterator iterator() {
        return new n(this);
    }
}

