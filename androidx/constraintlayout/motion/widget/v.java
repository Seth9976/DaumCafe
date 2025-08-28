package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.constraintlayout.widget.r;
import androidx.constraintlayout.widget.y;

public final class V implements y {
    public final U a;
    public final int b;
    public final boolean c;
    public final int d;
    public final W e;

    public V(W w0, U u0, int v, boolean z, int v1) {
        super();
        this.e = w0;
        this.a = u0;
        this.b = v;
        this.c = z;
        this.d = v1;
    }

    @Override  // androidx.constraintlayout.widget.y
    public void onNewValue(int v, int v1, int v2) {
        U u0 = this.a;
        u0.setSharedValueCurrent(v1);
        if(this.b == v && u0.getSharedValueCurrent() != v1) {
            W w0 = this.e;
            int v3 = 0;
            int v4 = this.d;
            if(this.c) {
                if(v4 == v1) {
                    int v5 = w0.a.getChildCount();
                    while(v3 < v5) {
                        H h0 = w0.a;
                        View view0 = h0.getChildAt(v3);
                        if(u0.c(view0)) {
                            int v6 = h0.getCurrentState();
                            r r0 = h0.getConstraintSet(v6);
                            this.a.a(w0, w0.a, v6, r0, new View[]{view0});
                        }
                        ++v3;
                    }
                }
            }
            else if(v4 != v1) {
                int v7 = w0.a.getChildCount();
                while(v3 < v7) {
                    H h1 = w0.a;
                    View view1 = h1.getChildAt(v3);
                    if(u0.c(view1)) {
                        int v8 = h1.getCurrentState();
                        r r1 = h1.getConstraintSet(v8);
                        this.a.a(w0, w0.a, v8, r1, new View[]{view1});
                    }
                    ++v3;
                }
            }
        }
    }
}

