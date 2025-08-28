package com.google.common.collect;

import java.util.Collection;
import java.util.Map.Entry;

public class b1 extends n1 {
    public final c1 b;

    public b1(c1 c10) {
        super();
        this.b = c10;
    }

    @Override  // com.google.common.collect.n1
    public final Collection delegate() {
        return n0.filter(this.b.b.entries(), this.b.entryPredicate());
    }

    @Override  // com.google.common.collect.n1
    public boolean remove(Object object0) {
        if(object0 instanceof Map.Entry) {
            c1 c10 = this.b;
            Object object1 = ((Map.Entry)object0).getKey();
            if(c10.b.containsKey(object1)) {
                Object object2 = ((Map.Entry)object0).getKey();
                if(c10.c.apply(object2)) {
                    Object object3 = ((Map.Entry)object0).getKey();
                    Object object4 = ((Map.Entry)object0).getValue();
                    return c10.b.remove(object3, object4);
                }
            }
        }
        return false;
    }
}

