package net.daum.android.cafe.external.retrofit;

import A7.g;
import kotlin.Result;
import kotlinx.coroutines.s;
import net.daum.android.cafe.model.RequestResult;

public final class q implements g {
    public final s b;

    public q(s s0) {
        super();
        this.b = s0;
    }

    @Override  // A7.g
    public void accept(Object object0) {
        this.accept(((RequestResult)object0));
    }

    public final void accept(RequestResult requestResult0) {
        Object object0 = Result.constructor-impl(new t(requestResult0));
        this.b.resumeWith(object0);
    }
}

