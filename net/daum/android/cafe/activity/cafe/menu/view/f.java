package net.daum.android.cafe.activity.cafe.menu.view;

import U7.a;
import android.view.View.OnClickListener;
import android.view.View;

public final class f implements View.OnClickListener {
    public final int b;
    public final CafeMenuTitleBar c;

    public f(CafeMenuTitleBar cafeMenuTitleBar0, int v) {
        this.b = v;
        this.c = cafeMenuTitleBar0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                a a0 = this.c.d;
                if(a0 != null) {
                    a0.invoke();
                }
                return;
            }
            case 1: {
                CafeMenuTitleBar.b(this.c);
                return;
            }
            case 2: {
                CafeMenuTitleBar.a(this.c);
                return;
            }
            default: {
                CafeMenuTitleBar.d(this.c);
            }
        }
    }
}

