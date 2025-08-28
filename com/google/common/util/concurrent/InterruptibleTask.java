package com.google.common.util.concurrent;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.AbstractOwnableSynchronizer;
import java.util.concurrent.locks.LockSupport;

abstract class InterruptibleTask extends AtomicReference implements Runnable {
    static final class Blocker extends AbstractOwnableSynchronizer implements Runnable {
        private final InterruptibleTask task;

        private Blocker(InterruptibleTask interruptibleTask0) {
            super();
            this.task = interruptibleTask0;
        }

        public Blocker(InterruptibleTask interruptibleTask0, j1 j10) {
            this(interruptibleTask0);
        }

        public static void access$200(Blocker interruptibleTask$Blocker0, Thread thread0) {
            interruptibleTask$Blocker0.setOwner(thread0);
        }

        @Override
        public void run() {
        }

        private void setOwner(Thread thread0) {
            this.setExclusiveOwnerThread(thread0);
        }

        @Override
        public String toString() {
            return this.task.toString();
        }
    }

    private static final Runnable DONE = null;
    private static final int MAX_BUSY_WAIT_SPINS = 1000;
    private static final Runnable PARKED;

    static {
        InterruptibleTask.DONE = new k1();  // 初始化器: Ljava/lang/Object;-><init>()V
        InterruptibleTask.PARKED = new k1();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public InterruptibleTask() {
        super();
    }

    public abstract void afterRanInterruptiblyFailure(Throwable arg1);

    public abstract void afterRanInterruptiblySuccess(Object arg1);

    public final void interruptTask() {
        Runnable runnable0 = (Runnable)this.get();
        if(runnable0 instanceof Thread) {
            Blocker interruptibleTask$Blocker0 = new Blocker(this, null);
            Blocker.access$200(interruptibleTask$Blocker0, Thread.currentThread());
            if(this.compareAndSet(runnable0, interruptibleTask$Blocker0)) {
                try {
                    ((Thread)runnable0).interrupt();
                }
                catch(Throwable throwable0) {
                    if(((Runnable)this.getAndSet(InterruptibleTask.DONE)) == InterruptibleTask.PARKED) {
                        LockSupport.unpark(((Thread)runnable0));
                    }
                    throw throwable0;
                }
                if(((Runnable)this.getAndSet(InterruptibleTask.DONE)) == InterruptibleTask.PARKED) {
                    LockSupport.unpark(((Thread)runnable0));
                }
            }
        }
    }

    public abstract boolean isDone();

    @Override
    public final void run() {
        Thread thread0 = Thread.currentThread();
        Object object0 = null;
        if(!this.compareAndSet(null, thread0)) {
            return;
        }
        boolean z = this.isDone();
        if(!z) {
            try {
                object0 = this.runInterruptibly();
            }
            catch(Throwable throwable0) {
                if(!this.compareAndSet(thread0, InterruptibleTask.DONE)) {
                    this.waitForInterrupt(thread0);
                }
                this.afterRanInterruptiblyFailure(throwable0);
                return;
            }
        }
        if(!this.compareAndSet(thread0, InterruptibleTask.DONE)) {
            this.waitForInterrupt(thread0);
        }
        if(!z) {
            this.afterRanInterruptiblySuccess(object0);
        }
    }

    public abstract Object runInterruptibly();

    public abstract String toPendingString();

    @Override
    public final String toString() {
        Runnable runnable0 = (Runnable)this.get();
        if(runnable0 == InterruptibleTask.DONE) {
            return "running=[DONE], " + this.toPendingString();
        }
        if(runnable0 instanceof Blocker) {
            return "running=[INTERRUPTED], " + this.toPendingString();
        }
        return runnable0 instanceof Thread ? "running=[RUNNING ON " + ((Thread)runnable0).getName() + "]" + ", " + this.toPendingString() : "running=[NOT STARTED YET], " + this.toPendingString();
    }

    private void waitForInterrupt(Thread thread0) {
        Runnable runnable0 = (Runnable)this.get();
        Blocker interruptibleTask$Blocker0 = null;
        boolean z = false;
        int v = 0;
        while(runnable0 instanceof Blocker || runnable0 == InterruptibleTask.PARKED) {
            if(runnable0 instanceof Blocker) {
                interruptibleTask$Blocker0 = (Blocker)runnable0;
            }
            ++v;
            if(v <= 1000) {
                Thread.yield();
            }
            else if(runnable0 == InterruptibleTask.PARKED || this.compareAndSet(runnable0, InterruptibleTask.PARKED)) {
                z = Thread.interrupted() || z;
                LockSupport.park(interruptibleTask$Blocker0);
            }
            runnable0 = (Runnable)this.get();
        }
        if(z) {
            thread0.interrupt();
        }
    }
}

