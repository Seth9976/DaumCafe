package net.daum.android.cafe.widget.cafelayout.navigationbar;

import U7.a;
import android.widget.TextView;
import kotlin.L;

public final class b implements a {
    public final int b;
    public final g c;
    public final TextView d;

    public b(g g0, TextView textView0, int v) {
        this.b = v;
        this.c = g0;
        this.d = textView0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            this.c.onClickTitle(this.d);
            return L.INSTANCE;
        }
        this.c.onClickTitle(this.d);
        return L.INSTANCE;
    }
}

