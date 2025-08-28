package com.google.common.collect;

import com.google.common.base.j0;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public final class ArrayTable extends V implements Serializable {
    private final Object[][] array;
    private final ImmutableMap columnKeyToIndex;
    private final ImmutableList columnList;
    private transient c0 columnMap;
    private final ImmutableMap rowKeyToIndex;
    private final ImmutableList rowList;
    private transient d0 rowMap;
    private static final long serialVersionUID;

    private ArrayTable(ArrayTable arrayTable0) {
        super();
        this.rowList = arrayTable0.rowList;
        this.columnList = arrayTable0.columnList;
        this.rowKeyToIndex = arrayTable0.rowKeyToIndex;
        this.columnKeyToIndex = arrayTable0.columnKeyToIndex;
        int[] arr_v = new int[2];
        arr_v[1] = arrayTable0.columnList.size();
        arr_v[0] = arrayTable0.rowList.size();
        Object[][] arr2_object = (Object[][])Array.newInstance(Object.class, arr_v);
        this.array = arr2_object;
        for(int v = 0; v < this.rowList.size(); ++v) {
            Object[] arr_object = arrayTable0.array[v];
            System.arraycopy(arr_object, 0, arr2_object[v], 0, arr_object.length);
        }
    }

    private ArrayTable(X6 x60) {
        this(x60.rowKeySet(), x60.columnKeySet());
        this.putAll(x60);
    }

    private ArrayTable(Iterable iterable0, Iterable iterable1) {
        super();
        ImmutableList immutableList0 = ImmutableList.copyOf(iterable0);
        this.rowList = immutableList0;
        ImmutableList immutableList1 = ImmutableList.copyOf(iterable1);
        this.columnList = immutableList1;
        j0.checkArgument(immutableList0.isEmpty() == immutableList1.isEmpty());
        this.rowKeyToIndex = T4.e(immutableList0);
        this.columnKeyToIndex = T4.e(immutableList1);
        this.array = new Object[immutableList0.size()][immutableList1.size()];
        this.eraseAll();
    }

    public Object at(int v, int v1) {
        j0.checkElementIndex(v, this.rowList.size());
        j0.checkElementIndex(v1, this.columnList.size());
        return this.array[v][v1];
    }

    @Override  // com.google.common.collect.V
    public Iterator cellIterator() {
        return new W(this, this.size(), 0);
    }

    @Override  // com.google.common.collect.V
    public Set cellSet() {
        return super.cellSet();
    }

    @Override  // com.google.common.collect.V
    @Deprecated
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.V
    public Map column(Object object0) {
        j0.checkNotNull(object0);
        Integer integer0 = (Integer)this.columnKeyToIndex.get(object0);
        return integer0 == null ? Collections.emptyMap() : new b0(this, ((int)integer0), 0);
    }

    public ImmutableList columnKeyList() {
        return this.columnList;
    }

    public ImmutableSet columnKeySet() {
        return this.columnKeyToIndex.keySet();
    }

    @Override  // com.google.common.collect.V
    public Set columnKeySet() {
        return this.columnKeySet();
    }

    @Override  // com.google.common.collect.V
    public Map columnMap() {
        c0 c00 = this.columnMap;
        if(c00 == null) {
            c00 = new c0(this);
            this.columnMap = c00;
        }
        return c00;
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.collect.V
    public boolean contains(Object object0, Object object1) {
        return this.containsRow(object0) && this.containsColumn(object1);
    }

    @Override  // com.google.common.collect.V
    public boolean containsColumn(Object object0) {
        return this.columnKeyToIndex.containsKey(object0);
    }

    @Override  // com.google.common.collect.V
    public boolean containsRow(Object object0) {
        return this.rowKeyToIndex.containsKey(object0);
    }

    @Override  // com.google.common.collect.V
    public boolean containsValue(Object object0) {
        Object[][] arr2_object = this.array;
        for(int v = 0; v < arr2_object.length; ++v) {
            Object[] arr_object = arr2_object[v];
            for(int v1 = 0; v1 < arr_object.length; ++v1) {
                if(com.google.common.base.d0.equal(object0, arr_object[v1])) {
                    return true;
                }
            }
        }
        return false;
    }

    // 去混淆评级： 低(20)
    public static ArrayTable create(X6 x60) {
        return x60 instanceof ArrayTable ? new ArrayTable(((ArrayTable)x60)) : new ArrayTable(x60);
    }

    public static ArrayTable create(Iterable iterable0, Iterable iterable1) {
        return new ArrayTable(iterable0, iterable1);
    }

    @Override  // com.google.common.collect.V
    public boolean equals(Object object0) {
        return super.equals(object0);
    }

    public Object erase(Object object0, Object object1) {
        Integer integer0 = (Integer)this.rowKeyToIndex.get(object0);
        Integer integer1 = (Integer)this.columnKeyToIndex.get(object1);
        return integer0 == null || integer1 == null ? null : this.set(((int)integer0), ((int)integer1), null);
    }

    public void eraseAll() {
        Object[][] arr2_object = this.array;
        for(int v = 0; v < arr2_object.length; ++v) {
            Arrays.fill(arr2_object[v], null);
        }
    }

    @Override  // com.google.common.collect.V
    public Object get(Object object0, Object object1) {
        Integer integer0 = (Integer)this.rowKeyToIndex.get(object0);
        Integer integer1 = (Integer)this.columnKeyToIndex.get(object1);
        return integer0 == null || integer1 == null ? null : this.at(((int)integer0), ((int)integer1));
    }

    private W6 getCell(int v) {
        return new X(this, v);
    }

    private Object getValue(int v) {
        return this.at(v / this.columnList.size(), v % this.columnList.size());
    }

    @Override  // com.google.common.collect.V
    public int hashCode() {
        return super.hashCode();
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.collect.V
    public boolean isEmpty() {
        return this.rowList.isEmpty() || this.columnList.isEmpty();
    }

    @Override  // com.google.common.collect.V
    public Object put(Object object0, Object object1, Object object2) {
        j0.checkNotNull(object0);
        j0.checkNotNull(object1);
        Integer integer0 = (Integer)this.rowKeyToIndex.get(object0);
        boolean z = false;
        j0.checkArgument(integer0 != null, "Row %s not in %s", object0, this.rowList);
        Integer integer1 = (Integer)this.columnKeyToIndex.get(object1);
        if(integer1 != null) {
            z = true;
        }
        j0.checkArgument(z, "Column %s not in %s", object1, this.columnList);
        return this.set(((int)integer0), ((int)integer1), object2);
    }

    @Override  // com.google.common.collect.V
    public void putAll(X6 x60) {
        super.putAll(x60);
    }

    @Override  // com.google.common.collect.V
    @Deprecated
    public Object remove(Object object0, Object object1) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.V
    public Map row(Object object0) {
        j0.checkNotNull(object0);
        Integer integer0 = (Integer)this.rowKeyToIndex.get(object0);
        return integer0 == null ? Collections.emptyMap() : new b0(this, ((int)integer0), 1);
    }

    public ImmutableList rowKeyList() {
        return this.rowList;
    }

    public ImmutableSet rowKeySet() {
        return this.rowKeyToIndex.keySet();
    }

    @Override  // com.google.common.collect.V
    public Set rowKeySet() {
        return this.rowKeySet();
    }

    @Override  // com.google.common.collect.V
    public Map rowMap() {
        d0 d00 = this.rowMap;
        if(d00 == null) {
            d00 = new d0(this);
            this.rowMap = d00;
        }
        return d00;
    }

    public Object set(int v, int v1, Object object0) {
        j0.checkElementIndex(v, this.rowList.size());
        j0.checkElementIndex(v1, this.columnList.size());
        Object[] arr_object = this.array[v];
        Object object1 = arr_object[v1];
        arr_object[v1] = object0;
        return object1;
    }

    @Override  // com.google.common.collect.V
    public int size() {
        return this.columnList.size() * this.rowList.size();
    }

    public Object[][] toArray(Class class0) {
        Object[][] arr2_object = (Object[][])Array.newInstance(class0, new int[]{this.rowList.size(), this.columnList.size()});
        for(int v = 0; v < this.rowList.size(); ++v) {
            Object[] arr_object = this.array[v];
            System.arraycopy(arr_object, 0, arr2_object[v], 0, arr_object.length);
        }
        return arr2_object;
    }

    @Override  // com.google.common.collect.V
    public String toString() {
        return super.toString();
    }

    @Override  // com.google.common.collect.V
    public Collection values() {
        return super.values();
    }

    @Override  // com.google.common.collect.V
    public Iterator valuesIterator() {
        return new W(this, this.size(), 1);
    }
}

