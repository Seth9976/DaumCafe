package com.google.common.collect;

import com.google.common.base.j0;
import com.google.common.math.d;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.RandomAccess;

class Lists.OnePlusArrayList extends AbstractList implements Serializable, RandomAccess {
    final Object first;
    final Object[] rest;
    private static final long serialVersionUID;

    public Lists.OnePlusArrayList(Object object0, Object[] arr_object) {
        super();
        this.first = object0;
        this.rest = (Object[])j0.checkNotNull(arr_object);
    }

    @Override
    public Object get(int v) {
        j0.checkElementIndex(v, this.size());
        return v == 0 ? this.first : this.rest[v - 1];
    }

    @Override
    public int size() {
        return d.saturatedAdd(this.rest.length, 1);
    }
}

