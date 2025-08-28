package net.daum.android.cafe.util.setting;

import java.util.function.BiFunction;

public final class y implements BiFunction {
    public final x a;

    public y(x x0) {
        super();
        this.a = x0;
    }

    @Override
    public final Object apply(Object object0, Object object1) {
        return UserDataStoreManager.connectSrcToDestValueFlow.1.invokeSuspend$lambda$1(this.a, object0, object1);
    }
}

