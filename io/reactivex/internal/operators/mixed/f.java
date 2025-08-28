package io.reactivex.internal.operators.mixed;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.h;
import java.util.concurrent.atomic.AtomicReference;
import v7.d;
import v7.g;
import v7.o;

public final class f implements b, o {
    public final d b;
    public final A7.o c;
    public final boolean d;
    public final AtomicThrowable e;
    public final AtomicReference f;
    public volatile boolean g;
    public oe.d h;
    public static final FlowableSwitchMapCompletable.SwitchMapCompletableObserver.SwitchMapInnerObserver i;

    static {
        f.i = new FlowableSwitchMapCompletable.SwitchMapCompletableObserver.SwitchMapInnerObserver(null);
    }

    public f(d d0, A7.o o0, boolean z) {
        super();
        this.b = d0;
        this.c = o0;
        this.d = z;
        this.e = new AtomicThrowable();
        this.f = new AtomicReference();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.h.cancel();
        FlowableSwitchMapCompletable.SwitchMapCompletableObserver.SwitchMapInnerObserver flowableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver0 = (FlowableSwitchMapCompletable.SwitchMapCompletableObserver.SwitchMapInnerObserver)this.f.getAndSet(f.i);
        if(flowableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver0 != null && flowableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver0 != f.i) {
            flowableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver0.dispose();
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.f.get() == f.i;
    }

    @Override  // v7.o
    public void onComplete() {
        this.g = true;
        if(this.f.get() == null) {
            Throwable throwable0 = this.e.terminate();
            if(throwable0 == null) {
                this.b.onComplete();
                return;
            }
            this.b.onError(throwable0);
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        AtomicThrowable atomicThrowable0 = this.e;
        if(atomicThrowable0.addThrowable(throwable0)) {
            if(this.d) {
                this.onComplete();
                return;
            }
            FlowableSwitchMapCompletable.SwitchMapCompletableObserver.SwitchMapInnerObserver flowableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver0 = (FlowableSwitchMapCompletable.SwitchMapCompletableObserver.SwitchMapInnerObserver)this.f.getAndSet(f.i);
            if(flowableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver0 != null && flowableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver0 != f.i) {
                flowableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver0.dispose();
            }
            Throwable throwable1 = atomicThrowable0.terminate();
            if(throwable1 != h.TERMINATED) {
                this.b.onError(throwable1);
            }
        }
        else {
            a.onError(throwable0);
        }
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        g g0;
        try {
            g0 = (g)N.requireNonNull(this.c.apply(object0), "The mapper returned a null CompletableSource");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.h.cancel();
            this.onError(throwable0);
            return;
        }
        FlowableSwitchMapCompletable.SwitchMapCompletableObserver.SwitchMapInnerObserver flowableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver0 = new FlowableSwitchMapCompletable.SwitchMapCompletableObserver.SwitchMapInnerObserver(this);
        while(true) {
            AtomicReference atomicReference0 = this.f;
            FlowableSwitchMapCompletable.SwitchMapCompletableObserver.SwitchMapInnerObserver flowableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver1 = (FlowableSwitchMapCompletable.SwitchMapCompletableObserver.SwitchMapInnerObserver)atomicReference0.get();
            if(flowableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver1 == f.i) {
                break;
            }
        label_11:
            if(atomicReference0.compareAndSet(flowableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver1, flowableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver0)) {
                if(flowableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver1 != null) {
                    flowableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver1.dispose();
                }
                g0.subscribe(flowableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver0);
                return;
            }
            if(atomicReference0.get() != flowableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver1) {
                continue;
            }
            if(false) {
                break;
            }
            goto label_11;
        }
    }

    @Override  // v7.o
    public void onSubscribe(oe.d d0) {
        if(SubscriptionHelper.validate(this.h, d0)) {
            this.h = d0;
            this.b.onSubscribe(this);
            d0.request(0x7FFFFFFFFFFFFFFFL);
        }
    }
}

