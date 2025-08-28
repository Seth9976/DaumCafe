package com.google.common.collect;

import java.util.Map.Entry;

public final class g4 extends D {
    public final Map.Entry b;

    public g4(Map.Entry map$Entry0) {
        this.b = map$Entry0;
        super();
    }

    @Override  // com.google.common.collect.D
    public Object getKey() {
        return this.b.getKey();
    }

    @Override  // com.google.common.collect.D
    public Object getValue() {
        return this.b.getValue();
    }
}

