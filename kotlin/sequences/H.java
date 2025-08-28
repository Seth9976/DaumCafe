package kotlin.sequences;

import U7.l;
import java.util.Iterator;
import kotlin.jvm.internal.A;

public final class h implements t {
    public final t a;
    public final l b;

    public h(t t0, l l0) {
        A.checkNotNullParameter(t0, "sequence");
        A.checkNotNullParameter(l0, "predicate");
        super();
        this.a = t0;
        this.b = l0;
    }

    public static final l access$getPredicate$p(h h0) {
        return h0.b;
    }

    public static final t access$getSequence$p(h h0) {
        return h0.a;
    }

    @Override  // kotlin.sequences.t
    public Iterator iterator() {
        return new g(this);
    }
}

