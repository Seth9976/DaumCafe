package com.google.android.material.internal;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.view.View;
import kotlin.jvm.internal.z;

public final class p implements ValueAnimator.AnimatorUpdateListener {
    public final View b;
    public final View c;
    public final float[] d;

    public p(View view0, View view1) {
        super();
        this.b = view0;
        this.c = view1;
        this.d = new float[2];
    }

    @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator0) {
        float f = (float)(((Float)valueAnimator0.getAnimatedValue()));
        float[] arr_f = this.d;
        z.a(f, arr_f);
        View view0 = this.b;
        if(view0 != null) {
            view0.setAlpha(arr_f[0]);
        }
        View view1 = this.c;
        if(view1 != null) {
            view1.setAlpha(arr_f[1]);
        }
    }
}

