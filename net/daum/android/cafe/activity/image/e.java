package net.daum.android.cafe.activity.image;

import Ib.m3;
import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import kotlin.jvm.internal.A;

public final class e implements Animator.AnimatorListener {
    public final ImageCommentView b;

    public e(ImageCommentView imageCommentView0) {
        super();
        this.b = imageCommentView0;
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationCancel(Animator animator0) {
        A.checkNotNullParameter(animator0, "animation");
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationEnd(Animator animator0) {
        A.checkNotNullParameter(animator0, "animation");
        ImageCommentView imageCommentView0 = this.b;
        if(imageCommentView0.isCollapsed()) {
            m3 m30 = imageCommentView0.b;
            A.checkNotNullExpressionValue(m30.llMore, "llMore");
            m30.llMore.setVisibility(0);
            imageCommentView0.a();
        }
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationRepeat(Animator animator0) {
        A.checkNotNullParameter(animator0, "animation");
    }

    @Override  // android.animation.Animator$AnimatorListener
    public void onAnimationStart(Animator animator0) {
        A.checkNotNullParameter(animator0, "animation");
    }
}

