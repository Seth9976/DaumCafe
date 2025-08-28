package com.kakao.adfit.e;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup.LayoutParams;

public final class j implements ValueAnimator.AnimatorUpdateListener {
    public final int b;
    public final int c;
    public final ViewGroup.LayoutParams d;
    public final a e;
    public final float f;
    public final float g;
    public final Rect h;
    public final int i;
    public final int j;
    public final View k;
    public final float l;
    public final float m;

    public j(int v, int v1, ViewGroup.LayoutParams viewGroup$LayoutParams0, a a0, float f, float f1, Rect rect0, int v2, int v3, View view0, float f2, float f3) {
        super();
        this.b = v;
        this.c = v1;
        this.d = viewGroup$LayoutParams0;
        this.e = a0;
        this.f = f;
        this.g = f1;
        this.h = rect0;
        this.i = v2;
        this.j = v3;
        this.k = view0;
        this.l = f2;
        this.m = f3;
    }

    @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator0) {
        a.a(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, valueAnimator0);
    }
}

