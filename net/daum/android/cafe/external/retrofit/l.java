package net.daum.android.cafe.external.retrofit;

import A7.o;
import kotlin.jvm.internal.A;

public final class l implements o {
    public final int b;
    public final U7.l c;

    public l(U7.l l0, int v) {
        this.b = v;
        this.c = l0;
        super();
    }

    @Override  // A7.o
    public final Object apply(Object object0) {
        if(this.b != 0) {
            A.checkNotNullParameter(object0, "p0");
            return this.c.invoke(object0);
        }
        A.checkNotNullParameter(object0, "p0");
        return this.c.invoke(object0);
    }
}

