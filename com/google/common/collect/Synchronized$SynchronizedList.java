package com.google.common.collect;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

class Synchronized.SynchronizedList extends Synchronized.SynchronizedCollection implements List {
    private static final long serialVersionUID;

    public Synchronized.SynchronizedList(List list0, Object object0) {
        super(list0, object0, null);
    }

    @Override
    public void add(int v, Object object0) {
        Object object1 = this.mutex;
        __monitor_enter(object1);
        try {
            this.delegate().add(v, object0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object1);
            throw throwable0;
        }
        __monitor_exit(object1);
    }

    @Override
    public boolean addAll(int v, Collection collection0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().addAll(v, collection0);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedCollection
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedCollection
    public Collection delegate() {
        return this.delegate();
    }

    public List delegate() {
        return (List)super.delegate();
    }

    @Override
    public boolean equals(Object object0) {
        Object object1;
        if(object0 == this) {
            return true;
        }
        try {
            object1 = this.mutex;
            return this.delegate().equals(object0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object1);
            throw throwable0;
        }
    }

    @Override
    public Object get(int v) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().get(v);
    }

    @Override
    public int hashCode() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().hashCode();
    }

    @Override
    public int indexOf(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().indexOf(object0);
    }

    @Override
    public int lastIndexOf(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().lastIndexOf(object0);
    }

    @Override
    public ListIterator listIterator() {
        return this.delegate().listIterator();
    }

    @Override
    public ListIterator listIterator(int v) {
        return this.delegate().listIterator(v);
    }

    @Override
    public Object remove(int v) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().remove(v);
    }

    @Override
    public Object set(int v, Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().set(v, object0);
    }

    @Override
    public List subList(int v, int v1) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return V6.m(this.delegate().subList(v, v1), this.mutex);
    }
}

