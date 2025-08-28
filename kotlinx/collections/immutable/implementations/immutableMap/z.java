package kotlinx.collections.immutable.implementations.immutableMap;

import java.util.Map.Entry;
import kotlin.jvm.internal.A;

public final class z extends v {
    public final h e;

    public z(h h0) {
        A.checkNotNullParameter(h0, "parentIterator");
        super();
        this.e = h0;
    }

    @Override
    public Object next() {
        return this.next();
    }

    public Map.Entry next() {
        this.hasNextKey();
        int v = this.d;
        this.d = v + 2;
        return new c(this.e, this.b[v], this.b[v + 1]);
    }
}

