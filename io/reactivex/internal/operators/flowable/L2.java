package io.reactivex.internal.operators.flowable;

import A7.g;
import C7.h;
import io.reactivex.exceptions.c;
import java.util.concurrent.atomic.AtomicReference;
import oe.b;
import v7.j;
import z7.a;

public final class l2 extends a implements h, n2 {
    public final j c;
    public final AtomicReference d;
    public final int e;
    public final k2 f;

    public l2(k2 k20, j j0, AtomicReference atomicReference0, int v) {
        super();
        this.f = k20;
        this.c = j0;
        this.d = atomicReference0;
        this.e = v;
    }

    @Override  // z7.a
    public void connect(g g0) {
        FlowablePublish.PublishSubscriber flowablePublish$PublishSubscriber0;
        while(true) {
            AtomicReference atomicReference0 = this.d;
            flowablePublish$PublishSubscriber0 = (FlowablePublish.PublishSubscriber)atomicReference0.get();
            if(flowablePublish$PublishSubscriber0 != null && !flowablePublish$PublishSubscriber0.isDisposed()) {
                break;
            }
            FlowablePublish.PublishSubscriber flowablePublish$PublishSubscriber1 = new FlowablePublish.PublishSubscriber(atomicReference0, this.e);
        label_4:
            if(atomicReference0.compareAndSet(flowablePublish$PublishSubscriber0, flowablePublish$PublishSubscriber1)) {
                flowablePublish$PublishSubscriber0 = flowablePublish$PublishSubscriber1;
                break;
            }
            if(atomicReference0.get() != flowablePublish$PublishSubscriber0) {
                continue;
            }
            if(false) {
                break;
            }
            goto label_4;
        }
        boolean z = !flowablePublish$PublishSubscriber0.shouldConnect.get() && flowablePublish$PublishSubscriber0.shouldConnect.compareAndSet(false, true);
        try {
            g0.accept(flowablePublish$PublishSubscriber0);
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            throw io.reactivex.internal.util.h.wrapOrThrow(throwable0);
        }
        if(z) {
            this.c.subscribe(flowablePublish$PublishSubscriber0);
        }
    }

    public static a create(j j0, int v) {
        AtomicReference atomicReference0 = new AtomicReference();
        return F7.a.onAssembly(new l2(new k2(atomicReference0, v), j0, atomicReference0, v));
    }

    @Override  // io.reactivex.internal.operators.flowable.n2
    public int publishBufferSize() {
        return this.e;
    }

    @Override  // io.reactivex.internal.operators.flowable.n2
    public b publishSource() {
        return this.c;
    }

    @Override  // C7.h
    public b source() {
        return this.c;
    }

    @Override  // v7.j
    public final void subscribeActual(oe.c c0) {
        this.f.subscribe(c0);
    }
}

