package io.reactivex.subjects;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.functions.N;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

public final class f extends k {
    public final AtomicReference b;
    public Throwable c;
    public static final PublishSubject.PublishDisposable[] d;
    public static final PublishSubject.PublishDisposable[] e;

    static {
        f.d = new PublishSubject.PublishDisposable[0];
        f.e = new PublishSubject.PublishDisposable[0];
    }

    public f() {
        super();
        this.b = new AtomicReference(f.e);
    }

    public static f create() {
        return new f();
    }

    public final void d(PublishSubject.PublishDisposable publishSubject$PublishDisposable0) {
        while(true) {
            AtomicReference atomicReference0 = this.b;
            PublishSubject.PublishDisposable[] arr_publishSubject$PublishDisposable = (PublishSubject.PublishDisposable[])atomicReference0.get();
            if(arr_publishSubject$PublishDisposable == f.d) {
                break;
            }
            PublishSubject.PublishDisposable[] arr_publishSubject$PublishDisposable1 = f.e;
            if(arr_publishSubject$PublishDisposable == arr_publishSubject$PublishDisposable1) {
                break;
            }
            int v = arr_publishSubject$PublishDisposable.length;
            int v1 = 0;
            while(true) {
                if(v1 < v) {
                    if(arr_publishSubject$PublishDisposable[v1] == publishSubject$PublishDisposable0) {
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
                arr_publishSubject$PublishDisposable1 = new PublishSubject.PublishDisposable[v - 1];
                System.arraycopy(arr_publishSubject$PublishDisposable, 0, arr_publishSubject$PublishDisposable1, 0, v1);
                System.arraycopy(arr_publishSubject$PublishDisposable, v1 + 1, arr_publishSubject$PublishDisposable1, v1, v - v1 - 1);
            }
            do {
                if(atomicReference0.compareAndSet(arr_publishSubject$PublishDisposable, arr_publishSubject$PublishDisposable1)) {
                    return;
                }
            }
            while(atomicReference0.get() == arr_publishSubject$PublishDisposable);
        }
    }

    @Override  // io.reactivex.subjects.k
    public Throwable getThrowable() {
        return this.b.get() == f.d ? this.c : null;
    }

    @Override  // io.reactivex.subjects.k
    public boolean hasComplete() {
        return this.b.get() == f.d && this.c == null;
    }

    @Override  // io.reactivex.subjects.k
    public boolean hasObservers() {
        return ((PublishSubject.PublishDisposable[])this.b.get()).length != 0;
    }

    @Override  // io.reactivex.subjects.k
    public boolean hasThrowable() {
        return this.b.get() == f.d && this.c != null;
    }

    @Override  // io.reactivex.subjects.k
    public void onComplete() {
        AtomicReference atomicReference0 = this.b;
        Object object0 = atomicReference0.get();
        PublishSubject.PublishDisposable[] arr_publishSubject$PublishDisposable = f.d;
        if(object0 == arr_publishSubject$PublishDisposable) {
            return;
        }
        PublishSubject.PublishDisposable[] arr_publishSubject$PublishDisposable1 = (PublishSubject.PublishDisposable[])atomicReference0.getAndSet(arr_publishSubject$PublishDisposable);
        for(int v = 0; v < arr_publishSubject$PublishDisposable1.length; ++v) {
            arr_publishSubject$PublishDisposable1[v].onComplete();
        }
    }

    @Override  // io.reactivex.subjects.k
    public void onError(Throwable throwable0) {
        N.requireNonNull(throwable0, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        AtomicReference atomicReference0 = this.b;
        Object object0 = atomicReference0.get();
        PublishSubject.PublishDisposable[] arr_publishSubject$PublishDisposable = f.d;
        if(object0 == arr_publishSubject$PublishDisposable) {
            a.onError(throwable0);
            return;
        }
        this.c = throwable0;
        PublishSubject.PublishDisposable[] arr_publishSubject$PublishDisposable1 = (PublishSubject.PublishDisposable[])atomicReference0.getAndSet(arr_publishSubject$PublishDisposable);
        for(int v = 0; v < arr_publishSubject$PublishDisposable1.length; ++v) {
            arr_publishSubject$PublishDisposable1[v].onError(throwable0);
        }
    }

    @Override  // io.reactivex.subjects.k
    public void onNext(Object object0) {
        N.requireNonNull(object0, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        PublishSubject.PublishDisposable[] arr_publishSubject$PublishDisposable = (PublishSubject.PublishDisposable[])this.b.get();
        for(int v = 0; v < arr_publishSubject$PublishDisposable.length; ++v) {
            arr_publishSubject$PublishDisposable[v].onNext(object0);
        }
    }

    @Override  // io.reactivex.subjects.k
    public void onSubscribe(b b0) {
        if(this.b.get() == f.d) {
            b0.dispose();
        }
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        PublishSubject.PublishDisposable publishSubject$PublishDisposable0 = new PublishSubject.PublishDisposable(h0, this);
        h0.onSubscribe(publishSubject$PublishDisposable0);
        while(true) {
            AtomicReference atomicReference0 = this.b;
            PublishSubject.PublishDisposable[] arr_publishSubject$PublishDisposable = (PublishSubject.PublishDisposable[])atomicReference0.get();
            if(arr_publishSubject$PublishDisposable == f.d) {
                Throwable throwable0 = this.c;
                if(throwable0 != null) {
                    h0.onError(throwable0);
                    return;
                }
                h0.onComplete();
                return;
            }
            PublishSubject.PublishDisposable[] arr_publishSubject$PublishDisposable1 = new PublishSubject.PublishDisposable[arr_publishSubject$PublishDisposable.length + 1];
            System.arraycopy(arr_publishSubject$PublishDisposable, 0, arr_publishSubject$PublishDisposable1, 0, arr_publishSubject$PublishDisposable.length);
            arr_publishSubject$PublishDisposable1[arr_publishSubject$PublishDisposable.length] = publishSubject$PublishDisposable0;
            do {
                if(atomicReference0.compareAndSet(arr_publishSubject$PublishDisposable, arr_publishSubject$PublishDisposable1)) {
                    if(publishSubject$PublishDisposable0.isDisposed()) {
                        this.d(publishSubject$PublishDisposable0);
                    }
                    return;
                }
            }
            while(atomicReference0.get() == arr_publishSubject$PublishDisposable);
        }
    }
}

