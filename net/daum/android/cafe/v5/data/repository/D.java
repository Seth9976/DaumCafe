package net.daum.android.cafe.v5.data.repository;

import R9.a;
import v7.N;

public final class d implements net.daum.android.cafe.v5.domain.usecase.compat.d {
    public final i a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;

    public d(i i0, String s, String s1, String s2, boolean z) {
        super();
        this.a = i0;
        this.b = s;
        this.c = s1;
        this.d = s2;
        this.e = z;
    }

    @Override  // net.daum.android.cafe.v5.domain.usecase.compat.d
    public final N provideApi() {
        a a0 = this.a.b;
        return this.e ? a0.setInterested(this.b, this.c, this.d, "ON") : a0.setInterested(this.b, this.c, this.d, "OFF");
    }
}

