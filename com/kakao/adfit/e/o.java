package com.kakao.adfit.e;

import android.view.View.OnClickListener;
import android.view.View;

public final class o implements View.OnClickListener {
    public final int b;
    public final h c;

    public o(h h0, int v) {
        this.b = v;
        this.c = h0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                h.g(this.c, view0);
                return;
            }
            case 1: {
                h.a(this.c, view0);
                return;
            }
            case 2: {
                h.b(this.c, view0);
                return;
            }
            case 3: {
                h.c(this.c, view0);
                return;
            }
            case 4: {
                h.d(this.c, view0);
                return;
            }
            case 5: {
                h.f(this.c, view0);
                return;
            }
            default: {
                h.e(this.c, view0);
            }
        }
    }
}

