package io.reactivex.internal.schedulers;

import B7.a;
import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicInteger;

final class ExecutorScheduler.ExecutorWorker.InterruptibleRunnable extends AtomicInteger implements b, Runnable {
    static final int FINISHED = 2;
    static final int INTERRUPTED = 4;
    static final int INTERRUPTING = 3;
    static final int READY = 0;
    static final int RUNNING = 1;
    final Runnable run;
    private static final long serialVersionUID = 0xCDFE056CB41E6354L;
    final a tasks;
    volatile Thread thread;

    public ExecutorScheduler.ExecutorWorker.InterruptibleRunnable(Runnable runnable0, a a0) {
        super();
        this.run = runnable0;
        this.tasks = a0;
    }

    public void cleanup() {
        a a0 = this.tasks;
        if(a0 != null) {
            a0.delete(this);
        }
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
    alab1:
        while(true) {
            do {
                int v = this.get();
                if(v >= 2) {
                    break alab1;
                }
                if(v != 0) {
                    goto label_6;
                }
            }
            while(!this.compareAndSet(0, 4));
            this.cleanup();
            return;
        label_6:
            if(this.compareAndSet(1, 3)) {
                Thread thread0 = this.thread;
                if(thread0 != null) {
                    thread0.interrupt();
                    this.thread = null;
                }
                this.set(4);
                this.cleanup();
                return;
            }
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get() >= 2;
    }

    @Override
    public void run() {
        if(this.get() == 0) {
            this.thread = Thread.currentThread();
            if(this.compareAndSet(0, 1)) {
                try {
                    this.run.run();
                }
                catch(Throwable throwable0) {
                    this.thread = null;
                    if(this.compareAndSet(1, 2)) {
                        this.cleanup();
                    }
                    else {
                        while(this.get() == 3) {
                            Thread.yield();
                        }
                        Thread.interrupted();
                    }
                    throw throwable0;
                }
                this.thread = null;
                if(this.compareAndSet(1, 2)) {
                    this.cleanup();
                    return;
                }
                while(this.get() == 3) {
                    Thread.yield();
                }
                Thread.interrupted();
                return;
            }
            this.thread = null;
        }
    }
}

