package net.daum.android.cafe.v5.presentation.screen.composable.util;

import B.e;
import kotlin.jvm.internal.A;

public final class t implements w {
    public static final int $stable;
    public final int a;

    public t(int v) {
        super();
        this.a = v;
    }

    public final t copy(int v) {
        return new t(v);
    }

    public static t copy$default(t t0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = t0.a;
        }
        return t0.copy(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof t ? this.a == ((t)object0).a : false;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.composable.util.w
    public boolean filter(String s) {
        A.checkNotNullParameter(s, "value");
        return s.length() <= this.a;
    }

    @Override
    public int hashCode() {
        return this.a;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("LengthFilter(maxLength=");
        return e.l(this.a, ")", stringBuilder0);
    }
}

