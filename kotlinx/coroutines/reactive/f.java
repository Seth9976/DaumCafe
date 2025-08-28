package kotlinx.coroutines.reactive;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.L;
import kotlin.coroutines.m;
import kotlin.g;
import kotlin.r;
import kotlinx.coroutines.P;
import kotlinx.coroutines.a;
import kotlinx.coroutines.flow.h;
import oe.c;
import oe.d;

public final class f extends a implements d {
    private volatile boolean cancellationRequested;
    public static final AtomicLongFieldUpdater e;
    public static final AtomicReferenceFieldUpdater f;
    public final h flow;
    private volatile Object producer$volatile;
    private volatile long requested$volatile;
    public final c subscriber;

    static {
        f.e = AtomicLongFieldUpdater.newUpdater(f.class, "requested$volatile");
        f.f = AtomicReferenceFieldUpdater.newUpdater(f.class, Object.class, "producer$volatile");
    }

    public f(h h0, c c0, m m0) {
        super(m0, false, true);
        this.flow = h0;
        this.subscriber = c0;
        this.producer$volatile = new e(this.getCoroutineContext(), this);
    }

    public static final Object access$consumeFlow(f f0, kotlin.coroutines.d d0) {
        kotlinx.coroutines.reactive.d d1 = new kotlinx.coroutines.reactive.d(f0);
        Object object0 = f0.flow.collect(d1, d0);
        return object0 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    public static final Object access$flowProcessing(f f0, kotlin.coroutines.d d0) {
        FlowSubscription.flowProcessing.1 flowSubscription$flowProcessing$10;
        f0.getClass();
        if(d0 instanceof FlowSubscription.flowProcessing.1) {
            flowSubscription$flowProcessing$10 = (FlowSubscription.flowProcessing.1)d0;
            int v = flowSubscription$flowProcessing$10.label;
            if((v & 0x80000000) == 0) {
                flowSubscription$flowProcessing$10 = new FlowSubscription.flowProcessing.1(f0, d0);
            }
            else {
                flowSubscription$flowProcessing$10.label = v ^ 0x80000000;
            }
        }
        else {
            flowSubscription$flowProcessing$10 = new FlowSubscription.flowProcessing.1(f0, d0);
        }
        Object object0 = flowSubscription$flowProcessing$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(flowSubscription$flowProcessing$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    flowSubscription$flowProcessing$10.L$0 = f0;
                    flowSubscription$flowProcessing$10.label = 1;
                    kotlinx.coroutines.reactive.d d1 = new kotlinx.coroutines.reactive.d(f0);
                    Object object2 = f0.flow.collect(d1, flowSubscription$flowProcessing$10);
                    if(object2 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                        object2 = L.INSTANCE;
                    }
                }
                catch(Throwable throwable0) {
                    goto label_27;
                }
                if(object2 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                f0 = (f)flowSubscription$flowProcessing$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable0) {
                label_27:
                    if(!f0.cancellationRequested || f0.isActive() || throwable0 != f0.getCancellationException()) {
                        try {
                            f0.subscriber.onError(throwable0);
                            return L.INSTANCE;
                        }
                        catch(Throwable throwable1) {
                            g.addSuppressed(throwable0, throwable1);
                            P.handleCoroutineException(f0.getCoroutineContext(), throwable0);
                        }
                    }
                    return L.INSTANCE;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            f0.subscriber.onComplete();
        }
        catch(Throwable throwable2) {
            P.handleCoroutineException(f0.getCoroutineContext(), throwable2);
        }
        return L.INSTANCE;
    }

    public static final AtomicReferenceFieldUpdater access$getProducer$volatile$FU() {
        return f.f;
    }

    public static final AtomicLongFieldUpdater access$getRequested$volatile$FU() {
        return f.e;
    }

    @Override  // oe.d, kotlinx.coroutines.JobSupport
    public void cancel() {
        this.cancellationRequested = true;
        this.cancel(null);
    }

    @Override  // oe.d
    public void request(long v) {
        kotlin.coroutines.d d0;
        if(v <= 0L) {
            return;
        }
        do {
            long v1 = f.e.get(this);
        }
        while(!f.e.compareAndSet(this, v1, (v1 + v > 0L ? v1 + v : 0x7FFFFFFFFFFFFFFFL)));
        if(v1 <= 0L) {
            do {
                d0 = (kotlin.coroutines.d)f.f.getAndSet(this, null);
            }
            while(d0 == null);
            d0.resumeWith(L.INSTANCE);
        }
    }
}

