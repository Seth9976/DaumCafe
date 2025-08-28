package com.google.common.collect;

import com.google.common.base.k0;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

public interface h1 extends U5, f1 {
    @Override  // com.google.common.collect.f1, com.google.common.collect.U5
    Map asMap();

    @Override  // com.google.common.collect.f1, com.google.common.collect.U5
    void clear();

    @Override  // com.google.common.collect.f1, com.google.common.collect.U5
    boolean containsEntry(Object arg1, Object arg2);

    @Override  // com.google.common.collect.f1, com.google.common.collect.U5
    boolean containsKey(Object arg1);

    @Override  // com.google.common.collect.f1, com.google.common.collect.U5
    boolean containsValue(Object arg1);

    @Override  // com.google.common.collect.f1, com.google.common.collect.U5
    default Collection entries() {
        return U5.super.entries();
    }

    @Override  // com.google.common.collect.U5
    Set entries();

    @Override  // com.google.common.collect.f1
    k0 entryPredicate();

    @Override  // com.google.common.collect.f1, com.google.common.collect.U5
    default Collection get(Object object0) {
        return U5.super.get(object0);
    }

    @Override  // com.google.common.collect.U5
    Set get(Object arg1);

    @Override  // com.google.common.collect.f1, com.google.common.collect.U5
    boolean isEmpty();

    @Override  // com.google.common.collect.f1, com.google.common.collect.U5
    Set keySet();

    @Override  // com.google.common.collect.f1, com.google.common.collect.U5
    j5 keys();

    @Override  // com.google.common.collect.f1, com.google.common.collect.U5
    boolean put(Object arg1, Object arg2);

    @Override  // com.google.common.collect.f1, com.google.common.collect.U5
    boolean putAll(U4 arg1);

    @Override  // com.google.common.collect.f1, com.google.common.collect.U5
    boolean putAll(Object arg1, Iterable arg2);

    @Override  // com.google.common.collect.f1, com.google.common.collect.U5
    boolean remove(Object arg1, Object arg2);

    @Override  // com.google.common.collect.f1, com.google.common.collect.U5
    default Collection removeAll(Object object0) {
        return U5.super.removeAll(object0);
    }

    @Override  // com.google.common.collect.U5
    Set removeAll(Object arg1);

    @Override  // com.google.common.collect.f1, com.google.common.collect.U5
    default Collection replaceValues(Object object0, Iterable iterable0) {
        return U5.super.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.U5
    Set replaceValues(Object arg1, Iterable arg2);

    @Override  // com.google.common.collect.f1, com.google.common.collect.U5
    int size();

    @Override  // com.google.common.collect.f1
    default U4 unfiltered() {
        return this.unfiltered();
    }

    U5 unfiltered();

    @Override  // com.google.common.collect.f1, com.google.common.collect.U5
    Collection values();
}

