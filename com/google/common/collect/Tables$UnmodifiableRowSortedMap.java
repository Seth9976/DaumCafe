package com.google.common.collect;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

final class Tables.UnmodifiableRowSortedMap extends Tables.UnmodifiableTable implements T5 {
    private static final long serialVersionUID;

    public Tables.UnmodifiableRowSortedMap(T5 t50) {
        super(t50);
    }

    public T5 delegate() {
        return (T5)super.delegate();
    }

    @Override  // com.google.common.collect.Tables$UnmodifiableTable
    public X6 delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.Tables$UnmodifiableTable
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.Tables$UnmodifiableTable, com.google.common.collect.T5
    public Set rowKeySet() {
        return this.rowKeySet();
    }

    @Override  // com.google.common.collect.T5
    public SortedSet rowKeySet() {
        return Collections.unmodifiableSortedSet(this.delegate().rowKeySet());
    }

    @Override  // com.google.common.collect.Tables$UnmodifiableTable, com.google.common.collect.T5
    public Map rowMap() {
        return this.rowMap();
    }

    @Override  // com.google.common.collect.T5
    public SortedMap rowMap() {
        return Collections.unmodifiableSortedMap(T4.transformValues(this.delegate().rowMap(), g7.a));
    }
}

