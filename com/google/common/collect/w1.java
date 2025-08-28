package com.google.common.collect;

import java.util.Map.Entry;

public final class W1 extends D {
    public final Map.Entry b;

    public W1(Map.Entry map$Entry0) {
        this.b = map$Entry0;
        super();
    }

    @Override  // com.google.common.collect.D
    public Object getKey() {
        return this.b.getKey();
    }

    public ImmutableSet getValue() {
        return ImmutableSet.of(this.b.getValue());
    }

    @Override  // com.google.common.collect.D
    public Object getValue() {
        return this.getValue();
    }
}

