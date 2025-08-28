package s5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class f extends AnimatorListenerAdapter {
    public final int b;
    public final v c;

    public f(v v0, int v1) {
        this.c = v0;
        this.b = v1;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        this.c.a(this.b);
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationStart(Animator animator0) {
        this.c.j.animateContentOut(0, this.c.b);
    }
}

