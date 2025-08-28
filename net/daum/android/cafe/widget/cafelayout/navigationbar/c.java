package net.daum.android.cafe.widget.cafelayout.navigationbar;

import U7.a;
import android.view.View;
import kotlin.L;

public final class c implements a {
    public final int b;
    public final i c;
    public final NavigationButtonType d;
    public final View e;

    public c(i i0, NavigationButtonType navigationButtonType0, View view0, int v) {
        this.b = v;
        this.c = i0;
        this.d = navigationButtonType0;
        this.e = view0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            e e0 = this.c.q;
            if(e0 != null) {
                e0.onClickButton(this.d, this.e);
            }
            return L.INSTANCE;
        }
        e e1 = this.c.q;
        if(e1 != null) {
            e1.onClickButton(this.d, this.e);
        }
        return L.INSTANCE;
    }
}

