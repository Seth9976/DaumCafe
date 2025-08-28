package net.daum.android.cafe.activity.webbrowser;

import kotlin.jvm.internal.A;

public final class b extends e {
    public static final int $stable = 8;
    public final Throwable a;

    public b(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "e");
        super(null);
        this.a = throwable0;
    }

    public final Throwable getE() {
        return this.a;
    }
}

