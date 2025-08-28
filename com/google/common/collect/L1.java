package com.google.common.collect;

import java.util.Iterator;

public final class l1 extends m1 {
    public final Iterable[] c;

    public l1(Iterable[] arr_iterable) {
        this.c = arr_iterable;
        super();
    }

    @Override
    public Iterator iterator() {
        return S2.concat(new k1(this, this.c.length));
    }
}

