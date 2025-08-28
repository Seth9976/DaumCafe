package com.google.firebase.concurrent;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;
import u4.s;

public final class w implements Executor {
    public final Executor b;
    public final ArrayDeque c;
    public SequentialExecutor.WorkerRunningState d;
    public long e;
    public final v f;
    public static final Logger g;

    static {
        w.g = Logger.getLogger(w.class.getName());
    }

    public w(Executor executor0) {
        super();
        this.c = new ArrayDeque();
        this.d = SequentialExecutor.WorkerRunningState.IDLE;
        this.e = 0L;
        this.f = new v(this);
        this.b = (Executor)s.checkNotNull(executor0);
    }

    @Override
    public void execute(Runnable runnable0) {
        boolean z;
        SequentialExecutor.WorkerRunningState sequentialExecutor$WorkerRunningState1;
        s.checkNotNull(runnable0);
        ArrayDeque arrayDeque0 = this.c;
        __monitor_enter(arrayDeque0);
        try {
            SequentialExecutor.WorkerRunningState sequentialExecutor$WorkerRunningState0 = this.d;
            if(sequentialExecutor$WorkerRunningState0 != SequentialExecutor.WorkerRunningState.RUNNING) {
                sequentialExecutor$WorkerRunningState1 = SequentialExecutor.WorkerRunningState.QUEUED;
                if(sequentialExecutor$WorkerRunningState0 != sequentialExecutor$WorkerRunningState1) {
                    long v = this.e;
                    u u0 = new u(runnable0);
                    this.c.add(u0);
                    SequentialExecutor.WorkerRunningState sequentialExecutor$WorkerRunningState2 = SequentialExecutor.WorkerRunningState.QUEUING;
                    this.d = sequentialExecutor$WorkerRunningState2;
                    goto label_12;
                }
            }
            goto label_40;
        }
        catch(Throwable throwable0) {
            __monitor_exit(arrayDeque0);
            throw throwable0;
        }
    label_12:
        __monitor_exit(arrayDeque0);
        try {
            this.b.execute(this.f);
        }
        catch(RuntimeException | Error runtimeException0) {
            ArrayDeque arrayDeque1 = this.c;
            __monitor_enter(arrayDeque1);
            try {
                if(this.d != SequentialExecutor.WorkerRunningState.IDLE && this.d != SequentialExecutor.WorkerRunningState.QUEUING) {
                    z = false;
                }
                else if(this.c.removeLastOccurrence(u0)) {
                    z = true;
                }
                else {
                    z = false;
                }
                if(!(runtimeException0 instanceof RejectedExecutionException) || z) {
                    throw runtimeException0;
                }
            }
            catch(Throwable throwable1) {
                __monitor_exit(arrayDeque1);
                throw throwable1;
            }
            __monitor_exit(arrayDeque1);
            return;
        }
        if(this.d != sequentialExecutor$WorkerRunningState2) {
            return;
        }
        ArrayDeque arrayDeque2 = this.c;
        __monitor_enter(arrayDeque2);
        if(this.e == v && this.d == sequentialExecutor$WorkerRunningState2) {
            this.d = sequentialExecutor$WorkerRunningState1;
        }
        __monitor_exit(arrayDeque2);
        return;
        try {
        label_40:
            this.c.add(runnable0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(arrayDeque0);
            throw throwable0;
        }
        __monitor_exit(arrayDeque0);
    }

    @Override
    public String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.b + "}";
    }
}

