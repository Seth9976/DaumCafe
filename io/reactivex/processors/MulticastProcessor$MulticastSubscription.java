package io.reactivex.processors;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import oe.d;

final class MulticastProcessor.MulticastSubscription extends AtomicLong implements d {
    final c downstream;
    long emitted;
    final io.reactivex.processors.d parent;
    private static final long serialVersionUID = 0xFAF55C61FFFA8983L;

    public MulticastProcessor.MulticastSubscription(c c0, io.reactivex.processors.d d0) {
        super();
        this.downstream = c0;
        this.parent = d0;
    }

    @Override  // oe.d
    public void cancel() {
        if(this.getAndSet(0x8000000000000000L) != 0x8000000000000000L) {
            this.parent.f(this);
        }
    }

    public void onComplete() {
        if(this.get() != 0x8000000000000000L) {
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable throwable0) {
        if(this.get() != 0x8000000000000000L) {
            this.downstream.onError(throwable0);
        }
    }

    public void onNext(Object object0) {
        if(this.get() != 0x8000000000000000L) {
            ++this.emitted;
            this.downstream.onNext(object0);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            while(true) {
                long v1 = 0x7FFFFFFFFFFFFFFFL;
                long v2 = this.get();
                if(v2 == 0x8000000000000000L || v2 == 0x7FFFFFFFFFFFFFFFL) {
                    break;
                }
                long v3 = v2 + v;
                if(v3 >= 0L) {
                    v1 = v3;
                }
                if(this.compareAndSet(v2, v1)) {
                    this.parent.e();
                    return;
                }
            }
        }
    }
}

