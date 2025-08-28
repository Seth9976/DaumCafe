package net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel;

import kotlin.jvm.internal.s;

public abstract class i {
    public static final int $stable;

    public i(s s0) {
        super();
    }

    public final boolean isDescForbidden() {
        return this instanceof e;
    }

    // 去混淆评级： 低(20)
    public final boolean isNameDuplicateOrForbidden() {
        return this instanceof f || this instanceof h;
    }

    public final boolean isNone() {
        return this instanceof c;
    }
}

