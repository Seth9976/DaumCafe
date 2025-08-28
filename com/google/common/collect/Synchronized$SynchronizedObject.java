package com.google.common.collect;

import com.google.common.base.j0;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Synchronized.SynchronizedObject implements Serializable {
    final Object delegate;
    final Object mutex;
    private static final long serialVersionUID;

    public Synchronized.SynchronizedObject(Object object0, Object object1) {
        super();
        this.delegate = j0.checkNotNull(object0);
        if(object1 == null) {
            object1 = this;
        }
        this.mutex = object1;
    }

    public Object delegate() {
        return this.delegate;
    }

    @Override
    public String toString() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate.toString();
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) {
        Object object0 = this.mutex;
        __monitor_enter(object0);
        try {
            objectOutputStream0.defaultWriteObject();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }
}

