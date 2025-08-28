package io.reactivex.internal.subscribers;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import oe.d;
import v7.o;

public abstract class SinglePostCompleteSubscriber extends AtomicLong implements d, o {
    static final long COMPLETE_MASK = 0x8000000000000000L;
    static final long REQUEST_MASK = 0x7FFFFFFFFFFFFFFFL;
    protected final c downstream;
    protected long produced;
    private static final long serialVersionUID = 0x6DE1BA4FFE60EBE0L;
    protected d upstream;
    protected Object value;

    public SinglePostCompleteSubscriber(c c0) {
        super();
        this.downstream = c0;
    }

    @Override  // oe.d
    public void cancel() {
        this.upstream.cancel();
    }

    public final void complete(Object object0) {
        long v = this.produced;
        if(v != 0L) {
            io.reactivex.internal.util.c.produced(this, v);
        }
        while(true) {
            long v1 = this.get();
            if((v1 & 0x8000000000000000L) != 0L) {
                this.onDrop(object0);
                return;
            }
            if((v1 & 0x7FFFFFFFFFFFFFFFL) != 0L) {
                this.lazySet(0x8000000000000001L);
                this.downstream.onNext(object0);
                this.downstream.onComplete();
                return;
            }
            this.value = object0;
            if(this.compareAndSet(0L, 0x8000000000000000L)) {
                return;
            }
            this.value = null;
        }
    }

    @Override  // v7.o
    public abstract void onComplete();

    public void onDrop(Object object0) {
    }

    @Override  // v7.o
    public abstract void onError(Throwable arg1);

    @Override  // v7.o
    public abstract void onNext(Object arg1);

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // oe.d
    public final void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            while(true) {
                long v1 = this.get();
                if((v1 & 0x8000000000000000L) != 0L) {
                    if(!this.compareAndSet(0x8000000000000000L, 0x8000000000000001L)) {
                        break;
                    }
                    this.downstream.onNext(this.value);
                    this.downstream.onComplete();
                    return;
                }
                if(this.compareAndSet(v1, io.reactivex.internal.util.c.addCap(v1, v))) {
                    this.upstream.request(v);
                    return;
                }
            }
        }
    }
}

