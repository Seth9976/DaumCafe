package Gc;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.usecase.compat.d;
import v7.N;

public final class f implements d {
    public final g a;
    public final String b;
    public final String c;

    public f(g g0, String s, String s1) {
        super();
        this.a = g0;
        this.b = s;
        this.c = s1;
    }

    @Override  // net.daum.android.cafe.v5.domain.usecase.compat.d
    public final N provideApi() {
        N n0 = this.a.b.getGiftScheme(this.b, this.c);
        A.checkNotNullExpressionValue(n0, "getGiftScheme(...)");
        return n0;
    }
}

