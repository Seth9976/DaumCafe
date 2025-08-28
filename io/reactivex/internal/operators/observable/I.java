package io.reactivex.internal.operators.observable;

import F7.a;
import io.reactivex.observers.d;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import v7.y;

public final class i extends d {
    public final ArrayBlockingQueue c;
    public final AtomicInteger d;

    public i() {
        super();
        this.c = new ArrayBlockingQueue(1);
        this.d = new AtomicInteger();
    }

    @Override  // io.reactivex.observers.d
    public void onComplete() {
    }

    @Override  // io.reactivex.observers.d
    public void onError(Throwable throwable0) {
        a.onError(throwable0);
    }

    @Override  // io.reactivex.observers.d
    public void onNext(Object object0) {
        this.onNext(((y)object0));
    }

    public void onNext(y y0) {
        if(this.d.getAndSet(0) == 1 || !y0.isOnNext()) {
            while(true) {
                ArrayBlockingQueue arrayBlockingQueue0 = this.c;
                if(arrayBlockingQueue0.offer(y0)) {
                    break;
                }
                y y1 = (y)arrayBlockingQueue0.poll();
                if(y1 != null && !y1.isOnNext()) {
                    y0 = y1;
                }
            }
        }
    }

    public y takeNext() {
        this.d.set(1);
        io.reactivex.internal.util.d.verifyNonBlocking();
        return (y)this.c.take();
    }
}

