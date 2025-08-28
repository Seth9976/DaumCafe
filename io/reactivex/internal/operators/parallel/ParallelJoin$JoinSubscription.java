package io.reactivex.internal.operators.parallel;

import C7.n;
import F7.a;
import io.reactivex.exceptions.MissingBackpressureException;
import oe.c;

final class ParallelJoin.JoinSubscription extends ParallelJoin.JoinSubscriptionBase {
    private static final long serialVersionUID = 0x579A0F4F7E6BD483L;

    public ParallelJoin.JoinSubscription(c c0, int v, int v1) {
        super(c0, v, v1);
    }

    @Override  // io.reactivex.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
    public void drain() {
        if(this.getAndIncrement() != 0) {
            return;
        }
        this.drainLoop();
    }

    public void drainLoop() {
        ParallelJoin.JoinInnerSubscriber[] arr_parallelJoin$JoinInnerSubscriber = this.subscribers;
        c c0 = this.downstream;
        int v = 1;
        while(true) {
            long v1 = this.requested.get();
            long v2 = 0L;
        alab1:
            while(v2 != v1) {
                if(this.cancelled) {
                    this.cleanup();
                    return;
                }
                Throwable throwable0 = (Throwable)this.errors.get();
                if(throwable0 != null) {
                    this.cleanup();
                    c0.onError(throwable0);
                    return;
                }
                boolean z = this.done.get() == 0;
                boolean z1 = true;
                for(int v3 = 0; v3 < arr_parallelJoin$JoinInnerSubscriber.length; ++v3) {
                    ParallelJoin.JoinInnerSubscriber parallelJoin$JoinInnerSubscriber0 = arr_parallelJoin$JoinInnerSubscriber[v3];
                    n n0 = parallelJoin$JoinInnerSubscriber0.queue;
                    if(n0 != null) {
                        Object object0 = n0.poll();
                        if(object0 != null) {
                            c0.onNext(object0);
                            parallelJoin$JoinInnerSubscriber0.requestOne();
                            ++v2;
                            if(v2 == v1) {
                                break alab1;
                            }
                            else {
                                z1 = false;
                            }
                        }
                    }
                }
                if(z && z1) {
                    c0.onComplete();
                    return;
                }
                if(z1) {
                    break;
                }
            }
            if(v2 == v1) {
                if(this.cancelled) {
                    this.cleanup();
                    return;
                }
                Throwable throwable1 = (Throwable)this.errors.get();
                if(throwable1 != null) {
                    this.cleanup();
                    c0.onError(throwable1);
                    return;
                }
                boolean z2 = this.done.get() == 0;
                int v4 = 0;
                while(true) {
                    boolean z3 = true;
                    if(v4 < arr_parallelJoin$JoinInnerSubscriber.length) {
                        n n1 = arr_parallelJoin$JoinInnerSubscriber[v4].queue;
                        if(n1 == null || n1.isEmpty()) {
                            ++v4;
                            continue;
                        }
                        else {
                            z3 = false;
                        }
                    }
                    break;
                }
                if(z2 && z3) {
                    c0.onComplete();
                    return;
                }
            }
            if(v2 != 0L && v1 != 0x7FFFFFFFFFFFFFFFL) {
                this.requested.addAndGet(-v2);
            }
            int v5 = this.get();
            if(v5 == v) {
                v5 = this.addAndGet(-v);
                if(v5 == 0) {
                    return;
                }
            }
            v = v5;
        }
    }

    @Override  // io.reactivex.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
    public void onComplete() {
        this.done.decrementAndGet();
        this.drain();
    }

    @Override  // io.reactivex.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
    public void onError(Throwable throwable0) {
        if(this.errors.compareAndSet(null, throwable0)) {
            this.cancelAll();
            this.drain();
            return;
        }
        if(throwable0 != this.errors.get()) {
            a.onError(throwable0);
        }
    }

    @Override  // io.reactivex.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
    public void onNext(ParallelJoin.JoinInnerSubscriber parallelJoin$JoinInnerSubscriber0, Object object0) {
        if(this.get() != 0 || !this.compareAndSet(0, 1)) {
            if(!parallelJoin$JoinInnerSubscriber0.getQueue().offer(object0)) {
                this.cancelAll();
                this.onError(new MissingBackpressureException("Queue full?!"));
                return;
            }
            if(this.getAndIncrement() != 0) {
                return;
            }
        }
        else {
            if(this.requested.get() != 0L) {
                this.downstream.onNext(object0);
                if(this.requested.get() != 0x7FFFFFFFFFFFFFFFL) {
                    this.requested.decrementAndGet();
                }
                parallelJoin$JoinInnerSubscriber0.request(1L);
            }
            else if(!parallelJoin$JoinInnerSubscriber0.getQueue().offer(object0)) {
                this.cancelAll();
                MissingBackpressureException missingBackpressureException0 = new MissingBackpressureException("Queue full?!");
                if(this.errors.compareAndSet(null, missingBackpressureException0)) {
                    this.downstream.onError(missingBackpressureException0);
                    return;
                }
                a.onError(missingBackpressureException0);
                return;
            }
            if(this.decrementAndGet() == 0) {
                return;
            }
        }
        this.drainLoop();
    }
}

