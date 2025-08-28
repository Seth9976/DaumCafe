package y6;

import A7.q;
import android.view.View;
import v7.A;
import v7.H;
import x6.c;

public final class p extends A {
    public final int b;
    public final View c;
    public final q d;

    public p(View view0, q q0, int v) {
        this.b = v;
        super();
        this.c = view0;
        this.d = q0;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        switch(this.b) {
            case 0: {
                if(c.checkMainThread(h0)) {
                    o o0 = new o(this.c, this.d, h0);
                    h0.onSubscribe(o0);
                    this.c.setOnDragListener(o0);
                }
                return;
            }
            case 1: {
                if(c.checkMainThread(h0)) {
                    s s0 = new s(this.c, this.d, h0);
                    h0.onSubscribe(s0);
                    this.c.setOnHoverListener(s0);
                }
                return;
            }
            case 2: {
                if(c.checkMainThread(h0)) {
                    t t0 = new t(this.c, this.d, h0);
                    h0.onSubscribe(t0);
                    this.c.setOnKeyListener(t0);
                }
                return;
            }
            default: {
                if(c.checkMainThread(h0)) {
                    C c0 = new C(this.c, this.d, h0);
                    h0.onSubscribe(c0);
                    this.c.setOnTouchListener(c0);
                }
            }
        }
    }
}

