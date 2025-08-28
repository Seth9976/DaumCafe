package t9;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;

public final class a implements Animator.AnimatorListener {
    public final c b;

    public a(c c0) {
        super();
        this.b = c0;
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationCancel(Animator animator0) {
        this.b.b = false;
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationEnd(Animator animator0) {
        this.b.b = false;
        this.b.h.setVisibility(8);
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationRepeat(Animator animator0) {
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationStart(Animator animator0) {
    }
}

