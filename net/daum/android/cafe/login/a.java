package net.daum.android.cafe.login;

import U7.l;
import Yb.g;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class a implements l {
    public final int b;
    public final Runnable c;

    public a(Runnable runnable0, int v) {
        this.b = v;
        this.c = runnable0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            A.checkNotNullParameter(((g)object0), "it");
            this.c.run();
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((g)object0), "it");
        this.c.run();
        return L.INSTANCE;
    }
}

