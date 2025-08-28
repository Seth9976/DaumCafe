package kotlin.sequences;

import U7.l;
import java.util.Iterator;
import kotlin.jvm.internal.A;

public final class c implements t {
    public final t a;
    public final l b;

    public c(t t0, l l0) {
        A.checkNotNullParameter(t0, "source");
        A.checkNotNullParameter(l0, "keySelector");
        super();
        this.a = t0;
        this.b = l0;
    }

    @Override  // kotlin.sequences.t
    public Iterator iterator() {
        return new b(this.a.iterator(), this.b);
    }
}

