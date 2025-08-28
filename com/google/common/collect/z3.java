package com.google.common.collect;

import com.google.common.base.Q;
import java.util.Map.Entry;

public final class Z3 implements Q {
    public final p4 b;

    public Z3(p4 p40) {
        super();
        this.b = p40;
    }

    @Override  // com.google.common.base.Q
    public Object apply(Object object0) {
        return this.apply(((Map.Entry)object0));
    }

    public Object apply(Map.Entry map$Entry0) {
        Object object0 = map$Entry0.getKey();
        Object object1 = map$Entry0.getValue();
        return this.b.transformEntry(object0, object1);
    }
}

