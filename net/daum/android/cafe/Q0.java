package net.daum.android.cafe;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class q0 {
    public q0(s s0) {
        super();
    }

    public final MainApplication getInstance() {
        MainApplication mainApplication0 = MainApplication.e;
        if(mainApplication0 == null) {
            A.throwUninitializedPropertyAccessException("instance");
            return null;
        }
        return mainApplication0;
    }
}

