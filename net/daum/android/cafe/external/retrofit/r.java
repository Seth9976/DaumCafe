package net.daum.android.cafe.external.retrofit;

import A7.g;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.s;

public final class r implements g {
    public final s b;

    public r(s s0) {
        super();
        this.b = s0;
    }

    @Override  // A7.g
    public void accept(Object object0) {
        this.accept(((Throwable)object0));
    }

    public final void accept(Throwable throwable0) {
        A.checkNotNull(throwable0);
        net.daum.android.cafe.external.retrofit.s s0 = new net.daum.android.cafe.external.retrofit.s(throwable0);
        this.b.resumeWith(s0);
    }
}

