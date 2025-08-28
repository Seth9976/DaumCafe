package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

public final class e1 extends c1 implements h1 {
    @Override  // com.google.common.collect.c1
    public final Collection createEntries() {
        return new d1(this);  // 初始化器: Lcom/google/common/collect/b1;-><init>(Lcom/google/common/collect/c1;)V
    }

    @Override  // com.google.common.collect.h1, com.google.common.collect.H, com.google.common.collect.f1
    public Collection entries() {
        return this.entries();
    }

    @Override  // com.google.common.collect.h1
    public Set entries() {
        return (Set)super.entries();
    }

    @Override  // com.google.common.collect.c1, com.google.common.collect.h1
    public Collection get(Object object0) {
        return this.get(object0);
    }

    @Override  // com.google.common.collect.h1
    public Set get(Object object0) {
        return (Set)super.get(object0);
    }

    @Override  // com.google.common.collect.c1, com.google.common.collect.h1
    public Collection removeAll(Object object0) {
        return this.removeAll(object0);
    }

    @Override  // com.google.common.collect.h1
    public Set removeAll(Object object0) {
        return (Set)super.removeAll(object0);
    }

    @Override  // com.google.common.collect.h1, com.google.common.collect.H, com.google.common.collect.f1
    public Collection replaceValues(Object object0, Iterable iterable0) {
        return this.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.h1
    public Set replaceValues(Object object0, Iterable iterable0) {
        return (Set)super.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.c1, com.google.common.collect.h1
    public U4 unfiltered() {
        return this.unfiltered();
    }

    @Override  // com.google.common.collect.h1
    public U5 unfiltered() {
        return (U5)this.b;
    }
}

