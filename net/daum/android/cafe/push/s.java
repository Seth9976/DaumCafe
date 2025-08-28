package net.daum.android.cafe.push;

import kotlin.jvm.internal.A;

public abstract class s {
    public static final int $stable;

    public s(kotlin.jvm.internal.s s0) {
        super();
    }

    public String cause() {
        String s = this.getClass().getSimpleName();
        A.checkNotNullExpressionValue(s, "getSimpleName(...)");
        return s;
    }

    public final boolean isNotOK() {
        return !A.areEqual(this, r.INSTANCE);
    }
}

