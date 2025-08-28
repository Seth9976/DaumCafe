package y6;

import android.view.View;
import v7.A;
import v7.H;
import x6.c;

public final class k extends A {
    public final int b;
    public final View c;

    public k(View view0, int v) {
        this.b = v;
        super();
        this.c = view0;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        switch(this.b) {
            case 0: {
                if(c.checkMainThread(h0)) {
                    j j0 = new j(this.c, h0);
                    h0.onSubscribe(j0);
                    this.c.addOnAttachStateChangeListener(j0);
                }
                return;
            }
            case 1: {
                if(c.checkMainThread(h0)) {
                    n n0 = new n(this.c, h0);
                    h0.onSubscribe(n0);
                    this.c.setOnClickListener(n0);
                }
                return;
            }
            case 2: {
                if(c.checkMainThread(h0)) {
                    v v0 = new v(this.c, h0);
                    h0.onSubscribe(v0);
                    this.c.addOnLayoutChangeListener(v0);
                }
                return;
            }
            case 3: {
                if(c.checkMainThread(h0)) {
                    w w0 = new w(this.c, h0);
                    h0.onSubscribe(w0);
                    this.c.addOnLayoutChangeListener(w0);
                }
                return;
            }
            case 4: {
                if(c.checkMainThread(h0)) {
                    y6.A a0 = new y6.A(this.c, h0);
                    h0.onSubscribe(a0);
                    this.c.setOnScrollChangeListener(a0);
                }
                return;
            }
            case 5: {
                if(c.checkMainThread(h0)) {
                    B b0 = new B(this.c, h0);
                    h0.onSubscribe(b0);
                    this.c.setOnSystemUiVisibilityChangeListener(b0);
                }
                return;
            }
            case 6: {
                if(c.checkMainThread(h0)) {
                    D d0 = new D(this.c, h0);
                    h0.onSubscribe(d0);
                    this.c.getViewTreeObserver().addOnDrawListener(d0);
                }
                return;
            }
            default: {
                if(c.checkMainThread(h0)) {
                    E e0 = new E(this.c, h0);
                    h0.onSubscribe(e0);
                    this.c.getViewTreeObserver().addOnGlobalLayoutListener(e0);
                }
            }
        }
    }
}

