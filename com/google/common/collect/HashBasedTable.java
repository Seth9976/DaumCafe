package com.google.common.collect;

import com.google.common.base.E0;
import java.io.Serializable;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class HashBasedTable extends StandardTable {
    static class Factory implements E0, Serializable {
        final int expectedSize;
        private static final long serialVersionUID;

        public Factory(int v) {
            super();
            this.expectedSize = v;
        }

        @Override  // com.google.common.base.E0
        public Object get() {
            return this.get();
        }

        public Map get() {
            return T4.newLinkedHashMapWithExpectedSize(this.expectedSize);
        }
    }

    private static final long serialVersionUID;

    public HashBasedTable(Map map0, Factory hashBasedTable$Factory0) {
        super(map0, hashBasedTable$Factory0);
    }

    @Override  // com.google.common.collect.StandardTable
    public Set cellSet() {
        return super.cellSet();
    }

    @Override  // com.google.common.collect.StandardTable
    public void clear() {
        super.clear();
    }

    @Override  // com.google.common.collect.StandardTable
    public Map column(Object object0) {
        return super.column(object0);
    }

    @Override  // com.google.common.collect.StandardTable
    public Set columnKeySet() {
        return super.columnKeySet();
    }

    @Override  // com.google.common.collect.StandardTable
    public Map columnMap() {
        return super.columnMap();
    }

    @Override  // com.google.common.collect.StandardTable
    public boolean contains(Object object0, Object object1) {
        return super.contains(object0, object1);
    }

    @Override  // com.google.common.collect.StandardTable
    public boolean containsColumn(Object object0) {
        return super.containsColumn(object0);
    }

    @Override  // com.google.common.collect.StandardTable
    public boolean containsRow(Object object0) {
        return super.containsRow(object0);
    }

    @Override  // com.google.common.collect.StandardTable
    public boolean containsValue(Object object0) {
        return super.containsValue(object0);
    }

    public static HashBasedTable create() {
        return new HashBasedTable(new LinkedHashMap(), new Factory(0));
    }

    public static HashBasedTable create(int v, int v1) {
        V6.f(v1, "expectedCellsPerRow");
        return new HashBasedTable(T4.newLinkedHashMapWithExpectedSize(v), new Factory(v1));
    }

    public static HashBasedTable create(X6 x60) {
        HashBasedTable hashBasedTable0 = HashBasedTable.create();
        hashBasedTable0.putAll(x60);
        return hashBasedTable0;
    }

    @Override  // com.google.common.collect.V
    public boolean equals(Object object0) {
        return super.equals(object0);
    }

    @Override  // com.google.common.collect.StandardTable
    public Object get(Object object0, Object object1) {
        return super.get(object0, object1);
    }

    @Override  // com.google.common.collect.V
    public int hashCode() {
        return super.hashCode();
    }

    @Override  // com.google.common.collect.StandardTable
    public boolean isEmpty() {
        return super.isEmpty();
    }

    @Override  // com.google.common.collect.StandardTable
    public Object put(Object object0, Object object1, Object object2) {
        return super.put(object0, object1, object2);
    }

    @Override  // com.google.common.collect.V
    public void putAll(X6 x60) {
        super.putAll(x60);
    }

    @Override  // com.google.common.collect.StandardTable
    public Object remove(Object object0, Object object1) {
        return super.remove(object0, object1);
    }

    @Override  // com.google.common.collect.StandardTable
    public Map row(Object object0) {
        return super.row(object0);
    }

    @Override  // com.google.common.collect.StandardTable
    public Set rowKeySet() {
        return super.rowKeySet();
    }

    @Override  // com.google.common.collect.StandardTable
    public Map rowMap() {
        return super.rowMap();
    }

    @Override  // com.google.common.collect.StandardTable
    public int size() {
        return super.size();
    }

    @Override  // com.google.common.collect.V
    public String toString() {
        return super.toString();
    }

    @Override  // com.google.common.collect.StandardTable
    public Collection values() {
        return super.values();
    }
}

