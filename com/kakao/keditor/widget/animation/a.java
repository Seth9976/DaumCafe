package com.kakao.keditor.widget.animation;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.view.View;

public final class a implements ValueAnimator.AnimatorUpdateListener {
    public final int b;
    public final View c;

    public a(View view0, int v) {
        this.b = v;
        this.c = view0;
        super();
    }

    @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator0) {
        switch(this.b) {
            case 0: {
                AnimationStandardKt.c(valueAnimator0, this.c);
                return;
            }
            case 1: {
                AnimationStandardKt.a(valueAnimator0, this.c);
                return;
            }
            case 2: {
                AnimationStandardKt.b(valueAnimator0, this.c);
                return;
            }
            default: {
                this.c.setAlpha(0.0f);
            }
        }
    }
}

