package com.google.common.collect;

import java.util.ConcurrentModificationException;

public final class r7 {
    public Object a;

    public void checkAndSet(Object object0, Object object1) {
        if(this.a != object0) {
            throw new ConcurrentModificationException();
        }
        this.a = object1;
    }

    public Object get() {
        return this.a;
    }
}

