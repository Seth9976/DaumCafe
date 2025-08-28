package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.A;

public final class e implements f, t {
    public final t a;
    public final int b;

    public e(t t0, int v) {
        A.checkNotNullParameter(t0, "sequence");
        super();
        this.a = t0;
        this.b = v;
        if(v < 0) {
            throw new IllegalArgumentException(("count must be non-negative, but was " + v + '.').toString());
        }
    }

    public static final int access$getCount$p(e e0) {
        return e0.b;
    }

    public static final t access$getSequence$p(e e0) {
        return e0.a;
    }

    @Override  // kotlin.sequences.f
    public t drop(int v) {
        int v1 = this.b + v;
        return v1 >= 0 ? new e(this.a, v1) : new e(this, v);
    }

    @Override  // kotlin.sequences.t, kotlin.sequences.f
    public Iterator iterator() {
        return new d(this);
    }

    @Override  // kotlin.sequences.f
    public t take(int v) {
        int v1 = this.b;
        int v2 = v1 + v;
        return v2 < 0 ? new P(this, v) : new N(this.a, v1, v2);
    }
}

