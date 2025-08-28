package V6;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;

public final class o implements Animator.AnimatorListener {
    public final p b;

    public o(p p0) {
        super();
        this.b = p0;
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationCancel(Animator animator0) {
        this.b.k = false;
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationEnd(Animator animator0) {
        this.b.k = true;
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationRepeat(Animator animator0) {
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationStart(Animator animator0) {
        this.b.k = false;
    }
}

