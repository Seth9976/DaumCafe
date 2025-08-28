package u5;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import com.google.android.material.tabs.TabLayout;

public final class c implements ValueAnimator.AnimatorUpdateListener {
    public final TabLayout b;

    public c(TabLayout tabLayout0) {
        super();
        this.b = tabLayout0;
    }

    @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator0) {
        int v = (int)(((Integer)valueAnimator0.getAnimatedValue()));
        this.b.scrollTo(v, 0);
    }
}

