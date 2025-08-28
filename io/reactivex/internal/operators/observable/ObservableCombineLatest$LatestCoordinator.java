package io.reactivex.internal.operators.observable;

import A7.o;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import v7.F;
import v7.H;

final class ObservableCombineLatest.LatestCoordinator extends AtomicInteger implements b {
    int active;
    volatile boolean cancelled;
    final o combiner;
    int complete;
    final boolean delayError;
    volatile boolean done;
    final H downstream;
    final AtomicThrowable errors;
    Object[] latest;
    final ObservableCombineLatest.CombinerObserver[] observers;
    final io.reactivex.internal.queue.b queue;
    private static final long serialVersionUID = 0x76E7117251786DB1L;

    public ObservableCombineLatest.LatestCoordinator(H h0, o o0, int v, int v1, boolean z) {
        super();
        this.errors = new AtomicThrowable();
        this.downstream = h0;
        this.combiner = o0;
        this.delayError = z;
        this.latest = new Object[v];
        ObservableCombineLatest.CombinerObserver[] arr_observableCombineLatest$CombinerObserver = new ObservableCombineLatest.CombinerObserver[v];
        for(int v2 = 0; v2 < v; ++v2) {
            arr_observableCombineLatest$CombinerObserver[v2] = new ObservableCombineLatest.CombinerObserver(this, v2);
        }
        this.observers = arr_observableCombineLatest$CombinerObserver;
        this.queue = new io.reactivex.internal.queue.b(v1);
    }

    public void cancelSources() {
        ObservableCombineLatest.CombinerObserver[] arr_observableCombineLatest$CombinerObserver = this.observers;
        for(int v = 0; v < arr_observableCombineLatest$CombinerObserver.length; ++v) {
            arr_observableCombineLatest$CombinerObserver[v].dispose();
        }
    }

    public void clear(io.reactivex.internal.queue.b b0) {
        __monitor_enter(this);
        this.latest = null;
        __monitor_exit(this);
        b0.clear();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(!this.cancelled) {
            this.cancelled = true;
            this.cancelSources();
            if(this.getAndIncrement() == 0) {
                this.clear(this.queue);
            }
        }
    }

    public void drain() {
        Object object0;
        if(this.getAndIncrement() != 0) {
            return;
        }
        io.reactivex.internal.queue.b b0 = this.queue;
        H h0 = this.downstream;
        boolean z = this.delayError;
        int v = 1;
        while(true) {
            if(this.cancelled) {
                this.clear(b0);
                return;
            }
            if(!z && this.errors.get() != null) {
                this.cancelSources();
                this.clear(b0);
                h0.onError(this.errors.terminate());
                return;
            }
            boolean z1 = this.done;
            Object[] arr_object = (Object[])b0.poll();
            if(z1 && arr_object == null) {
                this.clear(b0);
                Throwable throwable0 = this.errors.terminate();
                if(throwable0 == null) {
                    h0.onComplete();
                    return;
                }
                h0.onError(throwable0);
                return;
            }
            if(arr_object == null) {
                v = this.addAndGet(-v);
                if(v != 0) {
                    continue;
                }
                return;
            }
            try {
                object0 = N.requireNonNull(this.combiner.apply(arr_object), "The combiner returned a null value");
            }
            catch(Throwable throwable1) {
                c.throwIfFatal(throwable1);
                this.errors.addThrowable(throwable1);
                this.cancelSources();
                this.clear(b0);
                h0.onError(this.errors.terminate());
                return;
            }
            h0.onNext(object0);
        }
    }

    public void innerComplete(int v) {
        __monitor_enter(this);
        try {
            Object[] arr_object = this.latest;
            if(arr_object != null) {
                boolean z = arr_object[v] == null;
                if(z) {
                    this.done = true;
                }
                else {
                    int v1 = this.complete + 1;
                    this.complete = v1;
                    if(v1 == arr_object.length) {
                        this.done = true;
                    }
                }
                goto label_15;
            }
            goto label_20;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_15:
        __monitor_exit(this);
        if(z) {
            this.cancelSources();
        }
        this.drain();
        return;
    label_20:
        __monitor_exit(this);
    }

    public void innerError(int v, Throwable throwable0) {
        int v1 = 1;
        if(this.errors.addThrowable(throwable0)) {
            if(this.delayError) {
                __monitor_enter(this);
                try {
                    Object[] arr_object = this.latest;
                    if(arr_object != null) {
                        int v2 = arr_object[v] == null ? 1 : 0;
                        if(v2 == 0) {
                            int v3 = this.complete + 1;
                            this.complete = v3;
                            if(v3 == arr_object.length) {
                                this.done = true;
                            }
                        }
                        else {
                            this.done = true;
                        }
                        __monitor_exit(this);
                        v1 = v2;
                        goto label_22;
                    }
                }
                catch(Throwable throwable1) {
                    __monitor_exit(this);
                    throw throwable1;
                }
                __monitor_exit(this);
                return;
            }
        label_22:
            if(v1 != 0) {
                this.cancelSources();
            }
            this.drain();
            return;
        }
        a.onError(throwable0);
    }

    public void innerNext(int v, Object object0) {
        boolean z;
        __monitor_enter(this);
        try {
            Object[] arr_object = this.latest;
            if(arr_object != null) {
                int v1 = this.active;
                if(arr_object[v] == null) {
                    ++v1;
                    this.active = v1;
                }
                arr_object[v] = object0;
                if(v1 == arr_object.length) {
                    Object object1 = arr_object.clone();
                    this.queue.offer(object1);
                    z = true;
                }
                else {
                    z = false;
                }
                goto label_18;
            }
            goto label_22;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_18:
        __monitor_exit(this);
        if(z) {
            this.drain();
        }
        return;
    label_22:
        __monitor_exit(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    public void subscribe(F[] arr_f) {
        ObservableCombineLatest.CombinerObserver[] arr_observableCombineLatest$CombinerObserver = this.observers;
        this.downstream.onSubscribe(this);
        for(int v = 0; v < arr_observableCombineLatest$CombinerObserver.length && !this.done && !this.cancelled; ++v) {
            arr_f[v].subscribe(arr_observableCombineLatest$CombinerObserver[v]);
        }
    }
}

