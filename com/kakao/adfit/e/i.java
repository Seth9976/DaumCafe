package com.kakao.adfit.e;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout.LayoutParams;
import kotlin.jvm.internal.Ref.BooleanRef;

public final class i implements ValueAnimator.AnimatorUpdateListener {
    public final a b;
    public final int c;
    public final Ref.BooleanRef d;
    public final Rect e;
    public final int f;
    public final View g;
    public final float h;
    public final int i;
    public final int j;
    public final FrameLayout.LayoutParams k;
    public final FrameLayout.LayoutParams l;
    public final float m;
    public final float n;

    public i(a a0, int v, Ref.BooleanRef ref$BooleanRef0, Rect rect0, int v1, View view0, float f, int v2, int v3, FrameLayout.LayoutParams frameLayout$LayoutParams0, FrameLayout.LayoutParams frameLayout$LayoutParams1, float f1, float f2) {
        super();
        this.b = a0;
        this.c = v;
        this.d = ref$BooleanRef0;
        this.e = rect0;
        this.f = v1;
        this.g = view0;
        this.h = f;
        this.i = v2;
        this.j = v3;
        this.k = frameLayout$LayoutParams0;
        this.l = frameLayout$LayoutParams1;
        this.m = f1;
        this.n = f2;
    }

    @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator0) {
        a.e(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, valueAnimator0);
    }
}

