package u5;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.view.View;

public final class h implements ValueAnimator.AnimatorUpdateListener {
    public final View b;
    public final View c;
    public final i d;

    public h(i i0, View view0, View view1) {
        super();
        this.d = i0;
        this.b = view0;
        this.c = view1;
    }

    @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator0) {
        float f = valueAnimator0.getAnimatedFraction();
        this.d.c(this.b, f, this.c);
    }
}

