package net.daum.android.cafe.activity.myfeed.subscribe;

import U7.p;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.myfeed.subscribe.entity.FilterType;

public final class n implements p {
    public final w b;

    public n(w w0) {
        super();
        this.b = w0;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        A.checkNotNullParameter(((FilterType)object0), "type");
        A.checkNotNullParameter(((String)object1), "keyword");
        this.b.m().loadInit(((FilterType)object0), ((String)object1));
        return L.INSTANCE;
    }
}

