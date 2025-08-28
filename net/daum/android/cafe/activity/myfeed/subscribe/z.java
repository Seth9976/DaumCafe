package net.daum.android.cafe.activity.myfeed.subscribe;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import qa.h;
import qa.k;

public final class z implements l {
    public final int b;
    public final SubscribeViewModel c;
    public final h d;

    public z(SubscribeViewModel subscribeViewModel0, h h0, int v) {
        this.b = v;
        this.c = subscribeViewModel0;
        this.d = h0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        h h0 = this.d;
        SubscribeViewModel subscribeViewModel0 = this.c;
        if(this.b != 0) {
            A.checkNotNullParameter(((Throwable)object0), "it");
            subscribeViewModel0.d(h0);
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((k)object0), "it");
        subscribeViewModel0.e(h0, ((k)object0));
        return L.INSTANCE;
    }
}

