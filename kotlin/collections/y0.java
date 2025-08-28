package kotlin.collections;

import V7.a;
import java.util.Iterator;
import kotlin.jvm.internal.A;

public final class y0 implements a, Iterable {
    public final U7.a b;

    public y0(U7.a a0) {
        A.checkNotNullParameter(a0, "iteratorFactory");
        super();
        this.b = a0;
    }

    @Override
    public Iterator iterator() {
        return new z0(((Iterator)this.b.invoke()));
    }
}

