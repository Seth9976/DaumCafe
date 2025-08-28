package com.google.common.collect;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

public class x extends v implements List {
    public final AbstractMapBasedMultimap g;

    public x(AbstractMapBasedMultimap abstractMapBasedMultimap0, Object object0, List list0, v v0) {
        this.g = abstractMapBasedMultimap0;
        super(abstractMapBasedMultimap0, object0, list0, v0);
    }

    @Override
    public void add(int v, Object object0) {
        this.b();
        boolean z = this.c.isEmpty();
        ((List)this.c).add(v, object0);
        AbstractMapBasedMultimap.access$208(this.g);
        if(z) {
            this.a();
        }
    }

    @Override
    public boolean addAll(int v, Collection collection0) {
        if(collection0.isEmpty()) {
            return false;
        }
        int v1 = this.size();
        boolean z = ((List)this.c).addAll(v, collection0);
        if(z) {
            AbstractMapBasedMultimap.access$212(this.g, this.c.size() - v1);
            if(v1 == 0) {
                this.a();
            }
        }
        return z;
    }

    @Override
    public Object get(int v) {
        this.b();
        return ((List)this.c).get(v);
    }

    @Override
    public int indexOf(Object object0) {
        this.b();
        return ((List)this.c).indexOf(object0);
    }

    @Override
    public int lastIndexOf(Object object0) {
        this.b();
        return ((List)this.c).lastIndexOf(object0);
    }

    @Override
    public ListIterator listIterator() {
        this.b();
        return new w(this);
    }

    @Override
    public ListIterator listIterator(int v) {
        this.b();
        return new w(this, v);
    }

    @Override
    public Object remove(int v) {
        this.b();
        Object object0 = ((List)this.c).remove(v);
        AbstractMapBasedMultimap.access$210(this.g);
        this.e();
        return object0;
    }

    @Override
    public Object set(int v, Object object0) {
        this.b();
        return ((List)this.c).set(v, object0);
    }

    @Override
    public List subList(int v, int v1) {
        this.b();
        List list0 = ((List)this.c).subList(v, v1);
        v v2 = this.d;
        if(v2 == null) {
            v2 = this;
        }
        return this.g.wrapList(this.b, list0, v2);
    }
}

