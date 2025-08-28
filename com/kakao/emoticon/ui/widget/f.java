package com.kakao.emoticon.ui.widget;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.widget.TextView;
import kotlin.jvm.internal.A;

public final class f implements ValueAnimator.AnimatorUpdateListener {
    public final j b;

    public f(j j0) {
        super();
        this.b = j0;
    }

    @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator0) {
        A.checkNotNullParameter(valueAnimator0, "animation");
        j j0 = this.b;
        TextView textView0 = j.access$getBinding$p(j0).tvEmoticonMoreOver;
        A.checkNotNullExpressionValue(textView0, "binding.tvEmoticonMoreOver");
        Object object0 = valueAnimator0.getAnimatedValue();
        if(object0 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }
        textView0.setAlpha(((float)(((Float)object0))));
        j.access$getBinding$p(j0).tvEmoticonMoreOver.requestLayout();
    }
}

