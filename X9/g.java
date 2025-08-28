package x9;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import android.widget.FrameLayout;
import com.airbnb.lottie.i;

public final class g implements Animator.AnimatorListener {
    public final FrameLayout b;
    public final i c;

    public g(FrameLayout frameLayout0, i i0) {
        super();
        this.b = frameLayout0;
        this.c = i0;
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationCancel(Animator animator0) {
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationEnd(Animator animator0) {
        this.b.removeView(this.c);
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationRepeat(Animator animator0) {
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationStart(Animator animator0) {
    }
}

