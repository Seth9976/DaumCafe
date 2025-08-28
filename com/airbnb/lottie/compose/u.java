package com.airbnb.lottie.compose;

import com.airbnb.lottie.F;
import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.s;

public final class u implements F {
    public final s a;

    public u(s s0) {
        super();
        this.a = s0;
    }

    @Override  // com.airbnb.lottie.F
    public void onResult(Object object0) {
        this.onResult(((Throwable)object0));
    }

    public final void onResult(Throwable throwable0) {
        s s0 = this.a;
        if(!s0.isCompleted()) {
            A.checkNotNull(throwable0);
            s0.resumeWith(Result.constructor-impl(r.createFailure(throwable0)));
        }
    }
}

