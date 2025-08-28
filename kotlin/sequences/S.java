package kotlin.sequences;

import U7.p;
import java.util.Iterator;
import kotlin.jvm.internal.A;

public final class s implements t {
    public final t a;
    public final t b;
    public final p c;

    public s(t t0, t t1, p p0) {
        A.checkNotNullParameter(t0, "sequence1");
        A.checkNotNullParameter(t1, "sequence2");
        A.checkNotNullParameter(p0, "transform");
        super();
        this.a = t0;
        this.b = t1;
        this.c = p0;
    }

    public static final t access$getSequence1$p(s s0) {
        return s0.a;
    }

    public static final t access$getSequence2$p(s s0) {
        return s0.b;
    }

    public static final p access$getTransform$p(s s0) {
        return s0.c;
    }

    @Override  // kotlin.sequences.t
    public Iterator iterator() {
        return new r(this);
    }
}

