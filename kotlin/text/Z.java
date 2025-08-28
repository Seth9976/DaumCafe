package kotlin.text;

import P7.c;
import Z7.q;
import java.util.Iterator;
import kotlin.collections.a;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.sequences.SequencesKt___SequencesKt;

public final class z extends a implements u {
    public final A b;

    public z(A a0) {
        super();
        this.b = a0;
    }

    // 去混淆评级： 低(20)
    @Override  // kotlin.collections.a
    public final boolean contains(Object object0) {
        return (object0 == null ? true : object0 instanceof s) ? this.contains(((s)object0)) : false;
    }

    public boolean contains(s s0) {
        return super.contains(s0);
    }

    @Override  // kotlin.text.u
    public s get(int v) {
        A a0 = this.b;
        q q0 = E.access$range(A.access$getMatchResult(a0), v);
        if(((int)q0.getStart()) >= 0) {
            String s = A.access$getMatchResult(a0).group(v);
            kotlin.jvm.internal.A.checkNotNullExpressionValue(s, "group(...)");
            return new s(s, q0);
        }
        return null;
    }

    @Override  // kotlin.text.u
    public s get(String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "name");
        return c.IMPLEMENTATIONS.getMatchResultNamedGroup(A.access$getMatchResult(this.b), s);
    }

    @Override  // kotlin.collections.a
    public int getSize() {
        return A.access$getMatchResult(this.b).groupCount() + 1;
    }

    @Override  // kotlin.collections.a
    public boolean isEmpty() {
        return false;
    }

    @Override  // kotlin.collections.a
    public Iterator iterator() {
        return SequencesKt___SequencesKt.map(s0.asSequence(h0.getIndices(this)), new Ac.c(this, 22)).iterator();
    }
}

