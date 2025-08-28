package k5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class i extends AnimatorListenerAdapter {
    public final j b;

    public i(j j0) {
        this.b = j0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        this.b.b.setTranslationY(0.0f);
        this.b.updateBackProgress(0.0f);
    }
}

