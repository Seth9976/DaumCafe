package io.reactivex.internal.operators.flowable;

import A7.a;
import A7.g;
import io.reactivex.internal.functions.L;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscribers.BlockingSubscriber;
import io.reactivex.internal.subscribers.BoundedSubscriber;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.internal.util.d;
import io.reactivex.internal.util.e;
import io.reactivex.internal.util.h;
import java.util.concurrent.LinkedBlockingQueue;
import oe.b;
import oe.c;

public abstract class t {
    public static void subscribe(b b0) {
        e e0 = new e();
        LambdaSubscriber lambdaSubscriber0 = new LambdaSubscriber(L.emptyConsumer(), e0, e0, L.REQUEST_MAX);
        b0.subscribe(lambdaSubscriber0);
        d.awaitForComplete(e0, lambdaSubscriber0);
        Throwable throwable0 = e0.error;
        if(throwable0 != null) {
            throw h.wrapOrThrow(throwable0);
        }
    }

    public static void subscribe(b b0, g g0, g g1, a a0) {
        N.requireNonNull(g0, "onNext is null");
        N.requireNonNull(g1, "onError is null");
        N.requireNonNull(a0, "onComplete is null");
        t.subscribe(b0, new LambdaSubscriber(g0, g1, a0, L.REQUEST_MAX));
    }

    public static void subscribe(b b0, g g0, g g1, a a0, int v) {
        N.requireNonNull(g0, "onNext is null");
        N.requireNonNull(g1, "onError is null");
        N.requireNonNull(a0, "onComplete is null");
        N.verifyPositive(v, "number > 0 required");
        t.subscribe(b0, new BoundedSubscriber(g0, g1, a0, L.boundedConsumer(v), v));
    }

    public static void subscribe(b b0, c c0) {
        LinkedBlockingQueue linkedBlockingQueue0 = new LinkedBlockingQueue();
        BlockingSubscriber blockingSubscriber0 = new BlockingSubscriber(linkedBlockingQueue0);
        b0.subscribe(blockingSubscriber0);
        while(true) {
            try {
                if(blockingSubscriber0.isCancelled()) {
                    break;
                }
                Object object0 = linkedBlockingQueue0.poll();
                if(object0 == null) {
                    if(blockingSubscriber0.isCancelled()) {
                        break;
                    }
                    d.verifyNonBlocking();
                    object0 = linkedBlockingQueue0.take();
                }
                if(blockingSubscriber0.isCancelled() || object0 == BlockingSubscriber.TERMINATED || NotificationLite.acceptFull(object0, c0)) {
                    return;
                }
                continue;
            }
            catch(InterruptedException interruptedException0) {
            }
            blockingSubscriber0.cancel();
            c0.onError(interruptedException0);
            return;
        }
    }
}

