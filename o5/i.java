package o5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.search.b;

public final class i extends AnimatorListenerAdapter {
    public final b b;
    public final j c;

    public i(j j0, b b0) {
        this.c = j0;
        this.b = b0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        this.b.setVisibility(0);
        this.c.g = false;
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationStart(Animator animator0) {
        this.b.stopOnLoadAnimation();
    }
}

