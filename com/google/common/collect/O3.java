package com.google.common.collect;

import java.util.AbstractList;
import java.util.ListIterator;

public final class o3 extends j7 {
    public final int c;
    public final AbstractList d;

    public o3(AbstractList abstractList0, ListIterator listIterator0, int v) {
        this.c = v;
        this.d = abstractList0;
        super(listIterator0);
    }

    @Override  // com.google.common.collect.i7
    public final Object a(Object object0) {
        return this.c == 0 ? ((Lists.TransformingRandomAccessList)this.d).function.apply(object0) : ((Lists.TransformingSequentialList)this.d).function.apply(object0);
    }
}

