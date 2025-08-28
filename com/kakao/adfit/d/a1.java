package com.kakao.adfit.d;

import U7.l;
import U7.q;
import com.kakao.adfit.a.b;
import com.kakao.adfit.a.h;
import com.kakao.adfit.a.i;
import com.kakao.adfit.a.k;
import kotlin.jvm.internal.A;

public final class a1 extends i {
    public a1() {
        super();
    }

    @Override  // com.kakao.adfit.a.i
    public h a(b b0, int v, l l0, q q0) {
        return this.a(((t0)b0), v, l0, q0);
    }

    public h a(t0 t00, int v, l l0, q q0) {
        A.checkNotNullParameter(t00, "config");
        A.checkNotNullParameter(l0, "onResponse");
        A.checkNotNullParameter(q0, "onError");
        k k0 = new k(t00);
        k0.a(v);
        return new z0(k0.a(), v, t00.m(), l0, q0);
    }
}

