package U6;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.view.View;

public final class h extends j {
    public final View b;
    public final AnimatorSet c;

    public h(View view0, AnimatorSet animatorSet0) {
        super();
        this.b = view0;
        this.c = animatorSet0;
    }

    @Override  // U6.j
    public void onAnimationEnd(Animator animator0) {
        this.b.setVisibility(0);
        this.c.start();
    }
}

