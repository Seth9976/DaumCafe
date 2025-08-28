package com.google.common.collect;

import java.util.Iterator;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;

public final class z0 extends h {
    public final Iterator d;

    public z0(ConcurrentHashMultiset concurrentHashMultiset0) {
        super();
        this.d = concurrentHashMultiset0.countMap.entrySet().iterator();
    }

    @Override  // com.google.common.collect.h
    public final Object computeNext() {
        int v;
        Map.Entry map$Entry0;
        do {
            Iterator iterator0 = this.d;
            if(!iterator0.hasNext()) {
                this.b = AbstractIterator.State.DONE;
                return null;
            }
            Object object0 = iterator0.next();
            map$Entry0 = (Map.Entry)object0;
            v = ((AtomicInteger)map$Entry0.getValue()).get();
        }
        while(v == 0);
        return y5.immutableEntry(map$Entry0.getKey(), v);
    }
}

