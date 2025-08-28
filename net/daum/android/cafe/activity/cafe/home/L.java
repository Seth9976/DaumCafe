package net.daum.android.cafe.activity.cafe.home;

import U7.q;
import kotlin.L;

public final class l implements U7.l {
    public final int b;
    public final q c;
    public final int d;

    public l(q q0, int v, int v1) {
        this.b = v1;
        this.c = q0;
        this.d = v;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        ((Integer)object0).intValue();
        if(this.b != 0) {
            this.c.invoke(1, ((Integer)object0), this.d);
            return L.INSTANCE;
        }
        this.c.invoke(0, ((Integer)object0), this.d);
        return L.INSTANCE;
    }
}

