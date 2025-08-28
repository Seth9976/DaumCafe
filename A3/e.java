package a3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

public final class e extends AnimatorListenerAdapter {
    public boolean b;
    public final View c;

    public e(View view0) {
        this.c = view0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationCancel(Animator animator0) {
        super.onAnimationCancel(animator0);
        this.b = true;
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        super.onAnimationEnd(animator0);
        if(!this.b) {
            this.c.setVisibility(4);
        }
        this.b = false;
    }
}

