package net.daum.android.cafe.activity.notice.ocafe;

import U7.l;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class f implements l {
    public final int b;
    public final j c;

    public f(j j0, int v) {
        this.b = v;
        this.c = j0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            Throwable throwable0 = (Throwable)object0;
            this.c.a.setRefresh(false);
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((List)object0), "deleteList");
        this.c.a.setRefresh(false);
        this.c.a.removeDataOnList(((List)object0));
        return L.INSTANCE;
    }
}

