package io.reactivex.processors;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.internal.util.a;
import io.reactivex.internal.util.b;
import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import oe.d;

final class BehaviorProcessor.BehaviorSubscription extends AtomicLong implements a, d {
    volatile boolean cancelled;
    final c downstream;
    boolean emitting;
    boolean fastPath;
    long index;
    boolean next;
    b queue;
    private static final long serialVersionUID = 0x2DB3B5785EA03C8EL;
    final io.reactivex.processors.b state;

    public BehaviorProcessor.BehaviorSubscription(c c0, io.reactivex.processors.b b0) {
        super();
        this.downstream = c0;
        this.state = b0;
    }

    @Override  // oe.d
    public void cancel() {
        if(!this.cancelled) {
            this.cancelled = true;
            this.state.e(this);
        }
    }

    public void emitFirst() {
        if(this.cancelled) {
            return;
        }
        __monitor_enter(this);
        if(!this.cancelled) {
            if(!this.next) {
                try {
                    this.state.d.lock();
                    this.index = this.state.h;
                    Object object0 = this.state.f.get();
                    this.state.d.unlock();
                    this.emitting = object0 != null;
                    this.next = true;
                }
                catch(Throwable throwable0) {
                    __monitor_exit(this);
                    throw throwable0;
                }
                __monitor_exit(this);
                if(object0 == null || this.test(object0)) {
                    return;
                }
                this.emitLoop();
                return;
            }
            __monitor_exit(this);
            return;
        }
        __monitor_exit(this);
    }

    public void emitLoop() {
        while(true) {
            if(this.cancelled) {
                return;
            }
            __monitor_enter(this);
            b b0 = this.queue;
            if(b0 == null) {
                this.emitting = false;
                __monitor_exit(this);
                return;
            }
            this.queue = null;
            __monitor_exit(this);
            b0.forEachWhile(this);
        }
    }

    public void emitNext(Object object0, long v) {
        if(this.cancelled) {
            return;
        }
        if(!this.fastPath) {
            __monitor_enter(this);
            if(!this.cancelled) {
                if(this.index != v) {
                    try {
                        if(this.emitting) {
                            b b0 = this.queue;
                            if(b0 == null) {
                                b0 = new b(4);
                                this.queue = b0;
                            }
                            b0.add(object0);
                            goto label_12;
                        }
                        goto label_14;
                    }
                    catch(Throwable throwable0) {
                        __monitor_exit(this);
                        throw throwable0;
                    }
                label_12:
                    __monitor_exit(this);
                    return;
                    try {
                    label_14:
                        this.next = true;
                    }
                    catch(Throwable throwable0) {
                        __monitor_exit(this);
                        throw throwable0;
                    }
                    __monitor_exit(this);
                    this.fastPath = true;
                    this.test(object0);
                    return;
                }
                __monitor_exit(this);
                return;
            }
            __monitor_exit(this);
            return;
        }
        this.test(object0);
    }

    public boolean isFull() {
        return this.get() == 0L;
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.add(this, v);
        }
    }

    @Override  // io.reactivex.internal.util.a
    public boolean test(Object object0) {
        if(this.cancelled) {
            return true;
        }
        if(NotificationLite.isComplete(object0)) {
            this.downstream.onComplete();
            return true;
        }
        if(NotificationLite.isError(object0)) {
            Throwable throwable0 = NotificationLite.getError(object0);
            this.downstream.onError(throwable0);
            return true;
        }
        long v = this.get();
        if(v != 0L) {
            this.downstream.onNext(object0);
            if(v != 0x7FFFFFFFFFFFFFFFL) {
                this.decrementAndGet();
            }
            return false;
        }
        this.cancel();
        MissingBackpressureException missingBackpressureException0 = new MissingBackpressureException("Could not deliver value due to lack of requests");
        this.downstream.onError(missingBackpressureException0);
        return true;
    }
}

