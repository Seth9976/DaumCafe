package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

class Maps.UnmodifiableBiMap extends r1 implements f0, Serializable {
    final f0 delegate;
    f0 inverse;
    private static final long serialVersionUID;
    final Map unmodifiableMap;
    transient Set values;

    public Maps.UnmodifiableBiMap(f0 f00, f0 f01) {
        super();
        this.unmodifiableMap = Collections.unmodifiableMap(f00);
        this.delegate = f00;
        this.inverse = f01;
    }

    @Override  // com.google.common.collect.w1
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.r1
    public Map delegate() {
        return this.unmodifiableMap;
    }

    @Override  // com.google.common.collect.f0
    public Object forcePut(Object object0, Object object1) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.f0
    public f0 inverse() {
        f0 f00 = this.inverse;
        if(f00 == null) {
            f00 = new Maps.UnmodifiableBiMap(this.delegate.inverse(), this);
            this.inverse = f00;
        }
        return f00;
    }

    @Override  // com.google.common.collect.r1, com.google.common.collect.f0
    public Collection values() {
        return this.values();
    }

    @Override  // com.google.common.collect.f0
    public Set values() {
        Set set0 = this.values;
        if(set0 == null) {
            set0 = Collections.unmodifiableSet(this.delegate.values());
            this.values = set0;
        }
        return set0;
    }
}

