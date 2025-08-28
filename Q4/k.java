package Q4;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import com.google.android.material.appbar.CollapsingToolbarLayout;

public final class k implements ValueAnimator.AnimatorUpdateListener {
    public final CollapsingToolbarLayout b;

    public k(CollapsingToolbarLayout collapsingToolbarLayout0) {
        super();
        this.b = collapsingToolbarLayout0;
    }

    @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator0) {
        int v = (int)(((Integer)valueAnimator0.getAnimatedValue()));
        this.b.setScrimAlpha(v);
    }
}

