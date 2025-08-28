package com.google.common.util.concurrent;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public interface o1 extends ExecutorService {
    @Override
    List invokeAll(Collection arg1);

    @Override
    List invokeAll(Collection arg1, long arg2, TimeUnit arg3);

    l1 submit(Runnable arg1);

    l1 submit(Runnable arg1, Object arg2);

    l1 submit(Callable arg1);

    @Override
    default Future submit(Runnable runnable0) {
        return ((s)this).submit(runnable0);
    }

    @Override
    default Future submit(Runnable runnable0, Object object0) {
        return ((s)this).submit(runnable0, object0);
    }

    @Override
    default Future submit(Callable callable0) {
        return ((s)this).submit(callable0);
    }
}

