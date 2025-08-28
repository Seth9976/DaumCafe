package io.reactivex.internal.operators.flowable;

import A7.o;
import F7.a;
import io.reactivex.internal.functions.N;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import oe.b;
import oe.c;

final class FlowableConcatMap.ConcatMapImmediate extends FlowableConcatMap.BaseConcatMapSubscriber {
    final c downstream;
    private static final long serialVersionUID = 0x6D9EDE3055D54052L;
    final AtomicInteger wip;

    public FlowableConcatMap.ConcatMapImmediate(c c0, o o0, int v) {
        super(o0, v);
        this.downstream = c0;
        this.wip = new AtomicInteger();
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableConcatMap$BaseConcatMapSubscriber
    public void cancel() {
        if(!this.cancelled) {
            this.cancelled = true;
            this.inner.cancel();
            this.upstream.cancel();
        }
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableConcatMap$BaseConcatMapSubscriber
    public void drain() {
        Object object1;
        b b0;
        Object object0;
        if(this.wip.getAndIncrement() == 0) {
            while(true) {
                if(this.cancelled) {
                    return;
                }
                if(!this.active) {
                    try {
                        boolean z = this.done;
                        object0 = this.queue.poll();
                    }
                    catch(Throwable throwable0) {
                        io.reactivex.exceptions.c.throwIfFatal(throwable0);
                        this.upstream.cancel();
                        this.errors.addThrowable(throwable0);
                        Throwable throwable1 = this.errors.terminate();
                        this.downstream.onError(throwable1);
                        return;
                    }
                    if(z && object0 == null) {
                        this.downstream.onComplete();
                        return;
                    }
                    if(object0 != null) {
                        try {
                            b0 = (b)N.requireNonNull(this.mapper.apply(object0), "The mapper returned a null Publisher");
                        }
                        catch(Throwable throwable2) {
                            io.reactivex.exceptions.c.throwIfFatal(throwable2);
                            this.upstream.cancel();
                            this.errors.addThrowable(throwable2);
                            Throwable throwable3 = this.errors.terminate();
                            this.downstream.onError(throwable3);
                            return;
                        }
                        if(this.sourceMode != 1) {
                            int v = this.consumed + 1;
                            if(v == this.limit) {
                                this.consumed = 0;
                                this.upstream.request(((long)v));
                            }
                            else {
                                this.consumed = v;
                            }
                        }
                        if(b0 instanceof Callable) {
                            Callable callable0 = (Callable)b0;
                            try {
                                object1 = callable0.call();
                                if(object1 == null) {
                                    continue;
                                }
                            }
                            catch(Throwable throwable4) {
                                io.reactivex.exceptions.c.throwIfFatal(throwable4);
                                this.upstream.cancel();
                                this.errors.addThrowable(throwable4);
                                Throwable throwable5 = this.errors.terminate();
                                this.downstream.onError(throwable5);
                                return;
                            }
                            if(this.inner.isUnbounded()) {
                                if(this.get() != 0 || !this.compareAndSet(0, 1)) {
                                    continue;
                                }
                                this.downstream.onNext(object1);
                                if(this.compareAndSet(1, 0)) {
                                    continue;
                                }
                                Throwable throwable6 = this.errors.terminate();
                                this.downstream.onError(throwable6);
                                return;
                            }
                            else {
                                this.active = true;
                                FlowableConcatMap.SimpleScalarSubscription flowableConcatMap$SimpleScalarSubscription0 = new FlowableConcatMap.SimpleScalarSubscription(object1, this.inner);
                                this.inner.setSubscription(flowableConcatMap$SimpleScalarSubscription0);
                                goto label_59;
                            }
                            goto label_57;
                        }
                        else {
                        label_57:
                            this.active = true;
                            b0.subscribe(this.inner);
                        }
                    }
                }
            label_59:
                if(this.wip.decrementAndGet() == 0) {
                    break;
                }
            }
        }
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableConcatMap$BaseConcatMapSubscriber
    public void innerError(Throwable throwable0) {
        if(this.errors.addThrowable(throwable0)) {
            this.upstream.cancel();
            if(this.getAndIncrement() == 0) {
                Throwable throwable1 = this.errors.terminate();
                this.downstream.onError(throwable1);
            }
        }
        else {
            a.onError(throwable0);
        }
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableConcatMap$BaseConcatMapSubscriber
    public void innerNext(Object object0) {
        if(this.get() == 0 && this.compareAndSet(0, 1)) {
            this.downstream.onNext(object0);
            if(this.compareAndSet(1, 0)) {
                return;
            }
            Throwable throwable0 = this.errors.terminate();
            this.downstream.onError(throwable0);
        }
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableConcatMap$BaseConcatMapSubscriber
    public void onError(Throwable throwable0) {
        if(this.errors.addThrowable(throwable0)) {
            this.inner.cancel();
            if(this.getAndIncrement() == 0) {
                Throwable throwable1 = this.errors.terminate();
                this.downstream.onError(throwable1);
            }
        }
        else {
            a.onError(throwable0);
        }
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableConcatMap$BaseConcatMapSubscriber
    public void request(long v) {
        this.inner.request(v);
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableConcatMap$BaseConcatMapSubscriber
    public void subscribeActual() {
        this.downstream.onSubscribe(this);
    }
}

