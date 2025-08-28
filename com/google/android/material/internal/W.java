package com.google.android.material.internal;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import androidx.glance.session.m;
import java.util.Collection;

public final class w implements ValueAnimator.AnimatorUpdateListener {
    public final v b;
    public final View[] c;

    @SuppressLint({"LambdaLast"})
    public w(v v0, Collection collection0) {
        super();
        this.b = v0;
        this.c = (View[])collection0.toArray(new View[0]);
    }

    @SuppressLint({"LambdaLast"})
    public w(v v0, View[] arr_view) {
        super();
        this.b = v0;
        this.c = arr_view;
    }

    public static w alphaListener(Collection collection0) {
        return new w(new m(7), collection0);
    }

    public static w alphaListener(View[] arr_view) {
        return new w(new m(7), arr_view);
    }

    @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator0) {
        View[] arr_view = this.c;
        for(int v = 0; v < arr_view.length; ++v) {
            this.b.onAnimationUpdate(valueAnimator0, arr_view[v]);
        }
    }

    public static w scaleListener(Collection collection0) {
        return new w(new m(5), collection0);
    }

    public static w scaleListener(View[] arr_view) {
        return new w(new m(5), arr_view);
    }

    public static w translationXListener(Collection collection0) {
        return new w(new m(4), collection0);
    }

    public static w translationXListener(View[] arr_view) {
        return new w(new m(4), arr_view);
    }

    public static w translationYListener(Collection collection0) {
        return new w(new m(6), collection0);
    }

    public static w translationYListener(View[] arr_view) {
        return new w(new m(6), arr_view);
    }
}

