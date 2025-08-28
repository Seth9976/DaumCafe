package net.daum.android.cafe.schedule.detail.List;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.animation.DecelerateInterpolator;

public final class f extends AnimatorListenerAdapter {
    public final h b;

    public f(h h0) {
        this.b = h0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        this.b.a.vHighlight.animate().alpha(0.0f).setDuration(500L).setInterpolator(new DecelerateInterpolator()).setListener(null);
    }
}

