package v5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class k extends AnimatorListenerAdapter {
    public final l b;

    public k(l l0) {
        this.b = l0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        this.b.l();
        this.b.r.start();
    }
}

