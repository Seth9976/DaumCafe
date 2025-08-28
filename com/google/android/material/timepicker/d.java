package com.google.android.material.timepicker;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;

public final class d implements ValueAnimator.AnimatorUpdateListener {
    public final ClockHandView b;

    public d(ClockHandView clockHandView0) {
        super();
        this.b = clockHandView0;
    }

    @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator0) {
        this.b.getClass();
        float f = (float)(((Float)valueAnimator0.getAnimatedValue()));
        this.b.b(f, true);
    }
}

