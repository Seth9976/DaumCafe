package io.reactivex.internal.operators.flowable;

import A7.g;
import B7.c;
import C7.h;
import java.util.concurrent.atomic.AtomicReference;
import oe.b;
import z7.a;

public final class m2 extends a implements c, h {
    public final b c;
    public final int d;
    public final AtomicReference e;

    public m2(b b0, int v) {
        super();
        this.c = b0;
        this.d = v;
        this.e = new AtomicReference();
    }

    @Override  // z7.a
    public void connect(g g0) {
        FlowablePublishAlt.PublishConnection flowablePublishAlt$PublishConnection0;
        while(true) {
            AtomicReference atomicReference0 = this.e;
            flowablePublishAlt$PublishConnection0 = (FlowablePublishAlt.PublishConnection)atomicReference0.get();
            if(flowablePublishAlt$PublishConnection0 != null && !flowablePublishAlt$PublishConnection0.isDisposed()) {
                break;
            }
            FlowablePublishAlt.PublishConnection flowablePublishAlt$PublishConnection1 = new FlowablePublishAlt.PublishConnection(atomicReference0, this.d);
        label_4:
            if(atomicReference0.compareAndSet(flowablePublishAlt$PublishConnection0, flowablePublishAlt$PublishConnection1)) {
                flowablePublishAlt$PublishConnection0 = flowablePublishAlt$PublishConnection1;
                break;
            }
            if(atomicReference0.get() != flowablePublishAlt$PublishConnection0) {
                continue;
            }
            if(false) {
                break;
            }
            goto label_4;
        }
        boolean z = !flowablePublishAlt$PublishConnection0.connect.get() && flowablePublishAlt$PublishConnection0.connect.compareAndSet(false, true);
        try {
            g0.accept(flowablePublishAlt$PublishConnection0);
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            throw io.reactivex.internal.util.h.wrapOrThrow(throwable0);
        }
        if(z) {
            this.c.subscribe(flowablePublishAlt$PublishConnection0);
        }
    }

    public int publishBufferSize() {
        return this.d;
    }

    @Override  // B7.c
    public void resetIf(io.reactivex.disposables.b b0) {
        AtomicReference atomicReference0 = this.e;
        while(!atomicReference0.compareAndSet(((FlowablePublishAlt.PublishConnection)b0), null) && atomicReference0.get() == ((FlowablePublishAlt.PublishConnection)b0)) {
        }
    }

    @Override  // C7.h
    public b source() {
        return this.c;
    }

    @Override  // v7.j
    public final void subscribeActual(oe.c c0) {
        FlowablePublishAlt.PublishConnection flowablePublishAlt$PublishConnection0;
        while(true) {
            AtomicReference atomicReference0 = this.e;
            flowablePublishAlt$PublishConnection0 = (FlowablePublishAlt.PublishConnection)atomicReference0.get();
            if(flowablePublishAlt$PublishConnection0 != null) {
                break;
            }
            FlowablePublishAlt.PublishConnection flowablePublishAlt$PublishConnection1 = new FlowablePublishAlt.PublishConnection(atomicReference0, this.d);
        label_4:
            if(atomicReference0.compareAndSet(null, flowablePublishAlt$PublishConnection1)) {
                flowablePublishAlt$PublishConnection0 = flowablePublishAlt$PublishConnection1;
                break;
            }
            if(atomicReference0.get() != null) {
                continue;
            }
            if(false) {
                break;
            }
            goto label_4;
        }
        FlowablePublishAlt.InnerSubscription flowablePublishAlt$InnerSubscription0 = new FlowablePublishAlt.InnerSubscription(c0, flowablePublishAlt$PublishConnection0);
        c0.onSubscribe(flowablePublishAlt$InnerSubscription0);
        if(flowablePublishAlt$PublishConnection0.add(flowablePublishAlt$InnerSubscription0)) {
            if(flowablePublishAlt$InnerSubscription0.isCancelled()) {
                flowablePublishAlt$PublishConnection0.remove(flowablePublishAlt$InnerSubscription0);
                return;
            }
            flowablePublishAlt$PublishConnection0.drain();
            return;
        }
        Throwable throwable0 = flowablePublishAlt$PublishConnection0.error;
        if(throwable0 != null) {
            c0.onError(throwable0);
            return;
        }
        c0.onComplete();
    }
}

