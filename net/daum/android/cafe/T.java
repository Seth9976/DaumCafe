package net.daum.android.cafe;

import net.daum.android.cafe.v5.di.components.homemain.b;

public final class t implements z0 {
    public final F a;

    public t(F f0) {
        super();
        this.a = f0;
    }

    public A0 build() {
        return new v(this.a);
    }

    @Override  // net.daum.android.cafe.z0
    public b build() {
        return this.build();
    }
}

