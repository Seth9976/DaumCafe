package net.daum.android.cafe;

import net.daum.android.cafe.feature.login.di.b;

public final class w implements B0 {
    public final F a;

    public w(F f0) {
        super();
        this.a = f0;
    }

    public C0 build() {
        return new y(this.a);
    }

    @Override  // net.daum.android.cafe.B0
    public b build() {
        return this.build();
    }
}

