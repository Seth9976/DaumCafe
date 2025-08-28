package net.daum.android.cafe.v5.domain.base;

import kotlin.jvm.internal.s;

public final class q extends B {
    public static final int $stable = 8;
    public Throwable d;

    public q() {
        this(null, 1, null);
    }

    public q(Throwable throwable0) {
        super(null);
        this.d = throwable0;
    }

    public q(Throwable throwable0, int v, s s0) {
        if((v & 1) != 0) {
            throwable0 = null;
        }
        this(throwable0);
    }

    @Override  // net.daum.android.cafe.v5.domain.base.B
    public Throwable getThrowable() {
        return this.d;
    }

    @Override  // net.daum.android.cafe.v5.domain.base.B
    public void setThrowable(Throwable throwable0) {
        this.d = throwable0;
    }

    @Override
    public String toString() {
        return "CafeErrorCompat(throwable=" + this.getThrowable() + ")";
    }
}

