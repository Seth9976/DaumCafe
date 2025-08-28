package com.google.common.collect;

import java.util.AbstractSequentialList;
import java.util.ListIterator;

public final class b3 extends AbstractSequentialList {
    public final LinkedListMultimap b;

    public b3(LinkedListMultimap linkedListMultimap0) {
        this.b = linkedListMultimap0;
        super();
    }

    @Override
    public ListIterator listIterator(int v) {
        f3 f30 = new f3(this.b, v);
        return new a3(f30, f30);
    }

    @Override
    public int size() {
        return this.b.size;
    }
}

