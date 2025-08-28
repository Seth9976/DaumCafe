package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.A;

public final class q implements t {
    public final t a;

    public q(t t0) {
        A.checkNotNullParameter(t0, "sequence");
        super();
        this.a = t0;
    }

    public static final t access$getSequence$p(q q0) {
        return q0.a;
    }

    @Override  // kotlin.sequences.t
    public Iterator iterator() {
        return new p(this);
    }
}

