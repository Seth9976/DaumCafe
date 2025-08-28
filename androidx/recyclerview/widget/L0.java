package androidx.recyclerview.widget;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;

public final class l0 implements ValueAnimator.AnimatorUpdateListener {
    public final f0 b;

    public l0(f0 f00) {
        super();
        this.b = f00;
    }

    @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator0) {
        float f = valueAnimator0.getAnimatedFraction();
        this.b.setFraction(f);
    }
}

