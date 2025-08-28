package io.reactivex.processors;

import io.reactivex.internal.functions.N;
import java.lang.reflect.Array;
import java.util.concurrent.TimeUnit;
import oe.c;
import v7.M;

public final class g implements f {
    public final int a;
    public final long b;
    public final TimeUnit c;
    public final M d;
    public int e;
    public volatile ReplayProcessor.TimedNode f;
    public ReplayProcessor.TimedNode g;
    public Throwable h;
    public volatile boolean i;

    public g(int v, long v1, TimeUnit timeUnit0, M m0) {
        super();
        this.a = N.verifyPositive(v, "maxSize");
        this.b = N.verifyPositive(v1, "maxAge");
        this.c = (TimeUnit)N.requireNonNull(timeUnit0, "unit is null");
        this.d = (M)N.requireNonNull(m0, "scheduler is null");
        ReplayProcessor.TimedNode replayProcessor$TimedNode0 = new ReplayProcessor.TimedNode(null, 0L);
        this.g = replayProcessor$TimedNode0;
        this.f = replayProcessor$TimedNode0;
    }

    public final ReplayProcessor.TimedNode a() {
        ReplayProcessor.TimedNode replayProcessor$TimedNode2;
        ReplayProcessor.TimedNode replayProcessor$TimedNode0 = this.f;
        long v = this.d.now(this.c) - this.b;
        for(ReplayProcessor.TimedNode replayProcessor$TimedNode1 = (ReplayProcessor.TimedNode)replayProcessor$TimedNode0.get(); true; replayProcessor$TimedNode1 = (ReplayProcessor.TimedNode)replayProcessor$TimedNode0.get()) {
            replayProcessor$TimedNode2 = replayProcessor$TimedNode0;
            replayProcessor$TimedNode0 = replayProcessor$TimedNode1;
            if(replayProcessor$TimedNode0 == null || replayProcessor$TimedNode0.time > v) {
                break;
            }
        }
        return replayProcessor$TimedNode2;
    }

    public final void b() {
        long v = this.d.now(this.c) - this.b;
        for(ReplayProcessor.TimedNode replayProcessor$TimedNode0 = this.f; true; replayProcessor$TimedNode0 = replayProcessor$TimedNode1) {
            ReplayProcessor.TimedNode replayProcessor$TimedNode1 = (ReplayProcessor.TimedNode)replayProcessor$TimedNode0.get();
            if(replayProcessor$TimedNode1 == null) {
                if(replayProcessor$TimedNode0.value != null) {
                    this.f = new ReplayProcessor.TimedNode(null, 0L);
                    return;
                }
                this.f = replayProcessor$TimedNode0;
                return;
            }
            if(replayProcessor$TimedNode1.time > v) {
                if(replayProcessor$TimedNode0.value != null) {
                    ReplayProcessor.TimedNode replayProcessor$TimedNode2 = new ReplayProcessor.TimedNode(null, 0L);
                    replayProcessor$TimedNode2.lazySet(replayProcessor$TimedNode0.get());
                    this.f = replayProcessor$TimedNode2;
                    return;
                }
                this.f = replayProcessor$TimedNode0;
                return;
            }
        }
    }

    @Override  // io.reactivex.processors.f
    public void complete() {
        this.b();
        this.i = true;
    }

    @Override  // io.reactivex.processors.f
    public void error(Throwable throwable0) {
        this.b();
        this.h = throwable0;
        this.i = true;
    }

    @Override  // io.reactivex.processors.f
    public Throwable getError() {
        return this.h;
    }

    @Override  // io.reactivex.processors.f
    public Object getValue() {
        ReplayProcessor.TimedNode replayProcessor$TimedNode0 = this.f;
        ReplayProcessor.TimedNode replayProcessor$TimedNode1;
        while((replayProcessor$TimedNode1 = (ReplayProcessor.TimedNode)replayProcessor$TimedNode0.get()) != null) {
            replayProcessor$TimedNode0 = replayProcessor$TimedNode1;
        }
        long v = this.d.now(this.c);
        return replayProcessor$TimedNode0.time >= v - this.b ? replayProcessor$TimedNode0.value : null;
    }

    @Override  // io.reactivex.processors.f
    public Object[] getValues(Object[] arr_object) {
        ReplayProcessor.TimedNode replayProcessor$TimedNode0 = this.a();
        ReplayProcessor.TimedNode replayProcessor$TimedNode1 = replayProcessor$TimedNode0;
        int v1;
        for(v1 = 0; v1 != 0x7FFFFFFF; ++v1) {
            replayProcessor$TimedNode1 = (ReplayProcessor.TimedNode)replayProcessor$TimedNode1.get();
            if(replayProcessor$TimedNode1 == null) {
                break;
            }
        }
        if(v1 != 0) {
            if(arr_object.length < v1) {
                arr_object = (Object[])Array.newInstance(arr_object.getClass().getComponentType(), v1);
            }
            for(int v = 0; v != v1; ++v) {
                replayProcessor$TimedNode0 = (ReplayProcessor.TimedNode)replayProcessor$TimedNode0.get();
                arr_object[v] = replayProcessor$TimedNode0.value;
            }
            if(arr_object.length > v1) {
                arr_object[v1] = null;
            }
        }
        else if(arr_object.length != 0) {
            arr_object[0] = null;
            return arr_object;
        }
        return arr_object;
    }

    @Override  // io.reactivex.processors.f
    public boolean isDone() {
        return this.i;
    }

    @Override  // io.reactivex.processors.f
    public void next(Object object0) {
        ReplayProcessor.TimedNode replayProcessor$TimedNode0 = new ReplayProcessor.TimedNode(object0, this.d.now(this.c));
        ReplayProcessor.TimedNode replayProcessor$TimedNode1 = this.g;
        this.g = replayProcessor$TimedNode0;
        ++this.e;
        replayProcessor$TimedNode1.set(replayProcessor$TimedNode0);
        int v = this.e;
        if(v > this.a) {
            this.e = v - 1;
            this.f = (ReplayProcessor.TimedNode)this.f.get();
        }
        long v1 = this.d.now(this.c) - this.b;
        for(ReplayProcessor.TimedNode replayProcessor$TimedNode2 = this.f; true; replayProcessor$TimedNode2 = replayProcessor$TimedNode3) {
            if(this.e <= 1) {
                this.f = replayProcessor$TimedNode2;
                return;
            }
            ReplayProcessor.TimedNode replayProcessor$TimedNode3 = (ReplayProcessor.TimedNode)replayProcessor$TimedNode2.get();
            if(replayProcessor$TimedNode3 == null) {
                this.f = replayProcessor$TimedNode2;
                return;
            }
            if(replayProcessor$TimedNode3.time > v1) {
                this.f = replayProcessor$TimedNode2;
                return;
            }
            --this.e;
        }
    }

    @Override  // io.reactivex.processors.f
    public void replay(ReplayProcessor.ReplaySubscription replayProcessor$ReplaySubscription0) {
        if(replayProcessor$ReplaySubscription0.getAndIncrement() != 0) {
            return;
        }
        c c0 = replayProcessor$ReplaySubscription0.downstream;
        ReplayProcessor.TimedNode replayProcessor$TimedNode0 = (ReplayProcessor.TimedNode)replayProcessor$ReplaySubscription0.index;
        if(replayProcessor$TimedNode0 == null) {
            replayProcessor$TimedNode0 = this.a();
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
                boolean z = this.i;
                ReplayProcessor.TimedNode replayProcessor$TimedNode1 = (ReplayProcessor.TimedNode)replayProcessor$TimedNode0.get();
                if(z && replayProcessor$TimedNode1 == null) {
                    replayProcessor$ReplaySubscription0.index = null;
                    replayProcessor$ReplaySubscription0.cancelled = true;
                    Throwable throwable0 = this.h;
                    if(throwable0 == null) {
                        c0.onComplete();
                        return;
                    }
                    c0.onError(throwable0);
                    return;
                }
                if(replayProcessor$TimedNode1 == null) {
                    break;
                }
                c0.onNext(replayProcessor$TimedNode1.value);
                ++v;
                replayProcessor$TimedNode0 = replayProcessor$TimedNode1;
            }
            if(v3 == 0) {
                if(replayProcessor$ReplaySubscription0.cancelled) {
                    replayProcessor$ReplaySubscription0.index = null;
                    return;
                }
                if(this.i && replayProcessor$TimedNode0.get() == null) {
                    replayProcessor$ReplaySubscription0.index = null;
                    replayProcessor$ReplaySubscription0.cancelled = true;
                    Throwable throwable1 = this.h;
                    if(throwable1 == null) {
                        c0.onComplete();
                        return;
                    }
                    c0.onError(throwable1);
                    return;
                }
            }
            replayProcessor$ReplaySubscription0.index = replayProcessor$TimedNode0;
            replayProcessor$ReplaySubscription0.emitted = v;
            v1 = replayProcessor$ReplaySubscription0.addAndGet(-v1);
        }
        while(v1 != 0);
    }

    @Override  // io.reactivex.processors.f
    public int size() {
        ReplayProcessor.TimedNode replayProcessor$TimedNode0 = this.a();
        int v;
        for(v = 0; v != 0x7FFFFFFF; ++v) {
            replayProcessor$TimedNode0 = (ReplayProcessor.TimedNode)replayProcessor$TimedNode0.get();
            if(replayProcessor$TimedNode0 == null) {
                break;
            }
        }
        return v;
    }

    @Override  // io.reactivex.processors.f
    public void trimHead() {
        if(this.f.value != null) {
            ReplayProcessor.TimedNode replayProcessor$TimedNode0 = new ReplayProcessor.TimedNode(null, 0L);
            replayProcessor$TimedNode0.lazySet(this.f.get());
            this.f = replayProcessor$TimedNode0;
        }
    }
}

