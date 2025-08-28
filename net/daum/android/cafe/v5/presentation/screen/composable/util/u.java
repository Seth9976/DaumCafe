package net.daum.android.cafe.v5.presentation.screen.composable.util;

import B.e;
import kotlin.jvm.internal.A;

public final class u implements w {
    public static final int $stable;
    public final int a;

    public u(int v) {
        super();
        this.a = v;
    }

    public final u copy(int v) {
        return new u(v);
    }

    public static u copy$default(u u0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = u0.a;
        }
        return u0.copy(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof u ? this.a == ((u)object0).a : false;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.composable.util.w
    public boolean filter(String s) {
        A.checkNotNullParameter(s, "value");
        int v1 = 0;
        for(int v = 0; v < s.length(); ++v) {
            if(s.charAt(v) == 10) {
                ++v1;
            }
        }
        return v1 <= this.a;
    }

    @Override
    public int hashCode() {
        return this.a;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("MaxLinesFilter(maxLines=");
        return e.l(this.a, ")", stringBuilder0);
    }
}

