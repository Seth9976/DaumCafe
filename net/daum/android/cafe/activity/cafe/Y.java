package net.daum.android.cafe.activity.cafe;

import Ab.w;
import U7.l;
import Yb.g;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.RequestCode;

public final class y implements l {
    public final int b;
    public final CafeActivity c;
    public final String d;

    public y(CafeActivity cafeActivity0, String s, int v) {
        this.b = v;
        this.c = cafeActivity0;
        this.d = s;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        String s = this.d;
        CafeActivity cafeActivity0 = this.c;
        if(this.b != 0) {
            A.checkNotNullParameter(((g)object0), "it");
            w.startWriteMemoActivity(cafeActivity0, cafeActivity0.l(), s, null, RequestCode.WRITE_ACTIVITY.getCode());
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((g)object0), "it");
        w.startWriteArticleActivity(cafeActivity0, cafeActivity0.l(), s, null, RequestCode.WRITE_ACTIVITY.getCode());
        return L.INSTANCE;
    }
}

