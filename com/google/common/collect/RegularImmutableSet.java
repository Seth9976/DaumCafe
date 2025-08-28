package com.google.common.collect;

import java.util.Iterator;

final class RegularImmutableSet extends ImmutableSet {
    static final RegularImmutableSet EMPTY;
    private static final Object[] EMPTY_ARRAY;
    final transient Object[] elements;
    private final transient int hashCode;
    private final transient int mask;
    private final transient int size;
    final transient Object[] table;

    static {
        Object[] arr_object = new Object[0];
        RegularImmutableSet.EMPTY_ARRAY = arr_object;
        RegularImmutableSet.EMPTY = new RegularImmutableSet(arr_object, 0, arr_object, 0, 0);
    }

    public RegularImmutableSet(Object[] arr_object, int v, Object[] arr_object1, int v1, int v2) {
        super();
        this.elements = arr_object;
        this.hashCode = v;
        this.table = arr_object1;
        this.mask = v1;
        this.size = v2;
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean contains(Object object0) {
        Object[] arr_object = this.table;
        if(object0 != null && arr_object.length != 0) {
            for(int v = V6.u(object0); true; v = v1 + 1) {
                int v1 = v & this.mask;
                Object object1 = arr_object[v1];
                if(object1 == null) {
                    return false;
                }
                if(object1.equals(object0)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public int copyIntoArray(Object[] arr_object, int v) {
        System.arraycopy(this.elements, 0, arr_object, v, this.size);
        return v + this.size;
    }

    @Override  // com.google.common.collect.ImmutableSet
    public ImmutableList createAsList() {
        return ImmutableList.asImmutableList(this.elements, this.size);
    }

    @Override  // com.google.common.collect.ImmutableSet
    public int hashCode() {
        return this.hashCode;
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public Object[] internalArray() {
        return this.elements;
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public int internalArrayEnd() {
        return this.size;
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public int internalArrayStart() {
        return 0;
    }

    @Override  // com.google.common.collect.ImmutableSet
    public boolean isHashCodeFast() {
        return true;
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return false;
    }

    @Override  // com.google.common.collect.ImmutableSet
    public x7 iterator() {
        return this.asList().iterator();
    }

    @Override  // com.google.common.collect.ImmutableSet
    public Iterator iterator() {
        return this.iterator();
    }

    @Override
    public int size() {
        return this.size;
    }
}

