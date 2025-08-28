package net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.internal.A;

public final class d extends AnimatorListenerAdapter {
    public final e b;

    public d(e e0) {
        this.b = e0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        A.checkNotNullParameter(animator0, "animation");
        e.access$getBinding$p(this.b).vCommentHighlight.animate().setStartDelay(100L).alpha(0.0f).setDuration(600L).setListener(null);
    }
}

