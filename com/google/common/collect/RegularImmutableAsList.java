package com.google.common.collect;

import java.util.ListIterator;

class RegularImmutableAsList extends ImmutableAsList {
    private final ImmutableCollection delegate;
    private final ImmutableList delegateList;

    public RegularImmutableAsList(ImmutableCollection immutableCollection0, ImmutableList immutableList0) {
        super();
        this.delegate = immutableCollection0;
        this.delegateList = immutableList0;
    }

    public RegularImmutableAsList(ImmutableCollection immutableCollection0, Object[] arr_object) {
        this(immutableCollection0, ImmutableList.asImmutableList(arr_object));
    }

    public RegularImmutableAsList(ImmutableCollection immutableCollection0, Object[] arr_object, int v) {
        this(immutableCollection0, ImmutableList.asImmutableList(arr_object, v));
    }

    @Override  // com.google.common.collect.ImmutableList
    public int copyIntoArray(Object[] arr_object, int v) {
        return this.delegateList.copyIntoArray(arr_object, v);
    }

    @Override  // com.google.common.collect.ImmutableAsList
    public ImmutableCollection delegateCollection() {
        return this.delegate;
    }

    public ImmutableList delegateList() {
        return this.delegateList;
    }

    @Override
    public Object get(int v) {
        return this.delegateList.get(v);
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public Object[] internalArray() {
        return this.delegateList.internalArray();
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public int internalArrayEnd() {
        return this.delegateList.internalArrayEnd();
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public int internalArrayStart() {
        return this.delegateList.internalArrayStart();
    }

    @Override  // com.google.common.collect.ImmutableList
    public y7 listIterator(int v) {
        return this.delegateList.listIterator(v);
    }

    @Override  // com.google.common.collect.ImmutableList
    public ListIterator listIterator(int v) {
        return this.listIterator(v);
    }
}

