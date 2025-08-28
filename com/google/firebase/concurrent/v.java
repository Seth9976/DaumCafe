package com.google.firebase.concurrent;

import java.util.ArrayDeque;
import java.util.logging.Level;

public final class v implements Runnable {
    public Runnable b;
    public final w c;

    public v(w w0) {
        super();
        this.c = w0;
    }

    public final void a() {
        ArrayDeque arrayDeque0;
        boolean z = false;
        boolean z1 = false;
        while(true) {
            try {
                arrayDeque0 = this.c.c;
                __monitor_enter(arrayDeque0);
            }
            catch(Throwable throwable0) {
                break;
            }
            try {
                if(!z) {
                    w w0 = this.c;
                    SequentialExecutor.WorkerRunningState sequentialExecutor$WorkerRunningState0 = SequentialExecutor.WorkerRunningState.RUNNING;
                    if(w0.d != sequentialExecutor$WorkerRunningState0) {
                        ++w0.e;
                        w0.d = sequentialExecutor$WorkerRunningState0;
                        z = true;
                        goto label_16;
                    }
                    goto label_12;
                }
                goto label_16;
            }
            catch(Throwable throwable1) {
                goto label_22;
            }
            try {
            label_12:
                __monitor_exit(arrayDeque0);
                if(z1) {
                    goto label_14;
                }
                return;
            }
            catch(Throwable throwable0) {
                break;
            }
        label_14:
            Thread.currentThread().interrupt();
            return;
            try {
            label_16:
                Runnable runnable0 = (Runnable)this.c.c.poll();
                this.b = runnable0;
                if(runnable0 == null) {
                    this.c.d = SequentialExecutor.WorkerRunningState.IDLE;
                    goto label_24;
                }
                goto label_28;
            }
            catch(Throwable throwable1) {
                try {
                label_22:
                    __monitor_exit(arrayDeque0);
                    throw throwable1;
                label_24:
                    __monitor_exit(arrayDeque0);
                    if(z1) {
                        goto label_26;
                    }
                    return;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
        label_26:
            Thread.currentThread().interrupt();
            return;
            try {
            label_28:
                __monitor_exit(arrayDeque0);
                z1 |= Thread.interrupted();
            }
            catch(Throwable throwable0) {
                break;
            }
            try {
                try {
                    this.b.run();
                }
                catch(RuntimeException runtimeException0) {
                    w.g.log(Level.SEVERE, "Exception while executing runnable " + this.b, runtimeException0);
                }
                this.b = null;
            }
            catch(Throwable throwable2) {
                try {
                    this.b = null;
                    throw throwable2;
                }
                catch(Throwable throwable0) {
                }
                break;
            }
        }
        if(z1) {
            Thread.currentThread().interrupt();
        }
        throw throwable0;
    }

    @Override
    public void run() {
        try {
            this.a();
        }
        catch(Error error0) {
            __monitor_enter(this.c.c);
            this.c.d = SequentialExecutor.WorkerRunningState.IDLE;
            __monitor_exit(this.c.c);
            throw error0;
        }
    }

    @Override
    public String toString() {
        return this.b == null ? "SequentialExecutorWorker{state=" + this.c.d + "}" : "SequentialExecutorWorker{running=" + this.b + "}";
    }
}

