package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.Set;

class Multimaps.UnmodifiableSetMultimap extends Multimaps.UnmodifiableMultimap implements U5 {
    private static final long serialVersionUID;

    public Multimaps.UnmodifiableSetMultimap(U5 u50) {
        super(u50);
    }

    @Override  // com.google.common.collect.Multimaps$UnmodifiableMultimap
    public U4 delegate() {
        return this.delegate();
    }

    public U5 delegate() {
        return (U5)super.delegate();
    }

    @Override  // com.google.common.collect.Multimaps$UnmodifiableMultimap
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.Multimaps$UnmodifiableMultimap, com.google.common.collect.U5
    public Collection entries() {
        return this.entries();
    }

    @Override  // com.google.common.collect.U5
    public Set entries() {
        return new P4(Collections.unmodifiableSet(this.delegate().entries()));  // 初始化器: Lcom/google/common/collect/O4;-><init>(Ljava/util/Collection;)V
    }

    @Override  // com.google.common.collect.Multimaps$UnmodifiableMultimap, com.google.common.collect.U5
    public Collection get(Object object0) {
        return this.get(object0);
    }

    @Override  // com.google.common.collect.U5
    public Set get(Object object0) {
        return Collections.unmodifiableSet(this.delegate().get(object0));
    }

    @Override  // com.google.common.collect.Multimaps$UnmodifiableMultimap, com.google.common.collect.U5
    public Collection removeAll(Object object0) {
        return this.removeAll(object0);
    }

    @Override  // com.google.common.collect.U5
    public Set removeAll(Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.Multimaps$UnmodifiableMultimap, com.google.common.collect.U5
    public Collection replaceValues(Object object0, Iterable iterable0) {
        return this.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.U5
    public Set replaceValues(Object object0, Iterable iterable0) {
        throw new UnsupportedOperationException();
    }
}

