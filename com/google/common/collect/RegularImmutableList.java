package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Objects;

class RegularImmutableList extends ImmutableList {
    static final ImmutableList EMPTY;
    final transient Object[] array;
    private final transient int size;

    static {
        RegularImmutableList.EMPTY = new RegularImmutableList(new Object[0], 0);
    }

    public RegularImmutableList(Object[] arr_object, int v) {
        super();
        this.array = arr_object;
        this.size = v;
    }

    @Override  // com.google.common.collect.ImmutableList
    public int copyIntoArray(Object[] arr_object, int v) {
        System.arraycopy(this.array, 0, arr_object, v, this.size);
        return v + this.size;
    }

    @Override
    public Object get(int v) {
        j0.checkElementIndex(v, this.size);
        Object object0 = this.array[v];
        Objects.requireNonNull(object0);
        return object0;
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public Object[] internalArray() {
        return this.array;
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public int internalArrayEnd() {
        return this.size;
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public int internalArrayStart() {
        return 0;
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return false;
    }

    @Override
    public int size() {
        return this.size;
    }
}

