package io.reactivex.internal.operators.flowable;

import A7.o;
import io.reactivex.disposables.a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.queue.b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.h;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;
import v7.j;

final class FlowableJoin.JoinSubscription extends AtomicInteger implements j1, d {
    static final Integer LEFT_CLOSE = null;
    static final Integer LEFT_VALUE = null;
    static final Integer RIGHT_CLOSE = null;
    static final Integer RIGHT_VALUE = null;
    final AtomicInteger active;
    volatile boolean cancelled;
    final a disposables;
    final c downstream;
    final AtomicReference error;
    final o leftEnd;
    int leftIndex;
    final Map lefts;
    final b queue;
    final AtomicLong requested;
    final A7.c resultSelector;
    final o rightEnd;
    int rightIndex;
    final Map rights;
    private static final long serialVersionUID = 0xABBEB4AB90BF18C7L;

    static {
        FlowableJoin.JoinSubscription.LEFT_VALUE = 1;
        FlowableJoin.JoinSubscription.RIGHT_VALUE = 2;
        FlowableJoin.JoinSubscription.LEFT_CLOSE = 3;
        FlowableJoin.JoinSubscription.RIGHT_CLOSE = 4;
    }

    public FlowableJoin.JoinSubscription(c c0, o o0, o o1, A7.c c1) {
        super();
        this.downstream = c0;
        this.requested = new AtomicLong();
        this.disposables = new a();
        this.queue = new b(j.bufferSize());
        this.lefts = new LinkedHashMap();
        this.rights = new LinkedHashMap();
        this.error = new AtomicReference();
        this.leftEnd = o0;
        this.rightEnd = o1;
        this.resultSelector = c1;
        this.active = new AtomicInteger(2);
    }

    @Override  // oe.d
    public void cancel() {
        if(this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.cancelAll();
        if(this.getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public void cancelAll() {
        this.disposables.dispose();
    }

    public void drain() {
        Object object4;
        oe.b b2;
        Object object2;
        oe.b b1;
        if(this.getAndIncrement() != 0) {
            return;
        }
        b b0 = this.queue;
        c c0 = this.downstream;
        int v = 1;
        while(true) {
            if(this.cancelled) {
                b0.clear();
                return;
            }
            if(((Throwable)this.error.get()) != null) {
                b0.clear();
                this.cancelAll();
                this.errorAll(c0);
                return;
            }
            boolean z = this.active.get() == 0;
            Integer integer0 = (Integer)b0.poll();
            if(z && integer0 == null) {
                this.lefts.clear();
                this.rights.clear();
                this.disposables.dispose();
                c0.onComplete();
                return;
            }
            if(integer0 == null) {
                v = this.addAndGet(-v);
                if(v != 0) {
                    continue;
                }
                return;
            }
            Object object0 = b0.poll();
            if(integer0 == FlowableJoin.JoinSubscription.LEFT_VALUE) {
                int v1 = this.leftIndex;
                this.leftIndex = v1 + 1;
                this.lefts.put(v1, object0);
                try {
                    b1 = (oe.b)N.requireNonNull(this.leftEnd.apply(object0), "The leftEnd returned a null Publisher");
                }
                catch(Throwable throwable0) {
                    this.fail(throwable0, c0, b0);
                    return;
                }
                FlowableGroupJoin.LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber0 = new FlowableGroupJoin.LeftRightEndSubscriber(this, true, v1);
                this.disposables.add(flowableGroupJoin$LeftRightEndSubscriber0);
                b1.subscribe(flowableGroupJoin$LeftRightEndSubscriber0);
                if(((Throwable)this.error.get()) != null) {
                    b0.clear();
                    this.cancelAll();
                    this.errorAll(c0);
                    return;
                }
                long v2 = this.requested.get();
                long v3 = 0L;
                for(Object object1: this.rights.values()) {
                    try {
                        object2 = N.requireNonNull(this.resultSelector.apply(object0, object1), "The resultSelector returned a null value");
                    }
                    catch(Throwable throwable1) {
                        this.fail(throwable1, c0, b0);
                        return;
                    }
                    if(v3 != v2) {
                        c0.onNext(object2);
                        ++v3;
                        continue;
                    }
                    MissingBackpressureException missingBackpressureException0 = new MissingBackpressureException("Could not emit value due to lack of requests");
                    h.addThrowable(this.error, missingBackpressureException0);
                    b0.clear();
                    this.cancelAll();
                    this.errorAll(c0);
                    return;
                }
                if(v3 == 0L) {
                    continue;
                }
                io.reactivex.internal.util.c.produced(this.requested, v3);
            }
            else if(integer0 == FlowableJoin.JoinSubscription.RIGHT_VALUE) {
                int v4 = this.rightIndex;
                this.rightIndex = v4 + 1;
                this.rights.put(v4, object0);
                try {
                    b2 = (oe.b)N.requireNonNull(this.rightEnd.apply(object0), "The rightEnd returned a null Publisher");
                }
                catch(Throwable throwable2) {
                    this.fail(throwable2, c0, b0);
                    return;
                }
                FlowableGroupJoin.LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber1 = new FlowableGroupJoin.LeftRightEndSubscriber(this, false, v4);
                this.disposables.add(flowableGroupJoin$LeftRightEndSubscriber1);
                b2.subscribe(flowableGroupJoin$LeftRightEndSubscriber1);
                if(((Throwable)this.error.get()) != null) {
                    b0.clear();
                    this.cancelAll();
                    this.errorAll(c0);
                    return;
                }
                long v5 = this.requested.get();
                long v6 = 0L;
                for(Object object3: this.lefts.values()) {
                    try {
                        object4 = N.requireNonNull(this.resultSelector.apply(object3, object0), "The resultSelector returned a null value");
                    }
                    catch(Throwable throwable3) {
                        this.fail(throwable3, c0, b0);
                        return;
                    }
                    if(v6 != v5) {
                        c0.onNext(object4);
                        ++v6;
                        continue;
                    }
                    MissingBackpressureException missingBackpressureException1 = new MissingBackpressureException("Could not emit value due to lack of requests");
                    h.addThrowable(this.error, missingBackpressureException1);
                    b0.clear();
                    this.cancelAll();
                    this.errorAll(c0);
                    return;
                }
                if(v6 == 0L) {
                    continue;
                }
                io.reactivex.internal.util.c.produced(this.requested, v6);
            }
            else if(integer0 == FlowableJoin.JoinSubscription.LEFT_CLOSE) {
                this.lefts.remove(((FlowableGroupJoin.LeftRightEndSubscriber)object0).index);
                this.disposables.remove(((FlowableGroupJoin.LeftRightEndSubscriber)object0));
            }
            else if(integer0 == FlowableJoin.JoinSubscription.RIGHT_CLOSE) {
                this.rights.remove(((FlowableGroupJoin.LeftRightEndSubscriber)object0).index);
                this.disposables.remove(((FlowableGroupJoin.LeftRightEndSubscriber)object0));
            }
        }
    }

    public void errorAll(c c0) {
        Throwable throwable0 = h.terminate(this.error);
        this.lefts.clear();
        this.rights.clear();
        c0.onError(throwable0);
    }

    public void fail(Throwable throwable0, c c0, C7.o o0) {
        io.reactivex.exceptions.c.throwIfFatal(throwable0);
        h.addThrowable(this.error, throwable0);
        o0.clear();
        this.cancelAll();
        this.errorAll(c0);
    }

    @Override  // io.reactivex.internal.operators.flowable.j1
    public void innerClose(boolean z, FlowableGroupJoin.LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber0) {
        __monitor_enter(this);
        try {
            this.queue.offer((z ? FlowableJoin.JoinSubscription.LEFT_CLOSE : FlowableJoin.JoinSubscription.RIGHT_CLOSE), flowableGroupJoin$LeftRightEndSubscriber0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        this.drain();
    }

    @Override  // io.reactivex.internal.operators.flowable.j1
    public void innerCloseError(Throwable throwable0) {
        if(h.addThrowable(this.error, throwable0)) {
            this.drain();
            return;
        }
        F7.a.onError(throwable0);
    }

    @Override  // io.reactivex.internal.operators.flowable.j1
    public void innerComplete(FlowableGroupJoin.LeftRightSubscriber flowableGroupJoin$LeftRightSubscriber0) {
        this.disposables.delete(flowableGroupJoin$LeftRightSubscriber0);
        this.active.decrementAndGet();
        this.drain();
    }

    @Override  // io.reactivex.internal.operators.flowable.j1
    public void innerError(Throwable throwable0) {
        if(h.addThrowable(this.error, throwable0)) {
            this.active.decrementAndGet();
            this.drain();
            return;
        }
        F7.a.onError(throwable0);
    }

    @Override  // io.reactivex.internal.operators.flowable.j1
    public void innerValue(boolean z, Object object0) {
        __monitor_enter(this);
        try {
            this.queue.offer((z ? FlowableJoin.JoinSubscription.LEFT_VALUE : FlowableJoin.JoinSubscription.RIGHT_VALUE), object0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        this.drain();
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.add(this.requested, v);
        }
    }
}

