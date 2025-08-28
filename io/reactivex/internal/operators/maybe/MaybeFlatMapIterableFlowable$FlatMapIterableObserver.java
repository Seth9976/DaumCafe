package io.reactivex.internal.operators.maybe;

import A7.o;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import v7.t;

final class MaybeFlatMapIterableFlowable.FlatMapIterableObserver extends BasicIntQueueSubscription implements t {
    volatile boolean cancelled;
    final c downstream;
    volatile Iterator it;
    final o mapper;
    boolean outputFused;
    final AtomicLong requested;
    private static final long serialVersionUID = 0x83F2FC6FAA158152L;
    b upstream;

    public MaybeFlatMapIterableFlowable.FlatMapIterableObserver(c c0, o o0) {
        super();
        this.downstream = c0;
        this.mapper = o0;
        this.requested = new AtomicLong();
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void cancel() {
        this.cancelled = true;
        this.upstream.dispose();
        this.upstream = DisposableHelper.DISPOSED;
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void clear() {
        this.it = null;
    }

    public void drain() {
        Object object1;
        if(this.getAndIncrement() != 0) {
            return;
        }
        c c0 = this.downstream;
        Iterator iterator0 = this.it;
        if(this.outputFused && iterator0 != null) {
            c0.onNext(null);
            c0.onComplete();
            return;
        }
        int v = 1;
        while(true) {
            if(iterator0 != null) {
                long v1 = this.requested.get();
                if(v1 == 0x7FFFFFFFFFFFFFFFL) {
                    this.fastPath(c0, iterator0);
                    return;
                }
                long v2 = 0L;
                while(v2 != v1) {
                    if(this.cancelled) {
                        return;
                    }
                    try {
                        Object object0 = iterator0.next();
                        object1 = N.requireNonNull(object0, "The iterator returned a null value");
                    }
                    catch(Throwable throwable0) {
                        io.reactivex.exceptions.c.throwIfFatal(throwable0);
                        c0.onError(throwable0);
                        return;
                    }
                    c0.onNext(object1);
                    if(this.cancelled) {
                        return;
                    }
                    try {
                        ++v2;
                        if(!iterator0.hasNext()) {
                            goto label_35;
                        }
                        goto label_37;
                    }
                    catch(Throwable throwable1) {
                        io.reactivex.exceptions.c.throwIfFatal(throwable1);
                        c0.onError(throwable1);
                        return;
                    }
                label_35:
                    c0.onComplete();
                    return;
                label_37:
                    if(false) {
                        break;
                    }
                }
                if(v2 != 0L) {
                    io.reactivex.internal.util.c.produced(this.requested, v2);
                }
            }
            v = this.addAndGet(-v);
            if(v == 0) {
                return;
            }
            if(iterator0 == null) {
                iterator0 = this.it;
            }
        }
    }

    public void fastPath(c c0, Iterator iterator0) {
        Object object0;
        while(true) {
            if(this.cancelled) {
                return;
            }
            try {
                object0 = iterator0.next();
            }
            catch(Throwable throwable0) {
                io.reactivex.exceptions.c.throwIfFatal(throwable0);
                c0.onError(throwable0);
                return;
            }
            c0.onNext(object0);
            if(this.cancelled) {
                return;
            }
            try {
                if(iterator0.hasNext()) {
                    continue;
                }
                goto label_17;
            }
            catch(Throwable throwable1) {
            }
            break;
        }
        io.reactivex.exceptions.c.throwIfFatal(throwable1);
        c0.onError(throwable1);
        return;
    label_17:
        c0.onComplete();
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public boolean isEmpty() {
        return this.it == null;
    }

    @Override  // v7.t
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        this.upstream = DisposableHelper.DISPOSED;
        this.downstream.onError(throwable0);
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        Iterator iterator0;
        try {
            iterator0 = ((Iterable)this.mapper.apply(object0)).iterator();
            if(!iterator0.hasNext()) {
                goto label_7;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            this.downstream.onError(throwable0);
            return;
        }
    label_7:
        this.downstream.onComplete();
        return;
    label_9:
        this.it = iterator0;
        this.drain();
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public Object poll() {
        Iterator iterator0 = this.it;
        if(iterator0 != null) {
            Object object0 = iterator0.next();
            Object object1 = N.requireNonNull(object0, "The iterator returned a null value");
            if(!iterator0.hasNext()) {
                this.it = null;
            }
            return object1;
        }
        return null;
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
        if((v & 2) != 0) {
            this.outputFused = true;
            return 2;
        }
        return 0;
    }
}

