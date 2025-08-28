package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.settings.k;

public final class q implements M {
    public final B a;

    public q(B b0) {
        super();
        this.a = b0;
    }

    @Override  // com.google.firebase.crashlytics.internal.common.M
    public void onUncaughtException(k k0, Thread thread0, Throwable throwable0) {
        this.a.h(k0, thread0, throwable0, false);
    }
}

