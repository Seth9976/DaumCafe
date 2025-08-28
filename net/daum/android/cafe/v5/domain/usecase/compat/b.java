package net.daum.android.cafe.v5.domain.usecase.compat;

import A7.g;
import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.s;

public final class b implements g {
    public final s b;

    public b(s s0) {
        super();
        this.b = s0;
    }

    @Override  // A7.g
    public void accept(Object object0) {
        this.accept(((Throwable)object0));
    }

    public final void accept(Throwable throwable0) {
        A.checkNotNull(throwable0);
        Object object0 = Result.constructor-impl(r.createFailure(new CafeErrorCompatException(throwable0, false, 2, null)));
        this.b.resumeWith(object0);
    }
}

