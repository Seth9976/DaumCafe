package io.reactivex.processors;

import F7.a;
import io.reactivex.internal.functions.N;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;

public final class e extends c {
    public final AtomicReference c;
    public Throwable d;
    public static final PublishProcessor.PublishSubscription[] e;
    public static final PublishProcessor.PublishSubscription[] f;

    static {
        e.e = new PublishProcessor.PublishSubscription[0];
        e.f = new PublishProcessor.PublishSubscription[0];
    }

    public e() {
        super();
        this.c = new AtomicReference(e.f);
    }

    public static e create() {
        return new e();
    }

    public final void e(PublishProcessor.PublishSubscription publishProcessor$PublishSubscription0) {
        while(true) {
            AtomicReference atomicReference0 = this.c;
            PublishProcessor.PublishSubscription[] arr_publishProcessor$PublishSubscription = (PublishProcessor.PublishSubscription[])atomicReference0.get();
            if(arr_publishProcessor$PublishSubscription == e.e) {
                break;
            }
            PublishProcessor.PublishSubscription[] arr_publishProcessor$PublishSubscription1 = e.f;
            if(arr_publishProcessor$PublishSubscription == arr_publishProcessor$PublishSubscription1) {
                break;
            }
            int v = arr_publishProcessor$PublishSubscription.length;
            int v1 = 0;
            while(true) {
                if(v1 < v) {
                    if(arr_publishProcessor$PublishSubscription[v1] == publishProcessor$PublishSubscription0) {
                        break;
                    }
                    else {
                        ++v1;
                        continue;
                    }
                }
                v1 = -1;
                break;
            }
            if(v1 < 0) {
                return;
            }
            if(v != 1) {
                arr_publishProcessor$PublishSubscription1 = new PublishProcessor.PublishSubscription[v - 1];
                System.arraycopy(arr_publishProcessor$PublishSubscription, 0, arr_publishProcessor$PublishSubscription1, 0, v1);
                System.arraycopy(arr_publishProcessor$PublishSubscription, v1 + 1, arr_publishProcessor$PublishSubscription1, v1, v - v1 - 1);
            }
            do {
                if(atomicReference0.compareAndSet(arr_publishProcessor$PublishSubscription, arr_publishProcessor$PublishSubscription1)) {
                    return;
                }
            }
            while(atomicReference0.get() == arr_publishProcessor$PublishSubscription);
        }
    }

    @Override  // io.reactivex.processors.c
    public Throwable getThrowable() {
        return this.c.get() == e.e ? this.d : null;
    }

    @Override  // io.reactivex.processors.c
    public boolean hasComplete() {
        return this.c.get() == e.e && this.d == null;
    }

    @Override  // io.reactivex.processors.c
    public boolean hasSubscribers() {
        return ((PublishProcessor.PublishSubscription[])this.c.get()).length != 0;
    }

    @Override  // io.reactivex.processors.c
    public boolean hasThrowable() {
        return this.c.get() == e.e && this.d != null;
    }

    public boolean offer(Object object0) {
        if(object0 == null) {
            this.onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return true;
        }
        PublishProcessor.PublishSubscription[] arr_publishProcessor$PublishSubscription = (PublishProcessor.PublishSubscription[])this.c.get();
        for(int v1 = 0; v1 < arr_publishProcessor$PublishSubscription.length; ++v1) {
            if(arr_publishProcessor$PublishSubscription[v1].isFull()) {
                return false;
            }
        }
        for(int v = 0; v < arr_publishProcessor$PublishSubscription.length; ++v) {
            arr_publishProcessor$PublishSubscription[v].onNext(object0);
        }
        return true;
    }

    @Override  // io.reactivex.processors.c
    public void onComplete() {
        AtomicReference atomicReference0 = this.c;
        Object object0 = atomicReference0.get();
        PublishProcessor.PublishSubscription[] arr_publishProcessor$PublishSubscription = e.e;
        if(object0 == arr_publishProcessor$PublishSubscription) {
            return;
        }
        PublishProcessor.PublishSubscription[] arr_publishProcessor$PublishSubscription1 = (PublishProcessor.PublishSubscription[])atomicReference0.getAndSet(arr_publishProcessor$PublishSubscription);
        for(int v = 0; v < arr_publishProcessor$PublishSubscription1.length; ++v) {
            arr_publishProcessor$PublishSubscription1[v].onComplete();
        }
    }

    @Override  // io.reactivex.processors.c
    public void onError(Throwable throwable0) {
        N.requireNonNull(throwable0, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        AtomicReference atomicReference0 = this.c;
        Object object0 = atomicReference0.get();
        PublishProcessor.PublishSubscription[] arr_publishProcessor$PublishSubscription = e.e;
        if(object0 == arr_publishProcessor$PublishSubscription) {
            a.onError(throwable0);
            return;
        }
        this.d = throwable0;
        PublishProcessor.PublishSubscription[] arr_publishProcessor$PublishSubscription1 = (PublishProcessor.PublishSubscription[])atomicReference0.getAndSet(arr_publishProcessor$PublishSubscription);
        for(int v = 0; v < arr_publishProcessor$PublishSubscription1.length; ++v) {
            arr_publishProcessor$PublishSubscription1[v].onError(throwable0);
        }
    }

    @Override  // io.reactivex.processors.c
    public void onNext(Object object0) {
        N.requireNonNull(object0, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        PublishProcessor.PublishSubscription[] arr_publishProcessor$PublishSubscription = (PublishProcessor.PublishSubscription[])this.c.get();
        for(int v = 0; v < arr_publishProcessor$PublishSubscription.length; ++v) {
            arr_publishProcessor$PublishSubscription[v].onNext(object0);
        }
    }

    @Override  // io.reactivex.processors.c
    public void onSubscribe(d d0) {
        if(this.c.get() == e.e) {
            d0.cancel();
            return;
        }
        d0.request(0x7FFFFFFFFFFFFFFFL);
    }

    @Override  // v7.j
    public final void subscribeActual(oe.c c0) {
        PublishProcessor.PublishSubscription publishProcessor$PublishSubscription0 = new PublishProcessor.PublishSubscription(c0, this);
        c0.onSubscribe(publishProcessor$PublishSubscription0);
        while(true) {
            AtomicReference atomicReference0 = this.c;
            PublishProcessor.PublishSubscription[] arr_publishProcessor$PublishSubscription = (PublishProcessor.PublishSubscription[])atomicReference0.get();
            if(arr_publishProcessor$PublishSubscription == e.e) {
                Throwable throwable0 = this.d;
                if(throwable0 != null) {
                    c0.onError(throwable0);
                    return;
                }
                c0.onComplete();
                return;
            }
            PublishProcessor.PublishSubscription[] arr_publishProcessor$PublishSubscription1 = new PublishProcessor.PublishSubscription[arr_publishProcessor$PublishSubscription.length + 1];
            System.arraycopy(arr_publishProcessor$PublishSubscription, 0, arr_publishProcessor$PublishSubscription1, 0, arr_publishProcessor$PublishSubscription.length);
            arr_publishProcessor$PublishSubscription1[arr_publishProcessor$PublishSubscription.length] = publishProcessor$PublishSubscription0;
            do {
                if(atomicReference0.compareAndSet(arr_publishProcessor$PublishSubscription, arr_publishProcessor$PublishSubscription1)) {
                    if(publishProcessor$PublishSubscription0.isCancelled()) {
                        this.e(publishProcessor$PublishSubscription0);
                    }
                    return;
                }
            }
            while(atomicReference0.get() == arr_publishProcessor$PublishSubscription);
        }
    }
}

