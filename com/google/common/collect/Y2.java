package com.google.common.collect;

import java.util.Iterator;
import java.util.List;

public final class y2 extends m1 {
    public final Iterable c;
    public final int d;

    public y2(Iterable iterable0, int v) {
        this.c = iterable0;
        this.d = v;
        super();
    }

    @Override
    public Iterator iterator() {
        Iterable iterable0 = this.c;
        int v = this.d;
        if(iterable0 instanceof List) {
            return ((List)iterable0).subList(Math.min(((List)iterable0).size(), v), ((List)iterable0).size()).iterator();
        }
        Iterator iterator0 = iterable0.iterator();
        S2.advance(iterator0, v);
        return new x2(iterator0);
    }
}

