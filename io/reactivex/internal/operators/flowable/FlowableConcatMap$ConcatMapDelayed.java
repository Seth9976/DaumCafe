package io.reactivex.internal.operators.flowable;

import A7.o;
import F7.a;
import io.reactivex.internal.functions.N;
import java.util.concurrent.Callable;
import oe.b;
import oe.c;

final class FlowableConcatMap.ConcatMapDelayed extends FlowableConcatMap.BaseConcatMapSubscriber {
    final c downstream;
    private static final long serialVersionUID = -2945777694260521066L;
    final boolean veryEnd;

    public FlowableConcatMap.ConcatMapDelayed(c c0, o o0, int v, boolean z) {
        super(o0, v);
        this.downstream = c0;
        this.veryEnd = z;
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
        if(this.getAndIncrement() == 0) {
            while(true) {
                if(this.cancelled) {
                    return;
                }
                if(!this.active) {
                    boolean z = this.done;
                    if(z && !this.veryEnd && ((Throwable)this.errors.get()) != null) {
                        Throwable throwable0 = this.errors.terminate();
                        this.downstream.onError(throwable0);
                        return;
                    }
                    try {
                        object0 = this.queue.poll();
                    }
                    catch(Throwable throwable1) {
                        io.reactivex.exceptions.c.throwIfFatal(throwable1);
                        this.upstream.cancel();
                        this.errors.addThrowable(throwable1);
                        Throwable throwable2 = this.errors.terminate();
                        this.downstream.onError(throwable2);
                        return;
                    }
                    if(z && object0 == null) {
                        Throwable throwable3 = this.errors.terminate();
                        if(throwable3 != null) {
                            this.downstream.onError(throwable3);
                            return;
                        }
                        this.downstream.onComplete();
                        return;
                    }
                    if(object0 != null) {
                        try {
                            b0 = (b)N.requireNonNull(this.mapper.apply(object0), "The mapper returned a null Publisher");
                        }
                        catch(Throwable throwable4) {
                            io.reactivex.exceptions.c.throwIfFatal(throwable4);
                            this.upstream.cancel();
                            this.errors.addThrowable(throwable4);
                            Throwable throwable5 = this.errors.terminate();
                            this.downstream.onError(throwable5);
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
                            }
                            catch(Throwable throwable6) {
                                io.reactivex.exceptions.c.throwIfFatal(throwable6);
                                this.errors.addThrowable(throwable6);
                                if(!this.veryEnd) {
                                    this.upstream.cancel();
                                    Throwable throwable7 = this.errors.terminate();
                                    this.downstream.onError(throwable7);
                                    return;
                                }
                                object1 = null;
                            }
                            if(object1 == null) {
                                continue;
                            }
                            if(this.inner.isUnbounded()) {
                                this.downstream.onNext(object1);
                                continue;
                            }
                            else {
                                this.active = true;
                                FlowableConcatMap.SimpleScalarSubscription flowableConcatMap$SimpleScalarSubscription0 = new FlowableConcatMap.SimpleScalarSubscription(object1, this.inner);
                                this.inner.setSubscription(flowableConcatMap$SimpleScalarSubscription0);
                                goto label_65;
                            }
                            goto label_63;
                        }
                        else {
                        label_63:
                            this.active = true;
                            b0.subscribe(this.inner);
                        }
                    }
                }
            label_65:
                if(this.decrementAndGet() == 0) {
                    break;
                }
            }
        }
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableConcatMap$BaseConcatMapSubscriber
    public void innerError(Throwable throwable0) {
        if(this.errors.addThrowable(throwable0)) {
            if(!this.veryEnd) {
                this.upstream.cancel();
                this.done = true;
            }
            this.active = false;
            this.drain();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableConcatMap$BaseConcatMapSubscriber
    public void innerNext(Object object0) {
        this.downstream.onNext(object0);
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableConcatMap$BaseConcatMapSubscriber
    public void onError(Throwable throwable0) {
        if(this.errors.addThrowable(throwable0)) {
            this.done = true;
            this.drain();
            return;
        }
        a.onError(throwable0);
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

