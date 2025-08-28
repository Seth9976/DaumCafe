package net.daum.android.cafe.activity.cafe.view;

import U7.a;

public final class f implements a {
    public final int b;
    public final h c;

    public f(h h0, int v) {
        this.b = v;
        this.c = h0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            h.b(this.c);
            return null;
        }
        h.a(this.c);
        return null;
    }
}

