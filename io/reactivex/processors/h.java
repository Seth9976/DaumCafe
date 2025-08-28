package io.reactivex.processors;

import io.reactivex.internal.functions.N;
import java.lang.reflect.Array;
import oe.c;

public final class h implements f {
    public final int a;
    public int b;
    public volatile ReplayProcessor.Node c;
    public ReplayProcessor.Node d;
    public Throwable e;
    public volatile boolean f;

    public h(int v) {
        super();
        this.a = N.verifyPositive(v, "maxSize");
        ReplayProcessor.Node replayProcessor$Node0 = new ReplayProcessor.Node(null);
        this.d = replayProcessor$Node0;
        this.c = replayProcessor$Node0;
    }

    @Override  // io.reactivex.processors.f
    public void complete() {
        this.trimHead();
        this.f = true;
    }

    @Override  // io.reactivex.processors.f
    public void error(Throwable throwable0) {
        this.e = throwable0;
        this.trimHead();
        this.f = true;
    }

    @Override  // io.reactivex.processors.f
    public Throwable getError() {
        return this.e;
    }

    @Override  // io.reactivex.processors.f
    public Object getValue() {
        ReplayProcessor.Node replayProcessor$Node0 = this.c;
        ReplayProcessor.Node replayProcessor$Node1;
        while((replayProcessor$Node1 = (ReplayProcessor.Node)replayProcessor$Node0.get()) != null) {
            replayProcessor$Node0 = replayProcessor$Node1;
        }
        return replayProcessor$Node0.value;
    }

    @Override  // io.reactivex.processors.f
    public Object[] getValues(Object[] arr_object) {
        ReplayProcessor.Node replayProcessor$Node0 = this.c;
        ReplayProcessor.Node replayProcessor$Node1 = replayProcessor$Node0;
        int v1;
        for(v1 = 0; true; ++v1) {
            replayProcessor$Node1 = (ReplayProcessor.Node)replayProcessor$Node1.get();
            if(replayProcessor$Node1 == null) {
                break;
            }
        }
        if(arr_object.length < v1) {
            arr_object = (Object[])Array.newInstance(arr_object.getClass().getComponentType(), v1);
        }
        for(int v = 0; v < v1; ++v) {
            replayProcessor$Node0 = (ReplayProcessor.Node)replayProcessor$Node0.get();
            arr_object[v] = replayProcessor$Node0.value;
        }
        if(arr_object.length > v1) {
            arr_object[v1] = null;
        }
        return arr_object;
    }

    @Override  // io.reactivex.processors.f
    public boolean isDone() {
        return this.f;
    }

    @Override  // io.reactivex.processors.f
    public void next(Object object0) {
        ReplayProcessor.Node replayProcessor$Node0 = new ReplayProcessor.Node(object0);
        ReplayProcessor.Node replayProcessor$Node1 = this.d;
        this.d = replayProcessor$Node0;
        ++this.b;
        replayProcessor$Node1.set(replayProcessor$Node0);
        int v = this.b;
        if(v > this.a) {
            this.b = v - 1;
            this.c = (ReplayProcessor.Node)this.c.get();
        }
    }

    @Override  // io.reactivex.processors.f
    public void replay(ReplayProcessor.ReplaySubscription replayProcessor$ReplaySubscription0) {
        if(replayProcessor$ReplaySubscription0.getAndIncrement() != 0) {
            return;
        }
        c c0 = replayProcessor$ReplaySubscription0.downstream;
        ReplayProcessor.Node replayProcessor$Node0 = (ReplayProcessor.Node)replayProcessor$ReplaySubscription0.index;
        if(replayProcessor$Node0 == null) {
            replayProcessor$Node0 = this.c;
        }
        long v = replayProcessor$ReplaySubscription0.emitted;
        int v1 = 1;
        do {
            long v2 = replayProcessor$ReplaySubscription0.requested.get();
            int v3;
            while((v3 = Long.compare(v, v2)) != 0) {
                if(replayProcessor$ReplaySubscription0.cancelled) {
                    replayProcessor$ReplaySubscription0.index = null;
                    return;
                }
                boolean z = this.f;
                ReplayProcessor.Node replayProcessor$Node1 = (ReplayProcessor.Node)replayProcessor$Node0.get();
                if(z && replayProcessor$Node1 == null) {
                    replayProcessor$ReplaySubscription0.index = null;
                    replayProcessor$ReplaySubscription0.cancelled = true;
                    Throwable throwable0 = this.e;
                    if(throwable0 == null) {
                        c0.onComplete();
                        return;
                    }
                    c0.onError(throwable0);
                    return;
                }
                if(replayProcessor$Node1 == null) {
                    break;
                }
                c0.onNext(replayProcessor$Node1.value);
                ++v;
                replayProcessor$Node0 = replayProcessor$Node1;
            }
            if(v3 == 0) {
                if(replayProcessor$ReplaySubscription0.cancelled) {
                    replayProcessor$ReplaySubscription0.index = null;
                    return;
                }
                if(this.f && replayProcessor$Node0.get() == null) {
                    replayProcessor$ReplaySubscription0.index = null;
                    replayProcessor$ReplaySubscription0.cancelled = true;
                    Throwable throwable1 = this.e;
                    if(throwable1 == null) {
                        c0.onComplete();
                        return;
                    }
                    c0.onError(throwable1);
                    return;
                }
            }
            replayProcessor$ReplaySubscription0.index = replayProcessor$Node0;
            replayProcessor$ReplaySubscription0.emitted = v;
            v1 = replayProcessor$ReplaySubscription0.addAndGet(-v1);
        }
        while(v1 != 0);
    }

    @Override  // io.reactivex.processors.f
    public int size() {
        ReplayProcessor.Node replayProcessor$Node0 = this.c;
        int v;
        for(v = 0; v != 0x7FFFFFFF; ++v) {
            replayProcessor$Node0 = (ReplayProcessor.Node)replayProcessor$Node0.get();
            if(replayProcessor$Node0 == null) {
                break;
            }
        }
        return v;
    }

    @Override  // io.reactivex.processors.f
    public void trimHead() {
        if(this.c.value != null) {
            ReplayProcessor.Node replayProcessor$Node0 = new ReplayProcessor.Node(null);
            replayProcessor$Node0.lazySet(this.c.get());
            this.c = replayProcessor$Node0;
        }
    }
}

