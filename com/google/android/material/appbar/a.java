package com.google.android.material.appbar;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

public final class a implements ValueAnimator.AnimatorUpdateListener {
    public final CoordinatorLayout b;
    public final AppBarLayout c;
    public final BaseBehavior d;

    public a(BaseBehavior appBarLayout$BaseBehavior0, CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0) {
        super();
        this.d = appBarLayout$BaseBehavior0;
        this.b = coordinatorLayout0;
        this.c = appBarLayout0;
    }

    @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator0) {
        int v = (int)(((Integer)valueAnimator0.getAnimatedValue()));
        this.d.h(this.b, this.c, v);
    }
}

