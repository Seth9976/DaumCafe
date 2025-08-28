package com.kakao.adfit.e;

import android.view.View.OnClickListener;
import android.view.View;
import com.kakao.adfit.d.z.a;

public final class m implements View.OnClickListener {
    public final int b;
    public final a c;
    public final int d;

    public m(a z$a0, int v, int v1) {
        this.b = v1;
        this.c = z$a0;
        this.d = v;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                b.a(this.c, this.d, view0);
                return;
            }
            case 1: {
                b.b(this.c, this.d, view0);
                return;
            }
            case 2: {
                b.c(this.c, this.d, view0);
                return;
            }
            default: {
                b.d(this.c, this.d, view0);
            }
        }
    }
}

