package com.airbnb.lottie.compose;

import com.airbnb.lottie.F;
import kotlinx.coroutines.s;

public final class t implements F {
    public final s a;

    public t(s s0) {
        super();
        this.a = s0;
    }

    @Override  // com.airbnb.lottie.F
    public final void onResult(Object object0) {
        s s0 = this.a;
        if(!s0.isCompleted()) {
            s0.resumeWith(object0);
        }
    }
}

