package com.google.common.collect;

import java.io.Serializable;

class ImmutableEntry extends D implements Serializable {
    final Object key;
    private static final long serialVersionUID;
    final Object value;

    public ImmutableEntry(Object object0, Object object1) {
        super();
        this.key = object0;
        this.value = object1;
    }

    @Override  // com.google.common.collect.D
    public final Object getKey() {
        return this.key;
    }

    @Override  // com.google.common.collect.D
    public final Object getValue() {
        return this.value;
    }

    @Override  // com.google.common.collect.D
    public final Object setValue(Object object0) {
        throw new UnsupportedOperationException();
    }
}

