package net.daum.android.cafe.v5.presentation.screen.home;

import U7.a;

public final class n implements a {
    public final o b;
    public final boolean c;
    public final boolean d;

    public n(o o0, boolean z, boolean z1) {
        super();
        this.b = o0;
        this.c = z;
        this.d = z1;
    }

    @Override  // U7.a
    public final Object invoke() {
        return this.b.b.getCollapsedFraction() > 0.15f ? Boolean.valueOf(this.c) : Boolean.valueOf(this.d);
    }
}

