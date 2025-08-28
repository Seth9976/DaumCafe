package io.reactivex.internal.operators.flowable;

import A7.o;
import F7.a;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.queue.b;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.h;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;

final class FlowableCombineLatest.CombineLatestCoordinator extends BasicIntQueueSubscription {
    volatile boolean cancelled;
    final o combiner;
    int completedSources;
    final boolean delayErrors;
    volatile boolean done;
    final c downstream;
    final AtomicReference error;
    final Object[] latest;
    int nonEmptySources;
    boolean outputFused;
    final b queue;
    final AtomicLong requested;
    private static final long serialVersionUID = 0xB978216A761B5443L;
    final FlowableCombineLatest.CombineLatestInnerSubscriber[] subscribers;

    public FlowableCombineLatest.CombineLatestCoordinator(c c0, o o0, int v, int v1, boolean z) {
        super();
        this.downstream = c0;
        this.combiner = o0;
        FlowableCombineLatest.CombineLatestInnerSubscriber[] arr_flowableCombineLatest$CombineLatestInnerSubscriber = new FlowableCombineLatest.CombineLatestInnerSubscriber[v];
        for(int v2 = 0; v2 < v; ++v2) {
            arr_flowableCombineLatest$CombineLatestInnerSubscriber[v2] = new FlowableCombineLatest.CombineLatestInnerSubscriber(this, v2, v1);
        }
        this.subscribers = arr_flowableCombineLatest$CombineLatestInnerSubscriber;
        this.latest = new Object[v];
        this.queue = new b(v1);
        this.requested = new AtomicLong();
        this.error = new AtomicReference();
        this.delayErrors = z;
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void cancel() {
        this.cancelled = true;
        this.cancelAll();
    }

    public void cancelAll() {
        FlowableCombineLatest.CombineLatestInnerSubscriber[] arr_flowableCombineLatest$CombineLatestInnerSubscriber = this.subscribers;
        for(int v = 0; v < arr_flowableCombineLatest$CombineLatestInnerSubscriber.length; ++v) {
            arr_flowableCombineLatest$CombineLatestInnerSubscriber[v].cancel();
        }
    }

    public boolean checkTerminated(boolean z, boolean z1, c c0, b b0) {
        if(this.cancelled) {
            this.cancelAll();
            b0.clear();
            return true;
        }
        if(z) {
            if(!this.delayErrors) {
                Throwable throwable1 = h.terminate(this.error);
                if(throwable1 != null && throwable1 != h.TERMINATED) {
                    this.cancelAll();
                    b0.clear();
                    c0.onError(throwable1);
                    return true;
                }
                if(z1) {
                    this.cancelAll();
                    c0.onComplete();
                    return true;
                }
            }
            else if(z1) {
                this.cancelAll();
                Throwable throwable0 = h.terminate(this.error);
                if(throwable0 != null && throwable0 != h.TERMINATED) {
                    c0.onError(throwable0);
                    return true;
                }
                c0.onComplete();
                return true;
            }
        }
        return false;
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void clear() {
        this.queue.clear();
    }

    public void drain() {
        if(this.getAndIncrement() != 0) {
            return;
        }
        if(this.outputFused) {
            this.drainOutput();
            return;
        }
        this.drainAsync();
    }

    public void drainAsync() {
        Object object1;
        c c0 = this.downstream;
        b b0 = this.queue;
        int v = 1;
        do {
            long v1 = this.requested.get();
            long v2 = 0L;
            int v3;
            while((v3 = Long.compare(v2, v1)) != 0) {
                boolean z = this.done;
                Object object0 = b0.poll();
                if(this.checkTerminated(z, object0 == null, c0, b0)) {
                    return;
                }
                if(object0 == null) {
                    break;
                }
                Object[] arr_object = (Object[])b0.poll();
                try {
                    object1 = N.requireNonNull(this.combiner.apply(arr_object), "The combiner returned a null value");
                }
                catch(Throwable throwable0) {
                    io.reactivex.exceptions.c.throwIfFatal(throwable0);
                    this.cancelAll();
                    h.addThrowable(this.error, throwable0);
                    c0.onError(h.terminate(this.error));
                    return;
                }
                c0.onNext(object1);
                ((FlowableCombineLatest.CombineLatestInnerSubscriber)object0).requestOne();
                ++v2;
            }
            if(v3 == 0 && this.checkTerminated(this.done, b0.isEmpty(), c0, b0)) {
                return;
            }
            if(v2 != 0L && v1 != 0x7FFFFFFFFFFFFFFFL) {
                this.requested.addAndGet(-v2);
            }
            v = this.addAndGet(-v);
        }
        while(v != 0);
    }

    public void drainOutput() {
        c c0 = this.downstream;
        b b0 = this.queue;
        int v = 1;
        do {
            if(this.cancelled) {
                b0.clear();
                return;
            }
            Throwable throwable0 = (Throwable)this.error.get();
            if(throwable0 != null) {
                b0.clear();
                c0.onError(throwable0);
                return;
            }
            boolean z = this.done;
            boolean z1 = b0.isEmpty();
            if(!z1) {
                c0.onNext(null);
            }
            if(z && z1) {
                c0.onComplete();
                return;
            }
            v = this.addAndGet(-v);
        }
        while(v != 0);
    }

    public void innerComplete(int v) {
        __monitor_enter(this);
        try {
            Object[] arr_object = this.latest;
            if(arr_object[v] == null) {
                goto label_10;
            }
            else {
                int v1 = this.completedSources + 1;
                if(v1 == arr_object.length) {
                    this.done = true;
                    goto label_15;
                }
                this.completedSources = v1;
                goto label_8;
            }
            goto label_15;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_8:
        __monitor_exit(this);
        return;
        try {
        label_10:
            this.done = true;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_15:
        __monitor_exit(this);
        this.drain();
    }

    public void innerError(int v, Throwable throwable0) {
        if(h.addThrowable(this.error, throwable0)) {
            if(!this.delayErrors) {
                this.cancelAll();
                this.done = true;
                this.drain();
                return;
            }
            this.innerComplete(v);
            return;
        }
        a.onError(throwable0);
    }

    public void innerValue(int v, Object object0) {
        boolean z;
        __monitor_enter(this);
        try {
            Object[] arr_object = this.latest;
            int v1 = this.nonEmptySources;
            if(arr_object[v] == null) {
                ++v1;
                this.nonEmptySources = v1;
            }
            arr_object[v] = object0;
            if(arr_object.length == v1) {
                FlowableCombineLatest.CombineLatestInnerSubscriber flowableCombineLatest$CombineLatestInnerSubscriber0 = this.subscribers[v];
                Object object1 = arr_object.clone();
                this.queue.offer(flowableCombineLatest$CombineLatestInnerSubscriber0, object1);
                z = false;
            }
            else {
                z = true;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        if(z) {
            this.subscribers[v].requestOne();
            return;
        }
        this.drain();
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public boolean isEmpty() {
        return this.queue.isEmpty();
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public Object poll() {
        Object object0 = this.queue.poll();
        if(object0 == null) {
            return null;
        }
        Object[] arr_object = (Object[])this.queue.poll();
        Object object1 = N.requireNonNull(this.combiner.apply(arr_object), "The combiner returned a null value");
        ((FlowableCombineLatest.CombineLatestInnerSubscriber)object0).requestOne();
        return object1;
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.add(this.requested, v);
            this.drain();
        }
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public int requestFusion(int v) {
        boolean z = false;
        if((v & 4) != 0) {
            return 0;
        }
        if((v & 2) != 0) {
            z = true;
        }
        this.outputFused = z;
        return v & 2;
    }

    public void subscribe(oe.b[] arr_b, int v) {
        FlowableCombineLatest.CombineLatestInnerSubscriber[] arr_flowableCombineLatest$CombineLatestInnerSubscriber = this.subscribers;
        for(int v1 = 0; v1 < v && !this.done && !this.cancelled; ++v1) {
            arr_b[v1].subscribe(arr_flowableCombineLatest$CombineLatestInnerSubscriber[v1]);
        }
    }
}

