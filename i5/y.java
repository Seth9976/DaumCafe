package i5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class y extends AnimatorListenerAdapter {
    public boolean b;
    public final boolean c;
    public final u d;
    public final I e;

    public y(I i0, boolean z, u u0) {
        this.e = i0;
        this.c = z;
        this.d = u0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationCancel(Animator animator0) {
        this.b = true;
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        I i0 = this.e;
        i0.r = 0;
        i0.l = null;
        if(!this.b) {
            i0.v.internalSetVisibility((this.c ? 8 : 4), this.c);
            u u0 = this.d;
            if(u0 != null) {
                u0.onHidden();
            }
        }
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationStart(Animator animator0) {
        this.e.v.internalSetVisibility(0, this.c);
        this.e.r = 1;
        this.e.l = animator0;
        this.b = false;
    }
}

