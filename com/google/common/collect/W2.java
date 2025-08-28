package com.google.common.collect;

import com.google.common.base.Q;
import java.util.Iterator;

public final class w2 extends m1 {
    public final Iterable c;
    public final Q d;

    public w2(Iterable iterable0, Q q0) {
        this.c = iterable0;
        this.d = q0;
        super();
    }

    @Override
    public Iterator iterator() {
        return S2.transform(this.c.iterator(), this.d);
    }
}

