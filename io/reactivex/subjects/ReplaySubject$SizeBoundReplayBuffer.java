package io.reactivex.subjects;

import io.reactivex.internal.functions.N;
import io.reactivex.internal.util.NotificationLite;
import java.lang.reflect.Array;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

final class ReplaySubject.SizeBoundReplayBuffer extends AtomicReference implements g {
    volatile boolean done;
    volatile ReplaySubject.Node head;
    final int maxSize;
    private static final long serialVersionUID = 0xF5F291FE2C1030BL;
    int size;
    ReplaySubject.Node tail;

    public ReplaySubject.SizeBoundReplayBuffer(int v) {
        super();
        this.maxSize = N.verifyPositive(v, "maxSize");
        ReplaySubject.Node replaySubject$Node0 = new ReplaySubject.Node(null);
        this.tail = replaySubject$Node0;
        this.head = replaySubject$Node0;
    }

    @Override  // io.reactivex.subjects.g
    public void add(Object object0) {
        ReplaySubject.Node replaySubject$Node0 = new ReplaySubject.Node(object0);
        ReplaySubject.Node replaySubject$Node1 = this.tail;
        this.tail = replaySubject$Node0;
        ++this.size;
        replaySubject$Node1.set(replaySubject$Node0);
        this.trim();
    }

    @Override  // io.reactivex.subjects.g
    public void addFinal(Object object0) {
        ReplaySubject.Node replaySubject$Node0 = new ReplaySubject.Node(object0);
        ReplaySubject.Node replaySubject$Node1 = this.tail;
        this.tail = replaySubject$Node0;
        ++this.size;
        replaySubject$Node1.lazySet(replaySubject$Node0);
        this.trimHead();
        this.done = true;
    }

    @Override  // io.reactivex.subjects.g
    public Object getValue() {
        ReplaySubject.Node replaySubject$Node0 = this.head;
        ReplaySubject.Node replaySubject$Node1 = null;
        ReplaySubject.Node replaySubject$Node2;
        while((replaySubject$Node2 = (ReplaySubject.Node)replaySubject$Node0.get()) != null) {
            replaySubject$Node1 = replaySubject$Node0;
            replaySubject$Node0 = replaySubject$Node2;
        }
        Object object0 = replaySubject$Node0.value;
        if(object0 == null) {
            return null;
        }
        return NotificationLite.isComplete(object0) || NotificationLite.isError(object0) ? replaySubject$Node1.value : object0;
    }

    @Override  // io.reactivex.subjects.g
    public Object[] getValues(Object[] arr_object) {
        ReplaySubject.Node replaySubject$Node0 = this.head;
        int v = this.size();
        if(v != 0) {
            if(arr_object.length < v) {
                arr_object = (Object[])Array.newInstance(arr_object.getClass().getComponentType(), v);
            }
            for(int v1 = 0; v1 != v; ++v1) {
                replaySubject$Node0 = (ReplaySubject.Node)replaySubject$Node0.get();
                arr_object[v1] = replaySubject$Node0.value;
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
        if(replaySubject$ReplayDisposable0.getAndIncrement() != 0) {
            return;
        }
        H h0 = replaySubject$ReplayDisposable0.downstream;
        ReplaySubject.Node replaySubject$Node0 = (ReplaySubject.Node)replaySubject$ReplayDisposable0.index;
        if(replaySubject$Node0 == null) {
            replaySubject$Node0 = this.head;
        }
        int v = 1;
        while(true) {
            if(replaySubject$ReplayDisposable0.cancelled) {
                replaySubject$ReplayDisposable0.index = null;
                return;
            }
            ReplaySubject.Node replaySubject$Node1 = (ReplaySubject.Node)replaySubject$Node0.get();
            if(replaySubject$Node1 == null) {
                if(replaySubject$Node0.get() != null) {
                    continue;
                }
                replaySubject$ReplayDisposable0.index = replaySubject$Node0;
                v = replaySubject$ReplayDisposable0.addAndGet(-v);
                if(v != 0) {
                    continue;
                }
                return;
            }
            Object object0 = replaySubject$Node1.value;
            if(this.done && replaySubject$Node1.get() == null) {
                if(NotificationLite.isComplete(object0)) {
                    h0.onComplete();
                }
                else {
                    h0.onError(NotificationLite.getError(object0));
                }
                replaySubject$ReplayDisposable0.index = null;
                replaySubject$ReplayDisposable0.cancelled = true;
                return;
            }
            h0.onNext(object0);
            replaySubject$Node0 = replaySubject$Node1;
        }
    }

    @Override  // io.reactivex.subjects.g
    public int size() {
        ReplaySubject.Node replaySubject$Node0 = this.head;
        int v = 0;
        while(v != 0x7FFFFFFF) {
            ReplaySubject.Node replaySubject$Node1 = (ReplaySubject.Node)replaySubject$Node0.get();
            if(replaySubject$Node1 == null) {
                return !NotificationLite.isComplete(replaySubject$Node0.value) && !NotificationLite.isError(replaySubject$Node0.value) ? v : v - 1;
            }
            ++v;
            replaySubject$Node0 = replaySubject$Node1;
        }
        return 0x7FFFFFFF;
    }

    public void trim() {
        int v = this.size;
        if(v > this.maxSize) {
            this.size = v - 1;
            this.head = (ReplaySubject.Node)this.head.get();
        }
    }

    @Override  // io.reactivex.subjects.g
    public void trimHead() {
        ReplaySubject.Node replaySubject$Node0 = this.head;
        if(replaySubject$Node0.value != null) {
            ReplaySubject.Node replaySubject$Node1 = new ReplaySubject.Node(null);
            replaySubject$Node1.lazySet(replaySubject$Node0.get());
            this.head = replaySubject$Node1;
        }
    }
}

