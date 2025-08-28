package com.google.common.collect;

import java.util.Map.Entry;

public final class a4 extends D {
    public final Map.Entry b;
    public final p4 c;

    public a4(Map.Entry map$Entry0, p4 p40) {
        this.b = map$Entry0;
        this.c = p40;
        super();
    }

    @Override  // com.google.common.collect.D
    public Object getKey() {
        return this.b.getKey();
    }

    @Override  // com.google.common.collect.D
    public Object getValue() {
        Object object0 = this.b.getKey();
        Object object1 = this.b.getValue();
        return this.c.transformEntry(object0, object1);
    }
}

