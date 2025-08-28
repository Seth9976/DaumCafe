package io.reactivex.internal.operators.flowable;

import A7.o;
import io.reactivex.internal.util.EmptyComponent;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import oe.c;
import v7.j;

public final class i1 extends a {
    public final o d;
    public final o e;
    public final int f;
    public final boolean g;
    public final o h;

    public i1(j j0, o o0, o o1, int v, boolean z, o o2) {
        super(j0);
        this.d = o0;
        this.e = o1;
        this.f = v;
        this.g = z;
        this.h = o2;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        ConcurrentLinkedQueue concurrentLinkedQueue0;
        Map map0;
        try {
            o o0 = this.h;
            if(o0 == null) {
                map0 = new ConcurrentHashMap();
                concurrentLinkedQueue0 = null;
            }
            else {
                concurrentLinkedQueue0 = new ConcurrentLinkedQueue();
                map0 = (Map)o0.apply(new g1(concurrentLinkedQueue0));
            }
        }
        catch(Exception exception0) {
            io.reactivex.exceptions.c.throwIfFatal(exception0);
            c0.onSubscribe(EmptyComponent.INSTANCE);
            c0.onError(exception0);
            return;
        }
        FlowableGroupBy.GroupBySubscriber flowableGroupBy$GroupBySubscriber0 = new FlowableGroupBy.GroupBySubscriber(c0, this.d, this.e, this.f, this.g, map0, concurrentLinkedQueue0);
        this.c.subscribe(flowableGroupBy$GroupBySubscriber0);
    }
}

