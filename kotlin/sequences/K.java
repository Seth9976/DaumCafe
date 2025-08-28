package kotlin.sequences;

import U7.l;
import java.util.Iterator;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class k implements t {
    public final t a;
    public final boolean b;
    public final l c;

    public k(t t0, boolean z, l l0) {
        A.checkNotNullParameter(t0, "sequence");
        A.checkNotNullParameter(l0, "predicate");
        super();
        this.a = t0;
        this.b = z;
        this.c = l0;
    }

    public k(t t0, boolean z, l l0, int v, s s0) {
        if((v & 2) != 0) {
            z = true;
        }
        this(t0, z, l0);
    }

    public static final l access$getPredicate$p(k k0) {
        return k0.c;
    }

    public static final boolean access$getSendWhen$p(k k0) {
        return k0.b;
    }

    public static final t access$getSequence$p(k k0) {
        return k0.a;
    }

    @Override  // kotlin.sequences.t
    public Iterator iterator() {
        return new j(this);
    }
}

