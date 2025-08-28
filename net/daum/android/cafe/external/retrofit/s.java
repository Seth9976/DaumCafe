package net.daum.android.cafe.external.retrofit;

import kotlin.jvm.internal.A;

public final class s extends u {
    public static final int $stable = 8;
    public final Throwable a;

    public s(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "throwable");
        super(null);
        this.a = throwable0;
    }

    public final Throwable getThrowable() {
        return this.a;
    }
}

