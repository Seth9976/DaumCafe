package kotlinx.coroutines.reactive;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.channels.BufferedChannel;
import oe.c;
import oe.d;

public final class i extends BufferedChannel implements c {
    private volatile int _requested$volatile;
    private volatile Object _subscription$volatile;
    public final int m;
    public static final AtomicReferenceFieldUpdater n;
    public static final AtomicIntegerFieldUpdater o;

    static {
        i.n = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "_subscription$volatile");
        i.o = AtomicIntegerFieldUpdater.newUpdater(i.class, "_requested$volatile");
    }

    public i(int v) {
        super(0x7FFFFFFF, null, 2, null);
        this.m = v;
        if(v < 0) {
            throw new IllegalArgumentException(("Invalid request size: " + v).toString());
        }
    }

    @Override  // kotlinx.coroutines.channels.BufferedChannel
    public void onClosedIdempotent() {
        d d0 = (d)i.n.getAndSet(this, null);
        if(d0 != null) {
            d0.cancel();
        }
    }

    @Override  // oe.c
    public void onComplete() {
        this.close(null);
    }

    @Override  // oe.c
    public void onError(Throwable throwable0) {
        this.close(throwable0);
    }

    @Override  // oe.c
    public void onNext(Object object0) {
        i.o.decrementAndGet(this);
        this.trySend-JP2dKIU(object0);
    }

    @Override  // kotlinx.coroutines.channels.BufferedChannel
    public void onReceiveDequeued() {
        i.o.incrementAndGet(this);
    }

    @Override  // kotlinx.coroutines.channels.BufferedChannel
    public void onReceiveEnqueued() {
        do {
            while(true) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0 = i.o;
                int v = atomicIntegerFieldUpdater0.get(this);
                d d0 = (d)i.n.get(this);
                int v1 = v - 1;
                if(d0 == null || v1 >= 0) {
                    break;
                }
                int v2 = this.m;
                if(v == v2 || atomicIntegerFieldUpdater0.compareAndSet(this, v, v2)) {
                    d0.request(((long)(v2 - v1)));
                    return;
                }
            }
        }
        while(!atomicIntegerFieldUpdater0.compareAndSet(this, v, v1));
    }

    @Override  // oe.c
    public void onSubscribe(d d0) {
        int v1;
        int v;
        i.n.set(this, d0);
        do {
            if(this.isClosedForSend()) {
                d0.cancel();
                return;
            }
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0 = i.o;
            v = atomicIntegerFieldUpdater0.get(this);
            v1 = this.m;
            if(v >= v1) {
                return;
            }
        }
        while(!atomicIntegerFieldUpdater0.compareAndSet(this, v, v1));
        d0.request(((long)(v1 - v)));
    }
}

