package s5;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;

public final class g implements ValueAnimator.AnimatorUpdateListener {
    public final v b;

    public g(v v0) {
        super();
        this.b = v0;
    }

    @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator0) {
        int v = (int)(((Integer)valueAnimator0.getAnimatedValue()));
        this.b.i.setTranslationY(((float)v));
    }
}

