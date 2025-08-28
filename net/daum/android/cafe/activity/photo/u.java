package net.daum.android.cafe.activity.photo;

import U7.l;
import kotlin.L;
import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.s;

public final class u implements l {
    public final s b;

    public u(s s0) {
        super();
        this.b = s0;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((String)object0));
        return L.INSTANCE;
    }

    public final void invoke(String s) {
        A.checkNotNullParameter(s, "it");
        Object object0 = Result.constructor-impl(new PickPhotoExtra(s));
        this.b.resumeWith(object0);
    }
}

