package io.reactivex.internal.operators.flowable;

import A7.o;
import F7.a;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oe.b;
import oe.c;
import oe.d;

final class FlowableZip.ZipCoordinator extends AtomicInteger implements d {
    volatile boolean cancelled;
    final Object[] current;
    final boolean delayErrors;
    final c downstream;
    final AtomicThrowable errors;
    final AtomicLong requested;
    private static final long serialVersionUID = 0xDE359CF3BBB28EB1L;
    final FlowableZip.ZipSubscriber[] subscribers;
    final o zipper;

    public FlowableZip.ZipCoordinator(c c0, o o0, int v, int v1, boolean z) {
        super();
        this.downstream = c0;
        this.zipper = o0;
        this.delayErrors = z;
        FlowableZip.ZipSubscriber[] arr_flowableZip$ZipSubscriber = new FlowableZip.ZipSubscriber[v];
        for(int v2 = 0; v2 < v; ++v2) {
            arr_flowableZip$ZipSubscriber[v2] = new FlowableZip.ZipSubscriber(this, v1);
        }
        this.current = new Object[v];
        this.subscribers = arr_flowableZip$ZipSubscriber;
        this.requested = new AtomicLong();
        this.errors = new AtomicThrowable();
    }

    @Override  // oe.d
    public void cancel() {
        if(!this.cancelled) {
            this.cancelled = true;
            this.cancelAll();
        }
    }

    public void cancelAll() {
        FlowableZip.ZipSubscriber[] arr_flowableZip$ZipSubscriber = this.subscribers;
        for(int v = 0; v < arr_flowableZip$ZipSubscriber.length; ++v) {
            arr_flowableZip$ZipSubscriber[v].cancel();
        }
    }

    public void drain() {
        Object object2;
        if(this.getAndIncrement() != 0) {
            return;
        }
        c c0 = this.downstream;
        FlowableZip.ZipSubscriber[] arr_flowableZip$ZipSubscriber = this.subscribers;
        Object[] arr_object = this.current;
        int v = 1;
        do {
            long v1 = this.requested.get();
            long v2 = 0L;
            int v3;
            while((v3 = Long.compare(v1, v2)) != 0) {
                if(this.cancelled) {
                    return;
                }
                if(!this.delayErrors && this.errors.get() != null) {
                    this.cancelAll();
                    c0.onError(this.errors.terminate());
                    return;
                }
                boolean z = false;
                int v4 = 0;
                while(v4 < arr_flowableZip$ZipSubscriber.length) {
                    FlowableZip.ZipSubscriber flowableZip$ZipSubscriber0 = arr_flowableZip$ZipSubscriber[v4];
                    if(arr_object[v4] == null) {
                        try {
                            boolean z1 = flowableZip$ZipSubscriber0.done;
                            Object object0 = flowableZip$ZipSubscriber0.queue == null ? null : flowableZip$ZipSubscriber0.queue.poll();
                            if(z1 && object0 == null) {
                                this.cancelAll();
                                if(((Throwable)this.errors.get()) != null) {
                                    c0.onError(this.errors.terminate());
                                    return;
                                }
                                c0.onComplete();
                                return;
                            }
                            if(object0 == null) {
                                goto label_42;
                            }
                            else {
                                arr_object[v4] = object0;
                            }
                            goto label_43;
                        }
                        catch(Throwable throwable0) {
                        }
                        io.reactivex.exceptions.c.throwIfFatal(throwable0);
                        this.errors.addThrowable(throwable0);
                        if(!this.delayErrors) {
                            this.cancelAll();
                            c0.onError(this.errors.terminate());
                            return;
                        }
                        z = true;
                        goto label_43;
                    label_42:
                        z = true;
                    }
                label_43:
                    ++v4;
                }
                if(z) {
                    break;
                }
                try {
                    Object object1 = arr_object.clone();
                    object2 = N.requireNonNull(this.zipper.apply(object1), "The zipper returned a null value");
                }
                catch(Throwable throwable1) {
                    io.reactivex.exceptions.c.throwIfFatal(throwable1);
                    this.cancelAll();
                    this.errors.addThrowable(throwable1);
                    c0.onError(this.errors.terminate());
                    return;
                }
                c0.onNext(object2);
                ++v2;
                Arrays.fill(arr_object, null);
            }
            if(v3 == 0) {
                if(this.cancelled) {
                    return;
                }
                if(!this.delayErrors && this.errors.get() != null) {
                    this.cancelAll();
                    c0.onError(this.errors.terminate());
                    return;
                }
                for(int v5 = 0; v5 < arr_flowableZip$ZipSubscriber.length; ++v5) {
                    FlowableZip.ZipSubscriber flowableZip$ZipSubscriber1 = arr_flowableZip$ZipSubscriber[v5];
                    if(arr_object[v5] == null) {
                        try {
                            boolean z2 = flowableZip$ZipSubscriber1.done;
                            Object object3 = flowableZip$ZipSubscriber1.queue == null ? null : flowableZip$ZipSubscriber1.queue.poll();
                            if(z2 && object3 == null) {
                                this.cancelAll();
                                if(((Throwable)this.errors.get()) != null) {
                                    c0.onError(this.errors.terminate());
                                    return;
                                }
                                c0.onComplete();
                                return;
                            }
                            if(object3 != null) {
                                arr_object[v5] = object3;
                            }
                            continue;
                        }
                        catch(Throwable throwable2) {
                        }
                        io.reactivex.exceptions.c.throwIfFatal(throwable2);
                        this.errors.addThrowable(throwable2);
                        if(!this.delayErrors) {
                            this.cancelAll();
                            c0.onError(this.errors.terminate());
                            return;
                        }
                    }
                }
            }
            if(v2 != 0L) {
                for(int v6 = 0; v6 < arr_flowableZip$ZipSubscriber.length; ++v6) {
                    arr_flowableZip$ZipSubscriber[v6].request(v2);
                }
                if(v1 != 0x7FFFFFFFFFFFFFFFL) {
                    this.requested.addAndGet(-v2);
                }
            }
            v = this.addAndGet(-v);
        }
        while(v != 0);
    }

    public void error(FlowableZip.ZipSubscriber flowableZip$ZipSubscriber0, Throwable throwable0) {
        if(this.errors.addThrowable(throwable0)) {
            flowableZip$ZipSubscriber0.done = true;
            this.drain();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.add(this.requested, v);
            this.drain();
        }
    }

    public void subscribe(b[] arr_b, int v) {
        FlowableZip.ZipSubscriber[] arr_flowableZip$ZipSubscriber = this.subscribers;
        for(int v1 = 0; v1 < v && !this.cancelled && (this.delayErrors || this.errors.get() == null); ++v1) {
            arr_b[v1].subscribe(arr_flowableZip$ZipSubscriber[v1]);
        }
    }
}

