package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

public interface T5 extends X6 {
    @Override  // com.google.common.collect.X6
    Set cellSet();

    @Override  // com.google.common.collect.X6
    void clear();

    @Override  // com.google.common.collect.X6
    Map column(Object arg1);

    @Override  // com.google.common.collect.X6
    Set columnKeySet();

    @Override  // com.google.common.collect.X6
    Map columnMap();

    @Override  // com.google.common.collect.X6
    boolean contains(Object arg1, Object arg2);

    @Override  // com.google.common.collect.X6
    boolean containsColumn(Object arg1);

    @Override  // com.google.common.collect.X6
    boolean containsRow(Object arg1);

    @Override  // com.google.common.collect.X6
    boolean containsValue(Object arg1);

    @Override  // com.google.common.collect.X6
    Object get(Object arg1, Object arg2);

    @Override  // com.google.common.collect.X6
    boolean isEmpty();

    @Override  // com.google.common.collect.X6
    Object put(Object arg1, Object arg2, Object arg3);

    @Override  // com.google.common.collect.X6
    void putAll(X6 arg1);

    @Override  // com.google.common.collect.X6
    Object remove(Object arg1, Object arg2);

    @Override  // com.google.common.collect.X6
    Map row(Object arg1);

    @Override  // com.google.common.collect.X6
    default Set rowKeySet() {
        return this.rowKeySet();
    }

    SortedSet rowKeySet();

    @Override  // com.google.common.collect.X6
    default Map rowMap() {
        return this.rowMap();
    }

    SortedMap rowMap();

    @Override  // com.google.common.collect.X6
    int size();

    @Override  // com.google.common.collect.X6
    Collection values();
}

