package io.reactivex.processors;

import io.reactivex.internal.functions.N;
import java.lang.reflect.Array;
import java.util.ArrayList;
import oe.c;

public final class i implements f {
    public final ArrayList a;
    public Throwable b;
    public volatile boolean c;
    public volatile int d;

    public i(int v) {
        super();
        this.a = new ArrayList(N.verifyPositive(v, "capacityHint"));
    }

    @Override  // io.reactivex.processors.f
    public void complete() {
        this.c = true;
    }

    @Override  // io.reactivex.processors.f
    public void error(Throwable throwable0) {
        this.b = throwable0;
        this.c = true;
    }

    @Override  // io.reactivex.processors.f
    public Throwable getError() {
        return this.b;
    }

    @Override  // io.reactivex.processors.f
    public Object getValue() {
        return this.d == 0 ? null : this.a.get(this.d - 1);
    }

    @Override  // io.reactivex.processors.f
    public Object[] getValues(Object[] arr_object) {
        int v = this.d;
        if(v == 0) {
            if(arr_object.length != 0) {
                arr_object[0] = null;
            }
            return arr_object;
        }
        ArrayList arrayList0 = this.a;
        if(arr_object.length < v) {
            arr_object = (Object[])Array.newInstance(arr_object.getClass().getComponentType(), v);
        }
        for(int v1 = 0; v1 < v; ++v1) {
            arr_object[v1] = arrayList0.get(v1);
        }
        if(arr_object.length > v) {
            arr_object[v] = null;
        }
        return arr_object;
    }

    @Override  // io.reactivex.processors.f
    public boolean isDone() {
        return this.c;
    }

    @Override  // io.reactivex.processors.f
    public void next(Object object0) {
        this.a.add(object0);
        ++this.d;
    }

    @Override  // io.reactivex.processors.f
    public void replay(ReplayProcessor.ReplaySubscription replayProcessor$ReplaySubscription0) {
        int v;
        if(replayProcessor$ReplaySubscription0.getAndIncrement() != 0) {
            return;
        }
        ArrayList arrayList0 = this.a;
        c c0 = replayProcessor$ReplaySubscription0.downstream;
        Integer integer0 = (Integer)replayProcessor$ReplaySubscription0.index;
        if(integer0 == null) {
            v = 0;
            replayProcessor$ReplaySubscription0.index = 0;
        }
        else {
            v = (int)integer0;
        }
        long v1 = replayProcessor$ReplaySubscription0.emitted;
        int v2 = 1;
        do {
            long v3 = replayProcessor$ReplaySubscription0.requested.get();
            int v4;
            while((v4 = Long.compare(v1, v3)) != 0) {
                if(replayProcessor$ReplaySubscription0.cancelled) {
                    replayProcessor$ReplaySubscription0.index = null;
                    return;
                }
                int v5 = this.d;
                if(this.c && v == v5) {
                    replayProcessor$ReplaySubscription0.index = null;
                    replayProcessor$ReplaySubscription0.cancelled = true;
                    Throwable throwable0 = this.b;
                    if(throwable0 == null) {
                        c0.onComplete();
                        return;
                    }
                    c0.onError(throwable0);
                    return;
                }
                if(v == v5) {
                    break;
                }
                c0.onNext(arrayList0.get(v));
                ++v;
                ++v1;
            }
            if(v4 == 0) {
                if(replayProcessor$ReplaySubscription0.cancelled) {
                    replayProcessor$ReplaySubscription0.index = null;
                    return;
                }
                if(this.c && v == this.d) {
                    replayProcessor$ReplaySubscription0.index = null;
                    replayProcessor$ReplaySubscription0.cancelled = true;
                    Throwable throwable1 = this.b;
                    if(throwable1 == null) {
                        c0.onComplete();
                        return;
                    }
                    c0.onError(throwable1);
                    return;
                }
            }
            replayProcessor$ReplaySubscription0.index = v;
            replayProcessor$ReplaySubscription0.emitted = v1;
            v2 = replayProcessor$ReplaySubscription0.addAndGet(-v2);
        }
        while(v2 != 0);
    }

    @Override  // io.reactivex.processors.f
    public int size() {
        return this.d;
    }

    @Override  // io.reactivex.processors.f
    public void trimHead() {
    }
}

