package kotlin.sequences;

import U7.l;
import java.util.Iterator;
import kotlin.jvm.internal.A;

public final class m implements t {
    public final t a;
    public final l b;
    public final l c;

    public m(t t0, l l0, l l1) {
        A.checkNotNullParameter(t0, "sequence");
        A.checkNotNullParameter(l0, "transformer");
        A.checkNotNullParameter(l1, "iterator");
        super();
        this.a = t0;
        this.b = l0;
        this.c = l1;
    }

    public static final l access$getIterator$p(m m0) {
        return m0.c;
    }

    public static final t access$getSequence$p(m m0) {
        return m0.a;
    }

    public static final l access$getTransformer$p(m m0) {
        return m0.b;
    }

    @Override  // kotlin.sequences.t
    public Iterator iterator() {
        return new kotlin.sequences.l(this);
    }
}

