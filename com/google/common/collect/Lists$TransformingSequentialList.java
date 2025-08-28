package com.google.common.collect;

import com.google.common.base.Q;
import com.google.common.base.j0;
import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.List;
import java.util.ListIterator;

class Lists.TransformingSequentialList extends AbstractSequentialList implements Serializable {
    final List fromList;
    final Q function;
    private static final long serialVersionUID;

    public Lists.TransformingSequentialList(List list0, Q q0) {
        super();
        this.fromList = (List)j0.checkNotNull(list0);
        this.function = (Q)j0.checkNotNull(q0);
    }

    @Override
    public void clear() {
        this.fromList.clear();
    }

    @Override
    public ListIterator listIterator(int v) {
        return new o3(this, this.fromList.listIterator(v), 1);
    }

    @Override
    public int size() {
        return this.fromList.size();
    }
}

