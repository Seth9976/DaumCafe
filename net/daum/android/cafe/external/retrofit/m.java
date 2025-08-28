package net.daum.android.cafe.external.retrofit;

import A7.g;
import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import v7.N;

public final class m implements l {
    public final int b;
    public final RetrofitManager c;
    public final g d;
    public final N e;

    public m(g g0, RetrofitManager retrofitManager0, N n0) {
        this.b = 0;
        super();
        this.d = g0;
        this.c = retrofitManager0;
        this.e = n0;
    }

    public m(RetrofitManager retrofitManager0, g g0, N n0) {
        this.b = 1;
        super();
        this.c = retrofitManager0;
        this.d = g0;
        this.e = n0;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            A.checkNotNullParameter(((Throwable)object0), "throwable");
            this.c.getClass();
            RetrofitManager.a(((Throwable)object0));
            this.d.accept(((Throwable)object0));
            this.c.unsubscribeSingle(this.e);
            return L.INSTANCE;
        }
        this.d.accept(object0);
        this.c.unsubscribeSingle(this.e);
        return L.INSTANCE;
    }
}

