package net.daum.android.cafe.v5.data.repository;

import net.daum.android.cafe.v5.domain.usecase.compat.d;
import v7.N;

public final class c implements d {
    public final int a;
    public final i b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;

    public c(i i0, String s, String s1, String s2, int v, int v1) {
        this.a = v1;
        this.b = i0;
        this.c = s;
        this.d = s1;
        this.e = s2;
        this.f = v;
        super();
    }

    @Override  // net.daum.android.cafe.v5.domain.usecase.compat.d
    public final N provideApi() {
        return this.a == 0 ? this.b.b.getTargetClosestComments(this.c, this.d, this.e, this.f) : this.b.b.getTargetExactComments(this.c, this.d, this.e, this.f);
    }
}

