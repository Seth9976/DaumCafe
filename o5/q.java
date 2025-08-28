package o5;

import P4.a;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.graphics.Rect;

public final class q implements ValueAnimator.AnimatorUpdateListener {
    public final x b;
    public final float c;
    public final float d;
    public final Rect e;

    public q(x x0, float f, float f1, Rect rect0) {
        super();
        this.b = x0;
        this.c = f;
        this.d = f1;
        this.e = rect0;
    }

    @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator0) {
        this.b.getClass();
        float f = valueAnimator0.getAnimatedFraction();
        this.b.c.updateClipBoundsAndCornerRadius(this.e, a.lerp(this.c, this.d, f));
    }
}

