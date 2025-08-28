package com.google.common.collect;

import com.google.common.base.j0;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class n3 extends AbstractList {
    public final List b;

    public n3(List list0) {
        super();
        this.b = (List)j0.checkNotNull(list0);
    }

    @Override
    public void add(int v, Object object0) {
        int v1 = this.size();
        j0.checkPositionIndex(v, v1);
        this.b.add(v1 - v, object0);
    }

    @Override
    public void clear() {
        this.b.clear();
    }

    @Override
    public Object get(int v) {
        int v1 = this.size();
        j0.checkElementIndex(v, v1);
        return this.b.get(v1 - 1 - v);
    }

    @Override
    public Iterator iterator() {
        return this.listIterator();
    }

    @Override
    public ListIterator listIterator(int v) {
        int v1 = this.size();
        j0.checkPositionIndex(v, v1);
        return new m3(this, this.b.listIterator(v1 - v));
    }

    @Override
    public Object remove(int v) {
        int v1 = this.size();
        j0.checkElementIndex(v, v1);
        return this.b.remove(v1 - 1 - v);
    }

    @Override
    public final void removeRange(int v, int v1) {
        this.subList(v, v1).clear();
    }

    @Override
    public Object set(int v, Object object0) {
        int v1 = this.size();
        j0.checkElementIndex(v, v1);
        return this.b.set(v1 - 1 - v, object0);
    }

    @Override
    public int size() {
        return this.b.size();
    }

    @Override
    public List subList(int v, int v1) {
        j0.checkPositionIndexes(v, v1, this.size());
        int v2 = this.size();
        j0.checkPositionIndex(v1, v2);
        int v3 = this.size();
        j0.checkPositionIndex(v, v3);
        return p3.reverse(this.b.subList(v2 - v1, v3 - v));
    }
}

