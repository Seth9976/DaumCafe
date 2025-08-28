package io.reactivex.subjects;

import io.reactivex.internal.functions.N;
import io.reactivex.internal.util.NotificationLite;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

final class ReplaySubject.UnboundedReplayBuffer extends AtomicReference implements g {
    final List buffer;
    volatile boolean done;
    private static final long serialVersionUID = 0xF5D0BF9738C41B4DL;
    volatile int size;

    public ReplaySubject.UnboundedReplayBuffer(int v) {
        super();
        this.buffer = new ArrayList(N.verifyPositive(v, "capacityHint"));
    }

    @Override  // io.reactivex.subjects.g
    public void add(Object object0) {
        this.buffer.add(object0);
        ++this.size;
    }

    @Override  // io.reactivex.subjects.g
    public void addFinal(Object object0) {
        this.buffer.add(object0);
        ++this.size;
        this.done = true;
    }

    @Override  // io.reactivex.subjects.g
    public Object getValue() {
        int v = this.size;
        if(v != 0) {
            List list0 = this.buffer;
            Object object0 = list0.get(v - 1);
            if(!NotificationLite.isComplete(object0) && !NotificationLite.isError(object0)) {
                return object0;
            }
            return v == 1 ? null : list0.get(v - 2);
        }
        return null;
    }

    @Override  // io.reactivex.subjects.g
    public Object[] getValues(Object[] arr_object) {
        int v = this.size;
        if(v == 0) {
            if(arr_object.length != 0) {
                arr_object[0] = null;
            }
            return arr_object;
        }
        List list0 = this.buffer;
        Object object0 = list0.get(v - 1);
        if(NotificationLite.isComplete(object0) || NotificationLite.isError(object0)) {
            --v;
            if(v == 0) {
                if(arr_object.length != 0) {
                    arr_object[0] = null;
                }
                return arr_object;
            }
        }
        if(arr_object.length < v) {
            arr_object = (Object[])Array.newInstance(arr_object.getClass().getComponentType(), v);
        }
        for(int v1 = 0; v1 < v; ++v1) {
            arr_object[v1] = list0.get(v1);
        }
        if(arr_object.length > v) {
            arr_object[v] = null;
        }
        return arr_object;
    }

    @Override  // io.reactivex.subjects.g
    public void replay(ReplaySubject.ReplayDisposable replaySubject$ReplayDisposable0) {
        int v;
        if(replaySubject$ReplayDisposable0.getAndIncrement() != 0) {
            return;
        }
        List list0 = this.buffer;
        H h0 = replaySubject$ReplayDisposable0.downstream;
        Integer integer0 = (Integer)replaySubject$ReplayDisposable0.index;
        if(integer0 == null) {
            v = 0;
            replaySubject$ReplayDisposable0.index = 0;
        }
        else {
            v = (int)integer0;
        }
        int v1 = 1;
        while(true) {
            if(replaySubject$ReplayDisposable0.cancelled) {
                replaySubject$ReplayDisposable0.index = null;
                return;
            }
            int v2 = this.size;
            while(v2 != v) {
                if(replaySubject$ReplayDisposable0.cancelled) {
                    replaySubject$ReplayDisposable0.index = null;
                    return;
                }
                Object object0 = list0.get(v);
                if(this.done && v + 1 == v2) {
                    v2 = this.size;
                    if(v + 1 == v2) {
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
                }
                h0.onNext(object0);
                ++v;
            }
            if(v == this.size) {
                replaySubject$ReplayDisposable0.index = v;
                v1 = replaySubject$ReplayDisposable0.addAndGet(-v1);
                if(v1 == 0) {
                    break;
                }
            }
        }
    }

    @Override  // io.reactivex.subjects.g
    public int size() {
        int v = this.size;
        if(v != 0) {
            Object object0 = this.buffer.get(v - 1);
            return NotificationLite.isComplete(object0) || NotificationLite.isError(object0) ? v - 1 : v;
        }
        return 0;
    }

    @Override  // io.reactivex.subjects.g
    public void trimHead() {
    }
}

