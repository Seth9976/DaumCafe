package r;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewPropertyAnimator;

public final class u1 extends AnimatorListenerAdapter {
    public boolean b;
    public int c;
    public final v1 d;

    public u1(v1 v10) {
        this.d = v10;
        super();
        this.b = false;
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationCancel(Animator animator0) {
        this.b = true;
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        if(this.b) {
            return;
        }
        this.d.k = null;
        this.d.setVisibility(this.c);
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationStart(Animator animator0) {
        this.d.setVisibility(0);
        this.b = false;
    }

    public u1 withFinalVisibility(ViewPropertyAnimator viewPropertyAnimator0, int v) {
        this.c = v;
        this.d.k = viewPropertyAnimator0;
        return this;
    }
}

