package net.daum.android.cafe.activity.myfeed.subscribe;

import Ib.h1;
import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import oa.e;

public final class h implements l {
    public final int b;
    public final Object c;

    public h(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Object object1 = this.c;
        if(this.b != 0) {
            Void void0 = (Void)object0;
            ((h1)object1).recyclerView.scrollToPosition(0);
            return L.INSTANCE;
        }
        A.checkNotNull(((Integer)object0));
        ((e)object1).setLoadingGap(((int)(((Integer)object0))));
        return L.INSTANCE;
    }
}

