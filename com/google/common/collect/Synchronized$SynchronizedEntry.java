package com.google.common.collect;

import java.util.Map.Entry;

class Synchronized.SynchronizedEntry extends Synchronized.SynchronizedObject implements Map.Entry {
    private static final long serialVersionUID;

    public Synchronized.SynchronizedEntry(Map.Entry map$Entry0, Object object0) {
        super(map$Entry0, object0);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedObject
    public Object delegate() {
        return this.delegate();
    }

    public Map.Entry delegate() {
        return (Map.Entry)super.delegate();
    }

    @Override
    public boolean equals(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().equals(object0);
    }

    @Override
    public Object getKey() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().getKey();
    }

    @Override
    public Object getValue() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().getValue();
    }

    @Override
    public int hashCode() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().hashCode();
    }

    @Override
    public Object setValue(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().setValue(object0);
    }
}

