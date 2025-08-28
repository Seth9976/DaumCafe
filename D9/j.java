package D9;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class j extends AnimatorListenerAdapter {
    public final k b;

    public j(k k0) {
        this.b = k0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        this.b.b.vHighlight.animate().setStartDelay(100L).alpha(0.0f).setDuration(600L).setListener(null);
    }
}

