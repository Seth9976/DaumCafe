package net.daum.android.cafe.external.retrofit;

import io.reactivex.subscribers.b;
import kotlin.jvm.internal.A;
import v7.j;

public final class o extends b {
    public final b c;
    public final RetrofitManager d;
    public final j e;

    public o(b b0, RetrofitManager retrofitManager0, j j0) {
        this.c = b0;
        this.d = retrofitManager0;
        this.e = j0;
        super();
    }

    @Override  // io.reactivex.subscribers.b
    public void onComplete() {
        this.c.onComplete();
        RetrofitManager.access$unsubscribeObservable(this.d, this.e);
    }

    @Override  // io.reactivex.subscribers.b
    public void onError(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "throwable");
        RetrofitManager.access$handleError(this.d, throwable0);
        this.c.onError(throwable0);
        RetrofitManager.access$unsubscribeObservable(this.d, this.e);
    }

    @Override  // io.reactivex.subscribers.b
    public void onNext(Object object0) {
        this.c.onNext(object0);
    }
}

