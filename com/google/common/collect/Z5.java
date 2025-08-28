package com.google.common.collect;

import java.util.Map.Entry;

public final class z5 extends s1 {
    public final Map.Entry b;

    public z5(Map.Entry map$Entry0) {
        super();
        this.b = map$Entry0;
    }

    @Override  // com.google.common.collect.s1
    public final Map.Entry a() {
        return this.b;
    }

    @Override  // com.google.common.collect.w1
    public final Object delegate() {
        return this.b;
    }

    @Override  // com.google.common.collect.s1
    public Object setValue(Object object0) {
        return super.setValue(MutableClassToInstanceMap.cast(((Class)this.getKey()), object0));
    }
}

