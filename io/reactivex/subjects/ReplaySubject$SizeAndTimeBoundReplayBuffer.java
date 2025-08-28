package io.reactivex.subjects;

import io.reactivex.internal.functions.N;
import io.reactivex.internal.util.NotificationLite;
import java.lang.reflect.Array;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;
import v7.M;

final class ReplaySubject.SizeAndTimeBoundReplayBuffer extends AtomicReference implements g {
    volatile boolean done;
    volatile ReplaySubject.TimedNode head;
    final long maxAge;
    final int maxSize;
    final M scheduler;
    private static final long serialVersionUID = -8056260896137901749L;
    int size;
    ReplaySubject.TimedNode tail;
    final TimeUnit unit;

    public ReplaySubject.SizeAndTimeBoundReplayBuffer(int v, long v1, TimeUnit timeUnit0, M m0) {
        super();
        this.maxSize = N.verifyPositive(v, "maxSize");
        this.maxAge = N.verifyPositive(v1, "maxAge");
        this.unit = (TimeUnit)N.requireNonNull(timeUnit0, "unit is null");
        this.scheduler = (M)N.requireNonNull(m0, "scheduler is null");
        ReplaySubject.TimedNode replaySubject$TimedNode0 = new ReplaySubject.TimedNode(null, 0L);
        this.tail = replaySubject$TimedNode0;
        this.head = replaySubject$TimedNode0;
    }

    @Override  // io.reactivex.subjects.g
    public void add(Object object0) {
        ReplaySubject.TimedNode replaySubject$TimedNode0 = new ReplaySubject.TimedNode(object0, this.scheduler.now(this.unit));
        ReplaySubject.TimedNode replaySubject$TimedNode1 = this.tail;
        this.tail = replaySubject$TimedNode0;
        ++this.size;
        replaySubject$TimedNode1.set(replaySubject$TimedNode0);
        this.trim();
    }

    @Override  // io.reactivex.subjects.g
    public void addFinal(Object object0) {
        ReplaySubject.TimedNode replaySubject$TimedNode0 = new ReplaySubject.TimedNode(object0, 0x7FFFFFFFFFFFFFFFL);
        ReplaySubject.TimedNode replaySubject$TimedNode1 = this.tail;
        this.tail = replaySubject$TimedNode0;
        ++this.size;
        replaySubject$TimedNode1.lazySet(replaySubject$TimedNode0);
        this.trimFinal();
        this.done = true;
    }

    public ReplaySubject.TimedNode getHead() {
        ReplaySubject.TimedNode replaySubject$TimedNode2;
        ReplaySubject.TimedNode replaySubject$TimedNode0 = this.head;
        long v = this.scheduler.now(this.unit) - this.maxAge;
        for(ReplaySubject.TimedNode replaySubject$TimedNode1 = (ReplaySubject.TimedNode)replaySubject$TimedNode0.get(); true; replaySubject$TimedNode1 = (ReplaySubject.TimedNode)replaySubject$TimedNode0.get()) {
            replaySubject$TimedNode2 = replaySubject$TimedNode0;
            replaySubject$TimedNode0 = replaySubject$TimedNode1;
            if(replaySubject$TimedNode0 == null || replaySubject$TimedNode0.time > v) {
                break;
            }
        }
        return replaySubject$TimedNode2;
    }

    @Override  // io.reactivex.subjects.g
    public Object getValue() {
        ReplaySubject.TimedNode replaySubject$TimedNode0 = this.head;
        ReplaySubject.TimedNode replaySubject$TimedNode1 = null;
        ReplaySubject.TimedNode replaySubject$TimedNode2;
        while((replaySubject$TimedNode2 = (ReplaySubject.TimedNode)replaySubject$TimedNode0.get()) != null) {
            replaySubject$TimedNode1 = replaySubject$TimedNode0;
            replaySubject$TimedNode0 = replaySubject$TimedNode2;
        }
        long v = this.scheduler.now(this.unit);
        if(replaySubject$TimedNode0.time < v - this.maxAge) {
            return null;
        }
        Object object0 = replaySubject$TimedNode0.value;
        if(object0 == null) {
            return null;
        }
        return NotificationLite.isComplete(object0) || NotificationLite.isError(object0) ? replaySubject$TimedNode1.value : object0;
    }

    @Override  // io.reactivex.subjects.g
    public Object[] getValues(Object[] arr_object) {
        ReplaySubject.TimedNode replaySubject$TimedNode0 = this.getHead();
        int v = this.size(replaySubject$TimedNode0);
        if(v != 0) {
            if(arr_object.length < v) {
                arr_object = (Object[])Array.newInstance(arr_object.getClass().getComponentType(), v);
            }
            for(int v1 = 0; v1 != v; ++v1) {
                replaySubject$TimedNode0 = (ReplaySubject.TimedNode)replaySubject$TimedNode0.get();
                arr_object[v1] = replaySubject$TimedNode0.value;
            }
            if(arr_object.length > v) {
                arr_object[v] = null;
            }
        }
        else if(arr_object.length != 0) {
            arr_object[0] = null;
            return arr_object;
        }
        return arr_object;
    }

    @Override  // io.reactivex.subjects.g
    public void replay(ReplaySubject.ReplayDisposable replaySubject$ReplayDisposable0) {
        ReplaySubject.TimedNode replaySubject$TimedNode1;
        if(replaySubject$ReplayDisposable0.getAndIncrement() != 0) {
            return;
        }
        H h0 = replaySubject$ReplayDisposable0.downstream;
        ReplaySubject.TimedNode replaySubject$TimedNode0 = (ReplaySubject.TimedNode)replaySubject$ReplayDisposable0.index;
        if(replaySubject$TimedNode0 == null) {
            replaySubject$TimedNode0 = this.getHead();
        }
        int v = 1;
        while(true) {
            if(replaySubject$ReplayDisposable0.cancelled) {
                replaySubject$ReplayDisposable0.index = null;
                return;
            }
        label_10:
            if(replaySubject$ReplayDisposable0.cancelled) {
                replaySubject$ReplayDisposable0.index = null;
                return;
            }
            replaySubject$TimedNode1 = (ReplaySubject.TimedNode)replaySubject$TimedNode0.get();
            if(replaySubject$TimedNode1 != null) {
                break;
            }
            if(replaySubject$TimedNode0.get() != null) {
                continue;
            }
            replaySubject$ReplayDisposable0.index = replaySubject$TimedNode0;
            v = replaySubject$ReplayDisposable0.addAndGet(-v);
            if(v != 0) {
                continue;
            }
            return;
        }
        Object object0 = replaySubject$TimedNode1.value;
        if(!this.done || replaySubject$TimedNode1.get() != null) {
            h0.onNext(object0);
            replaySubject$TimedNode0 = replaySubject$TimedNode1;
            goto label_10;
        }
        if(NotificationLite.isComplete(object0)) {
            h0.onComplete();
        }
        else {
            h0.onError(NotificationLite.getError(object0));
        }
        replaySubject$ReplayDisposable0.index = null;
        replaySubject$ReplayDisposable0.cancelled = true;
    }

    @Override  // io.reactivex.subjects.g
    public int size() {
        return this.size(this.getHead());
    }

    public int size(ReplaySubject.TimedNode replaySubject$TimedNode0) {
        int v = 0;
        while(v != 0x7FFFFFFF) {
            ReplaySubject.TimedNode replaySubject$TimedNode1 = (ReplaySubject.TimedNode)replaySubject$TimedNode0.get();
            if(replaySubject$TimedNode1 == null) {
                return !NotificationLite.isComplete(replaySubject$TimedNode0.value) && !NotificationLite.isError(replaySubject$TimedNode0.value) ? v : v - 1;
            }
            ++v;
            replaySubject$TimedNode0 = replaySubject$TimedNode1;
        }
        return 0x7FFFFFFF;
    }

    public void trim() {
        int v = this.size;
        if(v > this.maxSize) {
            this.size = v - 1;
            this.head = (ReplaySubject.TimedNode)this.head.get();
        }
        long v1 = this.scheduler.now(this.unit) - this.maxAge;
        for(ReplaySubject.TimedNode replaySubject$TimedNode0 = this.head; true; replaySubject$TimedNode0 = replaySubject$TimedNode1) {
            if(this.size <= 1) {
                this.head = replaySubject$TimedNode0;
                return;
            }
            ReplaySubject.TimedNode replaySubject$TimedNode1 = (ReplaySubject.TimedNode)replaySubject$TimedNode0.get();
            if(replaySubject$TimedNode1 == null) {
                this.head = replaySubject$TimedNode0;
                return;
            }
            if(replaySubject$TimedNode1.time > v1) {
                this.head = replaySubject$TimedNode0;
                return;
            }
            --this.size;
        }
    }

    public void trimFinal() {
        long v = this.scheduler.now(this.unit) - this.maxAge;
        for(ReplaySubject.TimedNode replaySubject$TimedNode0 = this.head; true; replaySubject$TimedNode0 = replaySubject$TimedNode1) {
            ReplaySubject.TimedNode replaySubject$TimedNode1 = (ReplaySubject.TimedNode)replaySubject$TimedNode0.get();
            if(replaySubject$TimedNode1.get() == null) {
                if(replaySubject$TimedNode0.value != null) {
                    ReplaySubject.TimedNode replaySubject$TimedNode2 = new ReplaySubject.TimedNode(null, 0L);
                    replaySubject$TimedNode2.lazySet(replaySubject$TimedNode0.get());
                    this.head = replaySubject$TimedNode2;
                    return;
                }
                this.head = replaySubject$TimedNode0;
                return;
            }
            if(replaySubject$TimedNode1.time > v) {
                if(replaySubject$TimedNode0.value != null) {
                    ReplaySubject.TimedNode replaySubject$TimedNode3 = new ReplaySubject.TimedNode(null, 0L);
                    replaySubject$TimedNode3.lazySet(replaySubject$TimedNode0.get());
                    this.head = replaySubject$TimedNode3;
                    return;
                }
                this.head = replaySubject$TimedNode0;
                return;
            }
        }
    }

    @Override  // io.reactivex.subjects.g
    public void trimHead() {
        ReplaySubject.TimedNode replaySubject$TimedNode0 = this.head;
        if(replaySubject$TimedNode0.value != null) {
            ReplaySubject.TimedNode replaySubject$TimedNode1 = new ReplaySubject.TimedNode(null, 0L);
            replaySubject$TimedNode1.lazySet(replaySubject$TimedNode0.get());
            this.head = replaySubject$TimedNode1;
        }
    }
}

