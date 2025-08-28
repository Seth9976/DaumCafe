package io.reactivex.internal.operators.observable;

import A7.a;
import A7.g;
import io.reactivex.internal.functions.L;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.observers.BlockingObserver;
import io.reactivex.internal.observers.LambdaObserver;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.internal.util.d;
import io.reactivex.internal.util.e;
import io.reactivex.internal.util.h;
import java.util.concurrent.LinkedBlockingQueue;
import v7.F;
import v7.H;

public abstract class v {
    public static void subscribe(F f0) {
        e e0 = new e();
        LambdaObserver lambdaObserver0 = new LambdaObserver(L.emptyConsumer(), e0, e0, L.emptyConsumer());
        f0.subscribe(lambdaObserver0);
        d.awaitForComplete(e0, lambdaObserver0);
        Throwable throwable0 = e0.error;
        if(throwable0 != null) {
            throw h.wrapOrThrow(throwable0);
        }
    }

    public static void subscribe(F f0, g g0, g g1, a a0) {
        N.requireNonNull(g0, "onNext is null");
        N.requireNonNull(g1, "onError is null");
        N.requireNonNull(a0, "onComplete is null");
        v.subscribe(f0, new LambdaObserver(g0, g1, a0, L.emptyConsumer()));
    }

    public static void subscribe(F f0, H h0) {
        LinkedBlockingQueue linkedBlockingQueue0 = new LinkedBlockingQueue();
        BlockingObserver blockingObserver0 = new BlockingObserver(linkedBlockingQueue0);
        h0.onSubscribe(blockingObserver0);
        f0.subscribe(blockingObserver0);
        while(!blockingObserver0.isDisposed()) {
            Object object0 = linkedBlockingQueue0.poll();
            if(object0 == null) {
                try {
                    object0 = linkedBlockingQueue0.take();
                }
                catch(InterruptedException interruptedException0) {
                    blockingObserver0.dispose();
                    h0.onError(interruptedException0);
                    return;
                }
            }
            if(blockingObserver0.isDisposed() || object0 == BlockingObserver.TERMINATED || NotificationLite.acceptFull(object0, h0)) {
                break;
            }
        }
    }
}

