package s5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class p extends AnimatorListenerAdapter {
    public final v b;

    public p(v v0) {
        this.b = v0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        this.b.b();
    }
}

