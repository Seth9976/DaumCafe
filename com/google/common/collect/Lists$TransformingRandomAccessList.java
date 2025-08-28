package com.google.common.collect;

import com.google.common.base.Q;
import com.google.common.base.j0;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

class Lists.TransformingRandomAccessList extends AbstractList implements Serializable, RandomAccess {
    final List fromList;
    final Q function;
    private static final long serialVersionUID;

    public Lists.TransformingRandomAccessList(List list0, Q q0) {
        super();
        this.fromList = (List)j0.checkNotNull(list0);
        this.function = (Q)j0.checkNotNull(q0);
    }

    @Override
    public void clear() {
        this.fromList.clear();
    }

    @Override
    public Object get(int v) {
        Object object0 = this.fromList.get(v);
        return this.function.apply(object0);
    }

    @Override
    public boolean isEmpty() {
        return this.fromList.isEmpty();
    }

    @Override
    public Iterator iterator() {
        return this.listIterator();
    }

    @Override
    public ListIterator listIterator(int v) {
        return new o3(this, this.fromList.listIterator(v), 0);
    }

    @Override
    public Object remove(int v) {
        Object object0 = this.fromList.remove(v);
        return this.function.apply(object0);
    }

    @Override
    public int size() {
        return this.fromList.size();
    }
}

