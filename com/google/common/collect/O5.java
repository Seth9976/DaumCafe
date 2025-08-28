package com.google.common.collect;

import java.util.Iterator;

public final class o5 extends h {
    public final int d;
    public final Iterator e;
    public final p5 f;

    public o5(p5 p50, Iterator iterator0, int v) {
        this.d = v;
        this.f = p50;
        this.e = iterator0;
        super();
    }

    @Override  // com.google.common.collect.h
    public final Object computeNext() {
        if(this.d != 0) {
            while(true) {
                Iterator iterator0 = this.e;
                if(!iterator0.hasNext()) {
                    break;
                }
                Object object0 = iterator0.next();
                Object object1 = ((i5)object0).getElement();
                int v = ((i5)object0).getCount() - this.f.c.count(object1);
                if(v > 0) {
                    return y5.immutableEntry(object1, v);
                }
            }
            this.b = AbstractIterator.State.DONE;
            return null;
        }
        while(true) {
            Iterator iterator1 = this.e;
            if(!iterator1.hasNext()) {
                break;
            }
            Object object2 = iterator1.next();
            Object object3 = ((i5)object2).getElement();
            if(((i5)object2).getCount() > this.f.c.count(object3)) {
                return object3;
            }
        }
        this.b = AbstractIterator.State.DONE;
        return null;
    }
}

