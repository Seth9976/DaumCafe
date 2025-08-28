package androidx.recyclerview.widget;

import android.animation.Animator;
import android.view.View;

public final class f0 extends m0 {
    public final int o;
    public final z1 p;
    public final o0 q;

    public f0(o0 o00, z1 z10, int v, int v1, float f, float f1, float f2, float f3, int v2, z1 z11) {
        this.q = o00;
        this.o = v2;
        this.p = z11;
        super(z10, v1, f, f1, f2, f3);
    }

    @Override  // androidx.recyclerview.widget.m0
    public void onAnimationEnd(Animator animator0) {
        super.onAnimationEnd(animator0);
        if(this.l) {
            return;
        }
        int v = this.o;
        z1 z10 = this.p;
        o0 o00 = this.q;
        if(v <= 0) {
            o00.m.clearView(o00.r, z10);
        }
        else {
            o00.a.add(z10.itemView);
            this.i = true;
            o00.r.post(new g0(o00, this, v));
        }
        View view0 = z10.itemView;
        if(o00.w == view0) {
            o00.i(view0);
        }
    }
}

