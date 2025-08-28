package com.kakao.adfit.b;

import U7.l;
import U7.q;
import com.kakao.adfit.a.b;
import com.kakao.adfit.a.h;
import com.kakao.adfit.a.k;
import com.kakao.adfit.p.a;
import kotlin.jvm.internal.A;

public final class i extends com.kakao.adfit.a.i {
    public i() {
        super();
    }

    @Override  // com.kakao.adfit.a.i
    public h a(b b0, int v, l l0, q q0) {
        return this.a(((com.kakao.adfit.b.b)b0), v, l0, q0);
    }

    public h a(com.kakao.adfit.b.b b0, int v, l l0, q q0) {
        A.checkNotNullParameter(b0, "config");
        A.checkNotNullParameter(l0, "onResponse");
        A.checkNotNullParameter(q0, "onError");
        k k0 = new k(b0);
        k0.a(v);
        h h0 = new g(k0.a(), v, l0, q0);
        if(b0.m() != 3000) {
            h0.a(new a(b0.m(), 0, 0.0f));
        }
        return h0;
    }
}

