package com.google.common.collect;

import com.google.common.base.E0;
import com.google.common.base.j0;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;

public class TreeBasedTable extends StandardRowSortedTable {
    static class Factory implements E0, Serializable {
        final Comparator comparator;
        private static final long serialVersionUID;

        public Factory(Comparator comparator0) {
            super();
            this.comparator = comparator0;
        }

        @Override  // com.google.common.base.E0
        public Object get() {
            return this.get();
        }

        public TreeMap get() {
            return new TreeMap(this.comparator);
        }
    }

    private final Comparator columnComparator;
    private static final long serialVersionUID;

    public TreeBasedTable(Comparator comparator0, Comparator comparator1) {
        super(new TreeMap(comparator0), new Factory(comparator1));
        this.columnComparator = comparator1;
    }

    @Override  // com.google.common.collect.StandardTable, com.google.common.collect.T5
    public Set cellSet() {
        return super.cellSet();
    }

    @Override  // com.google.common.collect.StandardTable, com.google.common.collect.T5
    public void clear() {
        super.clear();
    }

    @Override  // com.google.common.collect.StandardTable, com.google.common.collect.T5
    public Map column(Object object0) {
        return super.column(object0);
    }

    @Deprecated
    public Comparator columnComparator() {
        return this.columnComparator;
    }

    @Override  // com.google.common.collect.StandardTable, com.google.common.collect.T5
    public Set columnKeySet() {
        return super.columnKeySet();
    }

    @Override  // com.google.common.collect.StandardTable, com.google.common.collect.T5
    public Map columnMap() {
        return super.columnMap();
    }

    @Override  // com.google.common.collect.StandardTable, com.google.common.collect.T5
    public boolean contains(Object object0, Object object1) {
        return super.contains(object0, object1);
    }

    @Override  // com.google.common.collect.StandardTable, com.google.common.collect.T5
    public boolean containsColumn(Object object0) {
        return super.containsColumn(object0);
    }

    @Override  // com.google.common.collect.StandardTable, com.google.common.collect.T5
    public boolean containsRow(Object object0) {
        return super.containsRow(object0);
    }

    @Override  // com.google.common.collect.StandardTable, com.google.common.collect.T5
    public boolean containsValue(Object object0) {
        return super.containsValue(object0);
    }

    public static TreeBasedTable create() {
        return new TreeBasedTable(H5.natural(), H5.natural());
    }

    public static TreeBasedTable create(TreeBasedTable treeBasedTable0) {
        TreeBasedTable treeBasedTable1 = new TreeBasedTable(treeBasedTable0.rowComparator(), treeBasedTable0.columnComparator());
        treeBasedTable1.putAll(treeBasedTable0);
        return treeBasedTable1;
    }

    public static TreeBasedTable create(Comparator comparator0, Comparator comparator1) {
        j0.checkNotNull(comparator0);
        j0.checkNotNull(comparator1);
        return new TreeBasedTable(comparator0, comparator1);
    }

    @Override  // com.google.common.collect.StandardTable
    public Iterator createColumnKeyIterator() {
        Comparator comparator0 = this.columnComparator();
        return new k5(S2.mergeSorted(D2.transform(this.backingMap.values(), new k7()), comparator0), comparator0);  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // com.google.common.collect.V, com.google.common.collect.X6
    public boolean equals(Object object0) {
        return super.equals(object0);
    }

    @Override  // com.google.common.collect.StandardTable, com.google.common.collect.T5
    public Object get(Object object0, Object object1) {
        return super.get(object0, object1);
    }

    @Override  // com.google.common.collect.V, com.google.common.collect.X6
    public int hashCode() {
        return super.hashCode();
    }

    @Override  // com.google.common.collect.StandardTable, com.google.common.collect.T5
    public boolean isEmpty() {
        return super.isEmpty();
    }

    private static Iterator lambda$createColumnKeyIterator$0(Map map0) {
        return map0.keySet().iterator();
    }

    @Override  // com.google.common.collect.StandardTable, com.google.common.collect.T5
    public Object put(Object object0, Object object1, Object object2) {
        return super.put(object0, object1, object2);
    }

    @Override  // com.google.common.collect.T5, com.google.common.collect.V
    public void putAll(X6 x60) {
        super.putAll(x60);
    }

    @Override  // com.google.common.collect.StandardTable, com.google.common.collect.T5
    public Object remove(Object object0, Object object1) {
        return super.remove(object0, object1);
    }

    @Override  // com.google.common.collect.StandardTable, com.google.common.collect.T5
    public Map row(Object object0) {
        return this.row(object0);
    }

    public SortedMap row(Object object0) {
        return new l7(this, object0, null, null);
    }

    @Deprecated
    public Comparator rowComparator() {
        Comparator comparator0 = this.rowKeySet().comparator();
        Objects.requireNonNull(comparator0);
        return comparator0;
    }

    @Override  // com.google.common.collect.StandardRowSortedTable
    public Set rowKeySet() {
        return this.rowKeySet();
    }

    @Override  // com.google.common.collect.StandardRowSortedTable
    public SortedSet rowKeySet() {
        return super.rowKeySet();
    }

    @Override  // com.google.common.collect.StandardRowSortedTable
    public Map rowMap() {
        return this.rowMap();
    }

    @Override  // com.google.common.collect.StandardRowSortedTable
    public SortedMap rowMap() {
        return super.rowMap();
    }

    @Override  // com.google.common.collect.StandardTable, com.google.common.collect.T5
    public int size() {
        return super.size();
    }

    @Override  // com.google.common.collect.V
    public String toString() {
        return super.toString();
    }

    @Override  // com.google.common.collect.StandardTable, com.google.common.collect.T5
    public Collection values() {
        return super.values();
    }
}

