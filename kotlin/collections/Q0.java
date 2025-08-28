package kotlin.collections;

import java.util.Iterator;
import kotlin.sequences.t;

public final class q0 implements t {
    public final Iterable a;

    public q0(Iterable iterable0) {
        this.a = iterable0;
        super();
    }

    @Override  // kotlin.sequences.t
    public Iterator iterator() {
        return this.a.iterator();
    }
}

