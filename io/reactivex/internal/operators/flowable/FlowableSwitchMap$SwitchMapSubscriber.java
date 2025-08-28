package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.b;
import oe.c;
import oe.d;
import v7.o;

final class FlowableSwitchMap.SwitchMapSubscriber extends AtomicInteger implements d, o {
    static final FlowableSwitchMap.SwitchMapInnerSubscriber CANCELLED = null;
    final AtomicReference active;
    final int bufferSize;
    volatile boolean cancelled;
    final boolean delayErrors;
    volatile boolean done;
    final c downstream;
    final AtomicThrowable error;
    final A7.o mapper;
    final AtomicLong requested;
    private static final long serialVersionUID = 0xCF8D368C2BFAAD95L;
    volatile long unique;
    d upstream;

    static {
        FlowableSwitchMap.SwitchMapInnerSubscriber flowableSwitchMap$SwitchMapInnerSubscriber0 = new FlowableSwitchMap.SwitchMapInnerSubscriber(null, -1L, 1);
        FlowableSwitchMap.SwitchMapSubscriber.CANCELLED = flowableSwitchMap$SwitchMapInnerSubscriber0;
        flowableSwitchMap$SwitchMapInnerSubscriber0.cancel();
    }

    public FlowableSwitchMap.SwitchMapSubscriber(c c0, A7.o o0, int v, boolean z) {
        super();
        this.active = new AtomicReference();
        this.requested = new AtomicLong();
        this.downstream = c0;
        this.mapper = o0;
        this.bufferSize = v;
        this.delayErrors = z;
        this.error = new AtomicThrowable();
    }

    @Override  // oe.d
    public void cancel() {
        if(!this.cancelled) {
            this.cancelled = true;
            this.upstream.cancel();
            this.disposeInner();
        }
    }

    public void disposeInner() {
        FlowableSwitchMap.SwitchMapInnerSubscriber flowableSwitchMap$SwitchMapInnerSubscriber0 = (FlowableSwitchMap.SwitchMapInnerSubscriber)this.active.get();
        FlowableSwitchMap.SwitchMapInnerSubscriber flowableSwitchMap$SwitchMapInnerSubscriber1 = FlowableSwitchMap.SwitchMapSubscriber.CANCELLED;
        if(flowableSwitchMap$SwitchMapInnerSubscriber0 != flowableSwitchMap$SwitchMapInnerSubscriber1) {
            FlowableSwitchMap.SwitchMapInnerSubscriber flowableSwitchMap$SwitchMapInnerSubscriber2 = (FlowableSwitchMap.SwitchMapInnerSubscriber)this.active.getAndSet(flowableSwitchMap$SwitchMapInnerSubscriber1);
            if(flowableSwitchMap$SwitchMapInnerSubscriber2 != flowableSwitchMap$SwitchMapInnerSubscriber1 && flowableSwitchMap$SwitchMapInnerSubscriber2 != null) {
                flowableSwitchMap$SwitchMapInnerSubscriber2.cancel();
            }
        }
    }

    public void drain() {
        Object object0;
        boolean z1;
        if(this.getAndIncrement() != 0) {
            return;
        }
        c c0 = this.downstream;
        int v = 1;
        while(true) {
            if(this.cancelled) {
                return;
            }
            if(this.done) {
                if(!this.delayErrors) {
                    if(((Throwable)this.error.get()) != null) {
                        this.disposeInner();
                        c0.onError(this.error.terminate());
                        return;
                    }
                    if(this.active.get() == null) {
                        c0.onComplete();
                        return;
                    }
                }
                else if(this.active.get() == null) {
                    if(((Throwable)this.error.get()) != null) {
                        c0.onError(this.error.terminate());
                        return;
                    }
                    c0.onComplete();
                    return;
                }
            }
            FlowableSwitchMap.SwitchMapInnerSubscriber flowableSwitchMap$SwitchMapInnerSubscriber0 = (FlowableSwitchMap.SwitchMapInnerSubscriber)this.active.get();
            C7.o o0 = flowableSwitchMap$SwitchMapInnerSubscriber0 == null ? null : flowableSwitchMap$SwitchMapInnerSubscriber0.queue;
            if(o0 == null) {
            label_82:
                v = this.addAndGet(-v);
                if(v == 0) {
                    break;
                }
            }
            else {
                if(flowableSwitchMap$SwitchMapInnerSubscriber0.done) {
                    if(!this.delayErrors) {
                        if(((Throwable)this.error.get()) != null) {
                            this.disposeInner();
                            c0.onError(this.error.terminate());
                            return;
                        }
                        if(o0.isEmpty()) {
                            AtomicReference atomicReference0 = this.active;
                            while(!atomicReference0.compareAndSet(flowableSwitchMap$SwitchMapInnerSubscriber0, null) && atomicReference0.get() == flowableSwitchMap$SwitchMapInnerSubscriber0) {
                            }
                            continue;
                        }
                    }
                    else if(o0.isEmpty()) {
                        AtomicReference atomicReference1 = this.active;
                        while(!atomicReference1.compareAndSet(flowableSwitchMap$SwitchMapInnerSubscriber0, null) && atomicReference1.get() == flowableSwitchMap$SwitchMapInnerSubscriber0) {
                        }
                        continue;
                    }
                }
                long v1 = this.requested.get();
                long v2 = 0L;
                while(true) {
                    boolean z = false;
                    if(Long.compare(v2, v1) == 0) {
                        break;
                    }
                    try {
                        if(this.cancelled) {
                            return;
                        }
                        z1 = flowableSwitchMap$SwitchMapInnerSubscriber0.done;
                        object0 = o0.poll();
                    }
                    catch(Throwable throwable0) {
                        io.reactivex.exceptions.c.throwIfFatal(throwable0);
                        flowableSwitchMap$SwitchMapInnerSubscriber0.cancel();
                        this.error.addThrowable(throwable0);
                        object0 = null;
                        z1 = true;
                    }
                    if(flowableSwitchMap$SwitchMapInnerSubscriber0 == this.active.get()) {
                        if(z1) {
                            if(!this.delayErrors) {
                                if(((Throwable)this.error.get()) != null) {
                                    c0.onError(this.error.terminate());
                                    return;
                                }
                                if(object0 == null) {
                                    AtomicReference atomicReference2 = this.active;
                                    while(!atomicReference2.compareAndSet(flowableSwitchMap$SwitchMapInnerSubscriber0, null) && atomicReference2.get() == flowableSwitchMap$SwitchMapInnerSubscriber0) {
                                    }
                                    goto label_75;
                                }
                            }
                            else if(object0 == null) {
                                AtomicReference atomicReference3 = this.active;
                                while(!atomicReference3.compareAndSet(flowableSwitchMap$SwitchMapInnerSubscriber0, null) && atomicReference3.get() == flowableSwitchMap$SwitchMapInnerSubscriber0) {
                                }
                                goto label_75;
                            }
                        }
                        if(object0 == null) {
                            break;
                        }
                        else {
                            c0.onNext(object0);
                            ++v2;
                            continue;
                        }
                    }
                label_75:
                    z = true;
                    break;
                }
                if(v2 != 0L && !this.cancelled) {
                    if(v1 != 0x7FFFFFFFFFFFFFFFL) {
                        this.requested.addAndGet(-v2);
                    }
                    flowableSwitchMap$SwitchMapInnerSubscriber0.request(v2);
                }
                if(!z) {
                    goto label_82;
                }
            }
        }
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.done) {
            return;
        }
        this.done = true;
        this.drain();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(!this.done && this.error.addThrowable(throwable0)) {
            if(!this.delayErrors) {
                this.disposeInner();
            }
            this.done = true;
            this.drain();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        b b0;
        if(this.done) {
            return;
        }
        long v = this.unique + 1L;
        this.unique = v;
        FlowableSwitchMap.SwitchMapInnerSubscriber flowableSwitchMap$SwitchMapInnerSubscriber0 = (FlowableSwitchMap.SwitchMapInnerSubscriber)this.active.get();
        if(flowableSwitchMap$SwitchMapInnerSubscriber0 != null) {
            flowableSwitchMap$SwitchMapInnerSubscriber0.cancel();
        }
        try {
            b0 = (b)N.requireNonNull(this.mapper.apply(object0), "The publisher returned is null");
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            this.upstream.cancel();
            this.onError(throwable0);
            return;
        }
        FlowableSwitchMap.SwitchMapInnerSubscriber flowableSwitchMap$SwitchMapInnerSubscriber1 = new FlowableSwitchMap.SwitchMapInnerSubscriber(this, v, this.bufferSize);
        FlowableSwitchMap.SwitchMapInnerSubscriber flowableSwitchMap$SwitchMapInnerSubscriber2;
        while((flowableSwitchMap$SwitchMapInnerSubscriber2 = (FlowableSwitchMap.SwitchMapInnerSubscriber)this.active.get()) != FlowableSwitchMap.SwitchMapSubscriber.CANCELLED) {
            AtomicReference atomicReference0 = this.active;
        label_18:
            if(atomicReference0.compareAndSet(flowableSwitchMap$SwitchMapInnerSubscriber2, flowableSwitchMap$SwitchMapInnerSubscriber1)) {
                b0.subscribe(flowableSwitchMap$SwitchMapInnerSubscriber1);
                return;
            }
            if(atomicReference0.get() != flowableSwitchMap$SwitchMapInnerSubscriber2) {
                continue;
            }
            if(false) {
                break;
            }
            goto label_18;
        }
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.add(this.requested, v);
            if(this.unique == 0L) {
                this.upstream.request(0x7FFFFFFFFFFFFFFFL);
                return;
            }
            this.drain();
        }
    }
}

