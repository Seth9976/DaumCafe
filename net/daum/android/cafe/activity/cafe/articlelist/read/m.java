package net.daum.android.cafe.activity.cafe.articlelist.read;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class m implements l {
    public final i b;

    public m(i i0) {
        super();
        this.b = i0;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        l l0 = this.b.getConsumer();
        if(l0 != null) {
            l0.invoke(Boolean.valueOf(A.areEqual(((Boolean)object0), Boolean.TRUE)));
        }
        return L.INSTANCE;
    }
}

