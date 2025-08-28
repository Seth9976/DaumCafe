package i5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class z extends AnimatorListenerAdapter {
    public final boolean b;
    public final u c;
    public final I d;

    public z(I i0, boolean z, u u0) {
        this.d = i0;
        this.b = z;
        this.c = u0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        this.d.r = 0;
        this.d.l = null;
        u u0 = this.c;
        if(u0 != null) {
            u0.onShown();
        }
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationStart(Animator animator0) {
        this.d.v.internalSetVisibility(0, this.b);
        this.d.r = 2;
        this.d.l = animator0;
    }
}

