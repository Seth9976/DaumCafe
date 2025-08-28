package t9;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;

public final class b implements Animator.AnimatorListener {
    public final c b;

    public b(c c0) {
        super();
        this.b = c0;
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationCancel(Animator animator0) {
        this.b.c = false;
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationEnd(Animator animator0) {
        c c0 = this.b;
        c0.c = false;
        if(c0.j) {
            return;
        }
        Runnable runnable0 = c0.runnable;
        if(runnable0 != null) {
            c0.k.removeCallbacks(runnable0);
        }
        c0.k.postDelayed(c0.runnable, 4000L);
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationRepeat(Animator animator0) {
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationStart(Animator animator0) {
        this.b.h.setTranslationY(((float)this.b.i));
        this.b.h.setVisibility(0);
    }
}

