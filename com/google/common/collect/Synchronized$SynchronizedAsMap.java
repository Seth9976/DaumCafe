package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

class Synchronized.SynchronizedAsMap extends Synchronized.SynchronizedMap {
    transient Set asMapEntrySet;
    transient Collection asMapValues;
    private static final long serialVersionUID;

    public Synchronized.SynchronizedAsMap(Map map0, Object object0) {
        super(map0, object0);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedMap
    public boolean containsValue(Object object0) {
        return this.values().contains(object0);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedMap
    public Set entrySet() {
        Object object0 = this.mutex;
        __monitor_enter(object0);
        try {
            if(this.asMapEntrySet == null) {
                this.asMapEntrySet = new Synchronized.SynchronizedAsMapEntries(this.delegate().entrySet(), this.mutex);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return this.asMapEntrySet;
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedMap
    public Object get(Object object0) {
        return this.get(object0);
    }

    public Collection get(Object object0) {
        Collection collection1;
        Object object1 = this.mutex;
        __monitor_enter(object1);
        try {
            Collection collection0 = (Collection)super.get(object0);
            collection1 = collection0 == null ? null : V6.c(this.mutex, collection0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object1);
            throw throwable0;
        }
        __monitor_exit(object1);
        return collection1;
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedMap
    public Collection values() {
        Object object0 = this.mutex;
        __monitor_enter(object0);
        try {
            if(this.asMapValues == null) {
                this.asMapValues = new Synchronized.SynchronizedAsMapValues(this.delegate().values(), this.mutex);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return this.asMapValues;
    }
}

