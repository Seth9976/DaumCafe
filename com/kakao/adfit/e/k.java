package com.kakao.adfit.e;

import android.view.View.OnClickListener;
import android.view.View;

public final class k implements View.OnClickListener {
    public final int b;
    public final d c;

    public k(d d0, int v) {
        this.b = v;
        this.c = d0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                d.a(this.c, view0);
                return;
            }
            case 1: {
                d.b(this.c, view0);
                return;
            }
            case 2: {
                d.c(this.c, view0);
                return;
            }
            default: {
                d.d(this.c, view0);
            }
        }
    }
}

