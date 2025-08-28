package s5;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewParent;

public final class o implements Runnable {
    public final v b;

    public o(v v0) {
        super();
        this.b = v0;
    }

    @Override
    public void run() {
        v v0 = this.b;
        u u0 = v0.i;
        if(u0 == null) {
            return;
        }
        ViewParent viewParent0 = u0.getParent();
        u u1 = v0.i;
        if(viewParent0 != null) {
            u1.setVisibility(0);
        }
        if(u1.getAnimationMode() == 1) {
            ValueAnimator valueAnimator0 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
            valueAnimator0.setInterpolator(v0.d);
            valueAnimator0.addUpdateListener(new b(v0));
            ValueAnimator valueAnimator1 = ValueAnimator.ofFloat(new float[]{0.8f, 1.0f});
            valueAnimator1.setInterpolator(v0.f);
            valueAnimator1.addUpdateListener(new c(v0));
            AnimatorSet animatorSet0 = new AnimatorSet();
            animatorSet0.playTogether(new Animator[]{valueAnimator0, valueAnimator1});
            animatorSet0.setDuration(((long)v0.a));
            animatorSet0.addListener(new p(v0));
            animatorSet0.start();
            return;
        }
        int v1 = u1.getHeight();
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = u1.getLayoutParams();
        if(viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams) {
            v1 += ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).bottomMargin;
        }
        u1.setTranslationY(((float)v1));
        ValueAnimator valueAnimator2 = new ValueAnimator();
        valueAnimator2.setIntValues(new int[]{v1, 0});
        valueAnimator2.setInterpolator(v0.e);
        valueAnimator2.setDuration(((long)v0.c));
        valueAnimator2.addListener(new d(v0));
        valueAnimator2.addUpdateListener(new e(v0, v1));
        valueAnimator2.start();
    }
}

