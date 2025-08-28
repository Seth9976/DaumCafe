package net.daum.android.cafe.v5.presentation.screen.otable.post;

import kotlin.jvm.internal.s;

public abstract class w0 {
    public static final int $stable;
    public static final k0 Companion;

    static {
        w0.Companion = new k0(null);
    }

    public w0(s s0) {
        super();
    }

    // 去混淆评级： 低(20)
    public final boolean isRestricted() {
        return this instanceof u0 || this instanceof m0;
    }
}

