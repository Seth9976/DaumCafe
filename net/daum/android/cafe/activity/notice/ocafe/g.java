package net.daum.android.cafe.activity.notice.ocafe;

import U7.l;

public final class g implements A7.g {
    public final int b;
    public final l c;

    public g(l l0, int v) {
        this.b = v;
        this.c = l0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        if(this.b != 0) {
            ((f)this.c).invoke(object0);
            return;
        }
        ((f)this.c).invoke(object0);
    }
}

