package com.google.common.collect;

import com.google.common.base.k0;
import java.util.Iterator;

public final class v2 extends m1 {
    public final Iterable c;
    public final k0 d;

    public v2(Iterable iterable0, k0 k00) {
        this.c = iterable0;
        this.d = k00;
        super();
    }

    @Override
    public Iterator iterator() {
        return S2.filter(this.c.iterator(), this.d);
    }
}

