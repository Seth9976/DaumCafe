package com.google.common.collect;

import com.google.common.base.j0;
import com.google.common.math.d;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.RandomAccess;

class Lists.TwoPlusArrayList extends AbstractList implements Serializable, RandomAccess {
    final Object first;
    final Object[] rest;
    final Object second;
    private static final long serialVersionUID;

    public Lists.TwoPlusArrayList(Object object0, Object object1, Object[] arr_object) {
        super();
        this.first = object0;
        this.second = object1;
        this.rest = (Object[])j0.checkNotNull(arr_object);
    }

    @Override
    public Object get(int v) {
        switch(v) {
            case 0: {
                return this.first;
            }
            case 1: {
                return this.second;
            }
            default: {
                j0.checkElementIndex(v, this.size());
                return this.rest[v - 2];
            }
        }
    }

    @Override
    public int size() {
        return d.saturatedAdd(this.rest.length, 2);
    }
}

