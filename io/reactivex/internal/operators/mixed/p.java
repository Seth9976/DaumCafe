package io.reactivex.internal.operators.mixed;

import A7.o;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.h;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;
import v7.d;
import v7.g;

public final class p implements b, H {
    public final d b;
    public final o c;
    public final boolean d;
    public final AtomicThrowable e;
    public final AtomicReference f;
    public volatile boolean g;
    public b h;
    public static final ObservableSwitchMapCompletable.SwitchMapCompletableObserver.SwitchMapInnerObserver i;

    static {
        p.i = new ObservableSwitchMapCompletable.SwitchMapCompletableObserver.SwitchMapInnerObserver(null);
    }

    public p(d d0, o o0, boolean z) {
        super();
        this.b = d0;
        this.c = o0;
        this.d = z;
        this.e = new AtomicThrowable();
        this.f = new AtomicReference();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.h.dispose();
        ObservableSwitchMapCompletable.SwitchMapCompletableObserver.SwitchMapInnerObserver observableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver0 = (ObservableSwitchMapCompletable.SwitchMapCompletableObserver.SwitchMapInnerObserver)this.f.getAndSet(p.i);
        if(observableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver0 != null && observableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver0 != p.i) {
            observableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver0.dispose();
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.f.get() == p.i;
    }

    @Override  // v7.H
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

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        AtomicThrowable atomicThrowable0 = this.e;
        if(atomicThrowable0.addThrowable(throwable0)) {
            if(this.d) {
                this.onComplete();
                return;
            }
            ObservableSwitchMapCompletable.SwitchMapCompletableObserver.SwitchMapInnerObserver observableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver0 = (ObservableSwitchMapCompletable.SwitchMapCompletableObserver.SwitchMapInnerObserver)this.f.getAndSet(p.i);
            if(observableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver0 != null && observableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver0 != p.i) {
                observableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver0.dispose();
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

    @Override  // v7.H
    public void onNext(Object object0) {
        g g0;
        try {
            g0 = (g)N.requireNonNull(this.c.apply(object0), "The mapper returned a null CompletableSource");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.h.dispose();
            this.onError(throwable0);
            return;
        }
        ObservableSwitchMapCompletable.SwitchMapCompletableObserver.SwitchMapInnerObserver observableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver0 = new ObservableSwitchMapCompletable.SwitchMapCompletableObserver.SwitchMapInnerObserver(this);
        while(true) {
            AtomicReference atomicReference0 = this.f;
            ObservableSwitchMapCompletable.SwitchMapCompletableObserver.SwitchMapInnerObserver observableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver1 = (ObservableSwitchMapCompletable.SwitchMapCompletableObserver.SwitchMapInnerObserver)atomicReference0.get();
            if(observableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver1 == p.i) {
                break;
            }
        label_11:
            if(atomicReference0.compareAndSet(observableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver1, observableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver0)) {
                if(observableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver1 != null) {
                    observableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver1.dispose();
                }
                g0.subscribe(observableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver0);
                return;
            }
            if(atomicReference0.get() != observableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver1) {
                continue;
            }
            if(false) {
                break;
            }
            goto label_11;
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.h, b0)) {
            this.h = b0;
            this.b.onSubscribe(this);
        }
    }
}

