package com.google.common.cache;

import java.lang.ref.ReferenceQueue;

public interface X {
    X copyFor(ReferenceQueue arg1, Object arg2, p0 arg3);

    Object get();

    p0 getEntry();

    int getWeight();

    boolean isActive();

    boolean isLoading();

    void notifyNewValue(Object arg1);

    Object waitForValue();
}

