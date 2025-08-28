package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

class Synchronized.SynchronizedBiMap extends Synchronized.SynchronizedMap implements f0, Serializable {
    private transient f0 inverse;
    private static final long serialVersionUID;
    private transient Set valueSet;

    private Synchronized.SynchronizedBiMap(f0 f00, Object object0, f0 f01) {
        super(f00, object0);
        this.inverse = f01;
    }

    public Synchronized.SynchronizedBiMap(f0 f00, Object object0, f0 f01, Q6 q60) {
        this(f00, object0, f01);
    }

    public f0 delegate() {
        return (f0)super.delegate();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedMap
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedMap
    public Map delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.f0
    public Object forcePut(Object object0, Object object1) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().forcePut(object0, object1);
    }

    @Override  // com.google.common.collect.f0
    public f0 inverse() {
        Object object0 = this.mutex;
        __monitor_enter(object0);
        try {
            if(this.inverse == null) {
                this.inverse = new Synchronized.SynchronizedBiMap(this.delegate().inverse(), this.mutex, this);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return this.inverse;
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedMap, com.google.common.collect.f0
    public Collection values() {
        return this.values();
    }

    @Override  // com.google.common.collect.f0
    public Set values() {
        Object object0 = this.mutex;
        __monitor_enter(object0);
        try {
            if(this.valueSet == null) {
                this.valueSet = new Synchronized.SynchronizedSet(this.delegate().values(), this.mutex);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return this.valueSet;
    }
}

