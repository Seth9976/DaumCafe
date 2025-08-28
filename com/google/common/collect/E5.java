package com.google.common.collect;

import java.util.Collection;

public final class e5 implements p4 {
    public final f5 a;

    public e5(f5 f50) {
        super();
        this.a = f50;
    }

    @Override  // com.google.common.collect.p4
    public Object transformEntry(Object object0, Object object1) {
        return this.transformEntry(object0, ((Collection)object1));
    }

    public Collection transformEntry(Object object0, Collection collection0) {
        return this.a.a(object0, collection0);
    }
}

