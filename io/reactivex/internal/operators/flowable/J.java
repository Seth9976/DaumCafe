package io.reactivex.internal.operators.flowable;

import java.util.Iterator;
import oe.b;

public final class j implements Iterable {
    public final b b;

    public j(b b0) {
        super();
        this.b = b0;
    }

    @Override
    public Iterator iterator() {
        i i0 = new i();
        return new h(this.b, i0);
    }
}

