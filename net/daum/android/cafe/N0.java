package net.daum.android.cafe;

import p7.k;
import q7.b;

public final class n0 implements k {
    public final o0 a;

    public n0(o0 o00) {
        super();
        this.a = o00;
    }

    @Override  // p7.k
    public Object get() {
        return k0.builder().applicationContextModule(new b(this.a)).build();
    }
}

