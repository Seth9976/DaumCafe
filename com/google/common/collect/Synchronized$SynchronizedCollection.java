package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;

class Synchronized.SynchronizedCollection extends Synchronized.SynchronizedObject implements Collection {
    private static final long serialVersionUID;

    private Synchronized.SynchronizedCollection(Collection collection0, Object object0) {
        super(collection0, object0);
    }

    public Synchronized.SynchronizedCollection(Collection collection0, Object object0, Q6 q60) {
        this(collection0, object0);
    }

    @Override
    public boolean add(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().add(object0);
    }

    @Override
    public boolean addAll(Collection collection0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().addAll(collection0);
    }

    @Override
    public void clear() {
        Object object0 = this.mutex;
        __monitor_enter(object0);
        try {
            this.delegate().clear();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override
    public boolean contains(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().contains(object0);
    }

    @Override
    public boolean containsAll(Collection collection0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().containsAll(collection0);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedObject
    public Object delegate() {
        return this.delegate();
    }

    public Collection delegate() {
        return (Collection)super.delegate();
    }

    @Override
    public boolean isEmpty() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().isEmpty();
    }

    @Override
    public Iterator iterator() {
        return this.delegate().iterator();
    }

    @Override
    public boolean remove(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().remove(object0);
    }

    @Override
    public boolean removeAll(Collection collection0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().removeAll(collection0);
    }

    @Override
    public boolean retainAll(Collection collection0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().retainAll(collection0);
    }

    @Override
    public int size() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().size();
    }

    @Override
    public Object[] toArray() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().toArray();
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().toArray(arr_object);
    }
}

