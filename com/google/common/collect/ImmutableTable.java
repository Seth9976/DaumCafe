package com.google.common.collect;

import com.google.common.base.c0;
import com.google.common.base.j0;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public abstract class ImmutableTable extends V implements Serializable {
    static final class SerializedForm implements Serializable {
        private final int[] cellColumnIndices;
        private final int[] cellRowIndices;
        private final Object[] cellValues;
        private final Object[] columnKeys;
        private final Object[] rowKeys;
        private static final long serialVersionUID;

        private SerializedForm(Object[] arr_object, Object[] arr_object1, Object[] arr_object2, int[] arr_v, int[] arr_v1) {
            super();
            this.rowKeys = arr_object;
            this.columnKeys = arr_object1;
            this.cellValues = arr_object2;
            this.cellRowIndices = arr_v;
            this.cellColumnIndices = arr_v1;
        }

        public static SerializedForm create(ImmutableTable immutableTable0, int[] arr_v, int[] arr_v1) {
            return new SerializedForm(immutableTable0.rowKeySet().toArray(), immutableTable0.columnKeySet().toArray(), immutableTable0.values().toArray(), arr_v, arr_v1);
        }

        public Object readResolve() {
            Object[] arr_object = this.cellValues;
            if(arr_object.length == 0) {
                return ImmutableTable.of();
            }
            if(arr_object.length == 1) {
                return ImmutableTable.of(this.rowKeys[0], this.columnKeys[0], arr_object[0]);
            }
            R1 r10 = new R1(arr_object.length);  // 初始化器: Lcom/google/common/collect/N1;-><init>(I)V
            for(int v = 0; true; ++v) {
                Object[] arr_object1 = this.cellValues;
                if(v >= arr_object1.length) {
                    break;
                }
                r10.add(ImmutableTable.cellOf(this.rowKeys[this.cellRowIndices[v]], this.columnKeys[this.cellColumnIndices[v]], arr_object1[v]));
            }
            return RegularImmutableTable.forOrderedComponents(r10.build(), ImmutableSet.copyOf(this.rowKeys), ImmutableSet.copyOf(this.columnKeys));
        }
    }

    public ImmutableTable() {
        super();
    }

    public static q2 builder() {
        return new q2();
    }

    public final x7 cellIterator() {
        throw new AssertionError("should never be called");
    }

    @Override  // com.google.common.collect.V
    public Iterator cellIterator() {
        return this.cellIterator();
    }

    public static W6 cellOf(Object object0, Object object1, Object object2) {
        return g7.immutableCell(j0.checkNotNull(object0, "rowKey"), j0.checkNotNull(object1, "columnKey"), j0.checkNotNull(object2, "value"));
    }

    public ImmutableSet cellSet() {
        return (ImmutableSet)super.cellSet();
    }

    @Override  // com.google.common.collect.V
    public Set cellSet() {
        return this.cellSet();
    }

    @Override  // com.google.common.collect.V
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    public ImmutableMap column(Object object0) {
        j0.checkNotNull(object0, "columnKey");
        return (ImmutableMap)c0.firstNonNull(((ImmutableMap)this.columnMap().get(object0)), ImmutableMap.of());
    }

    @Override  // com.google.common.collect.V
    public Map column(Object object0) {
        return this.column(object0);
    }

    public ImmutableSet columnKeySet() {
        return this.columnMap().keySet();
    }

    @Override  // com.google.common.collect.V
    public Set columnKeySet() {
        return this.columnKeySet();
    }

    public abstract ImmutableMap columnMap();

    @Override  // com.google.common.collect.V
    public Map columnMap() {
        return this.columnMap();
    }

    @Override  // com.google.common.collect.V
    public boolean contains(Object object0, Object object1) {
        return this.get(object0, object1) != null;
    }

    @Override  // com.google.common.collect.V
    public boolean containsColumn(Object object0) {
        return super.containsColumn(object0);
    }

    @Override  // com.google.common.collect.V
    public boolean containsRow(Object object0) {
        return super.containsRow(object0);
    }

    @Override  // com.google.common.collect.V
    public boolean containsValue(Object object0) {
        return this.values().contains(object0);
    }

    // 去混淆评级： 低(20)
    public static ImmutableTable copyOf(X6 x60) {
        return x60 instanceof ImmutableTable ? ((ImmutableTable)x60) : ImmutableTable.copyOf(x60.cellSet());
    }

    public static ImmutableTable copyOf(Iterable iterable0) {
        q2 q20 = ImmutableTable.builder();
        for(Object object0: iterable0) {
            q20.put(((W6)object0));
        }
        return q20.build();
    }

    public abstract ImmutableSet createCellSet();

    @Override  // com.google.common.collect.V
    public Set createCellSet() {
        return this.createCellSet();
    }

    public abstract SerializedForm createSerializedForm();

    public abstract ImmutableCollection createValues();

    @Override  // com.google.common.collect.V
    public Collection createValues() {
        return this.createValues();
    }

    @Override  // com.google.common.collect.V
    public boolean equals(Object object0) {
        return super.equals(object0);
    }

    @Override  // com.google.common.collect.V
    public Object get(Object object0, Object object1) {
        return super.get(object0, object1);
    }

    @Override  // com.google.common.collect.V
    public int hashCode() {
        return super.hashCode();
    }

    @Override  // com.google.common.collect.V
    public boolean isEmpty() {
        return super.isEmpty();
    }

    public static ImmutableTable of() {
        return SparseImmutableTable.EMPTY;
    }

    public static ImmutableTable of(Object object0, Object object1, Object object2) {
        return new SingletonImmutableTable(object0, object1, object2);
    }

    @Override  // com.google.common.collect.V
    @Deprecated
    public final Object put(Object object0, Object object1, Object object2) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.V
    @Deprecated
    public final void putAll(X6 x60) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.V
    @Deprecated
    public final Object remove(Object object0, Object object1) {
        throw new UnsupportedOperationException();
    }

    public ImmutableMap row(Object object0) {
        j0.checkNotNull(object0, "rowKey");
        return (ImmutableMap)c0.firstNonNull(((ImmutableMap)this.rowMap().get(object0)), ImmutableMap.of());
    }

    @Override  // com.google.common.collect.V
    public Map row(Object object0) {
        return this.row(object0);
    }

    public ImmutableSet rowKeySet() {
        return this.rowMap().keySet();
    }

    @Override  // com.google.common.collect.V
    public Set rowKeySet() {
        return this.rowKeySet();
    }

    public abstract ImmutableMap rowMap();

    @Override  // com.google.common.collect.V
    public Map rowMap() {
        return this.rowMap();
    }

    @Override  // com.google.common.collect.V
    public abstract int size();

    @Override  // com.google.common.collect.V
    public String toString() {
        return super.toString();
    }

    public ImmutableCollection values() {
        return (ImmutableCollection)super.values();
    }

    @Override  // com.google.common.collect.V
    public Collection values() {
        return this.values();
    }

    @Override  // com.google.common.collect.V
    public final Iterator valuesIterator() {
        throw new AssertionError("should never be called");
    }

    public final Object writeReplace() {
        return this.createSerializedForm();
    }
}

