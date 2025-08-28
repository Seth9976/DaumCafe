package com.google.common.cache;

import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;

public interface c {
    ConcurrentMap asMap();

    void cleanUp();

    Object get(Object arg1, Callable arg2);

    ImmutableMap getAllPresent(Iterable arg1);

    Object getIfPresent(Object arg1);

    void invalidate(Object arg1);

    void invalidateAll();

    void invalidateAll(Iterable arg1);

    void put(Object arg1, Object arg2);

    void putAll(Map arg1);

    long size();

    w stats();
}

