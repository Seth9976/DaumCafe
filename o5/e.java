package o5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;

public final class e extends AnimatorListenerAdapter {
    public final View b;
    public final AnimatorSet c;

    public e(View view0, AnimatorSet animatorSet0) {
        this.b = view0;
        this.c = animatorSet0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        this.b.setVisibility(8);
        this.c.start();
    }
}

