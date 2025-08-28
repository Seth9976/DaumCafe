package net.daum.android.cafe.external.retrofit;

import io.reactivex.observers.d;
import v7.A;

public final class p extends d {
    public final d c;
    public final RetrofitManager d;
    public final A e;

    public p(d d0, RetrofitManager retrofitManager0, A a0) {
        this.c = d0;
        this.d = retrofitManager0;
        this.e = a0;
        super();
    }

    @Override  // io.reactivex.observers.d
    public void onComplete() {
        this.c.onComplete();
        RetrofitManager.access$unsubscribeObservable(this.d, this.e);
    }

    @Override  // io.reactivex.observers.d
    public void onError(Throwable throwable0) {
        kotlin.jvm.internal.A.checkNotNullParameter(throwable0, "throwable");
        RetrofitManager.access$handleError(this.d, throwable0);
        this.c.onError(throwable0);
        RetrofitManager.access$unsubscribeObservable(this.d, this.e);
    }

    @Override  // io.reactivex.observers.d
    public void onNext(Object object0) {
        kotlin.jvm.internal.A.checkNotNullParameter(object0, "t");
        this.c.onNext(object0);
    }
}

