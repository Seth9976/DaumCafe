package com.google.common.collect;

import java.util.Collection;
import java.util.List;

class Synchronized.SynchronizedListMultimap extends Synchronized.SynchronizedMultimap implements h3 {
    private static final long serialVersionUID;

    public Synchronized.SynchronizedListMultimap(h3 h30, Object object0) {
        super(h30, object0);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedMultimap
    public U4 delegate() {
        return this.delegate();
    }

    public h3 delegate() {
        return (h3)super.delegate();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedMultimap
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.h3
    public Collection get(Object object0) {
        return this.get(object0);
    }

    @Override  // com.google.common.collect.h3
    public List get(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return V6.m(this.delegate().get(object0), this.mutex);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.h3
    public Collection removeAll(Object object0) {
        return this.removeAll(object0);
    }

    @Override  // com.google.common.collect.h3
    public List removeAll(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().removeAll(object0);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.h3
    public Collection replaceValues(Object object0, Iterable iterable0) {
        return this.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.h3
    public List replaceValues(Object object0, Iterable iterable0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().replaceValues(object0, iterable0);
    }
}

