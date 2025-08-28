package net.daum.android.cafe.v5.presentation.screen.otable.post;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.internal.A;

public final class j extends AnimatorListenerAdapter {
    public final OcafePostFavoriteGuidePopupComposeView b;

    public j(OcafePostFavoriteGuidePopupComposeView ocafePostFavoriteGuidePopupComposeView0) {
        this.b = ocafePostFavoriteGuidePopupComposeView0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        A.checkNotNullParameter(animator0, "animation");
        this.b.setVisibility(8);
    }
}

