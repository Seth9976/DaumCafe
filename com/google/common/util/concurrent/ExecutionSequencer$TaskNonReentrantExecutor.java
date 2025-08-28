package com.google.common.util.concurrent;

import com.bumptech.glide.load.engine.o;
import com.google.common.base.j0;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

final class ExecutionSequencer.TaskNonReentrantExecutor extends AtomicReference implements Runnable, Executor {
    Executor delegate;
    L0 sequencer;
    Thread submitting;
    Runnable task;

    private ExecutionSequencer.TaskNonReentrantExecutor(Executor executor0, L0 l00) {
        super(ExecutionSequencer.RunningState.NOT_RUN);
        this.delegate = executor0;
        this.sequencer = l00;
    }

    public ExecutionSequencer.TaskNonReentrantExecutor(Executor executor0, L0 l00, J0 j00) {
        this(executor0, l00);
    }

    @Override
    public void execute(Runnable runnable0) {
        if(this.get() == ExecutionSequencer.RunningState.CANCELLED) {
            this.delegate = null;
            this.sequencer = null;
            return;
        }
        try {
            this.submitting = Thread.currentThread();
            L0 l00 = this.sequencer;
            Objects.requireNonNull(l00);
            o o0 = l00.b;
            if(((Thread)o0.a) == this.submitting) {
                this.sequencer = null;
                j0.checkState(((Runnable)o0.b) == null);
                o0.b = runnable0;
                Executor executor0 = this.delegate;
                Objects.requireNonNull(executor0);
                o0.c = executor0;
                this.delegate = null;
            }
            else {
                Executor executor1 = this.delegate;
                Objects.requireNonNull(executor1);
                this.delegate = null;
                this.task = runnable0;
                executor1.execute(this);
            }
        }
        catch(Throwable throwable0) {
            this.submitting = null;
            throw throwable0;
        }
        this.submitting = null;
    }

    @Override
    public void run() {
        Thread thread0 = Thread.currentThread();
        if(thread0 != this.submitting) {
            Runnable runnable0 = this.task;
            Objects.requireNonNull(runnable0);
            this.task = null;
            runnable0.run();
            return;
        }
        o o0 = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
        o0.a = thread0;
        L0 l00 = this.sequencer;
        Objects.requireNonNull(l00);
        l00.b = o0;
        this.sequencer = null;
        try {
            Runnable runnable1 = this.task;
            Objects.requireNonNull(runnable1);
            this.task = null;
            runnable1.run();
            Runnable runnable2;
            while((runnable2 = (Runnable)o0.b) != null) {
                Executor executor0 = (Executor)o0.c;
                if(executor0 == null) {
                    break;
                }
                o0.b = null;
                o0.c = null;
                executor0.execute(runnable2);
            }
            o0.a = null;
        }
        catch(Throwable throwable0) {
            o0.a = null;
            throw throwable0;
        }
    }

    private boolean trySetCancelled() {
        return this.compareAndSet(ExecutionSequencer.RunningState.NOT_RUN, ExecutionSequencer.RunningState.CANCELLED);
    }

    private boolean trySetStarted() {
        return this.compareAndSet(ExecutionSequencer.RunningState.NOT_RUN, ExecutionSequencer.RunningState.STARTED);
    }
}

