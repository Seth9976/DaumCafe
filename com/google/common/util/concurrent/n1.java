package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;

public interface n1 extends l1, ScheduledFuture {
    @Override  // com.google.common.util.concurrent.l1
    void addListener(Runnable arg1, Executor arg2);
}

