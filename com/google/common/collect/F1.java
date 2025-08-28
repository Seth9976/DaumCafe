package com.google.common.collect;

import com.google.common.base.k0;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

public interface f1 extends U4 {
    @Override  // com.google.common.collect.U4
    Map asMap();

    @Override  // com.google.common.collect.U4
    void clear();

    @Override  // com.google.common.collect.U4
    boolean containsEntry(Object arg1, Object arg2);

    @Override  // com.google.common.collect.U4
    boolean containsKey(Object arg1);

    @Override  // com.google.common.collect.U4
    boolean containsValue(Object arg1);

    @Override  // com.google.common.collect.U4
    Collection entries();

    k0 entryPredicate();

    @Override  // com.google.common.collect.U4
    Collection get(Object arg1);

    @Override  // com.google.common.collect.U4
    boolean isEmpty();

    @Override  // com.google.common.collect.U4
    Set keySet();

    @Override  // com.google.common.collect.U4
    j5 keys();

    @Override  // com.google.common.collect.U4
    boolean put(Object arg1, Object arg2);

    @Override  // com.google.common.collect.U4
    boolean putAll(U4 arg1);

    @Override  // com.google.common.collect.U4
    boolean putAll(Object arg1, Iterable arg2);

    @Override  // com.google.common.collect.U4
    boolean remove(Object arg1, Object arg2);

    @Override  // com.google.common.collect.U4
    Collection removeAll(Object arg1);

    @Override  // com.google.common.collect.U4
    Collection replaceValues(Object arg1, Iterable arg2);

    @Override  // com.google.common.collect.U4
    int size();

    U4 unfiltered();

    @Override  // com.google.common.collect.U4
    Collection values();
}

