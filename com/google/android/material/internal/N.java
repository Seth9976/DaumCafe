package com.google.android.material.internal;

import P4.a;
import Q4.b;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public final class n {
    public final View a;
    public final View b;
    public final ArrayList c;
    public final ArrayList d;
    public ValueAnimator.AnimatorUpdateListener e;
    public long f;
    public int g;
    public int h;

    public n(View view0, View view1) {
        super();
        this.a = view0;
        this.b = view1;
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    public final AnimatorSet a(boolean z) {
        AnimatorSet animatorSet0 = new AnimatorSet();
        View view0 = this.a;
        Rect rect0 = V.calculateRectFromBounds(view0, this.g);
        View view1 = this.b;
        Rect rect1 = V.calculateRectFromBounds(view1, this.h);
        Rect rect2 = new Rect(rect0);
        ValueAnimator valueAnimator0 = ValueAnimator.ofObject(new z(rect2), new Object[]{rect0, rect1});
        valueAnimator0.addUpdateListener(new b(2, this, rect2));
        ValueAnimator.AnimatorUpdateListener valueAnimator$AnimatorUpdateListener0 = this.e;
        if(valueAnimator$AnimatorUpdateListener0 != null) {
            valueAnimator0.addUpdateListener(valueAnimator$AnimatorUpdateListener0);
        }
        valueAnimator0.setDuration(this.f);
        valueAnimator0.setInterpolator(A.of(z, a.FAST_OUT_SLOW_IN_INTERPOLATOR));
        List list0 = V.getChildren(view1);
        ValueAnimator valueAnimator1 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        valueAnimator1.addUpdateListener(w.alphaListener(list0));
        valueAnimator1.setDuration(this.f);
        valueAnimator1.setInterpolator(A.of(z, a.LINEAR_INTERPOLATOR));
        int v = view1.getLeft();
        int v1 = view0.getLeft();
        ValueAnimator valueAnimator2 = ValueAnimator.ofFloat(new float[]{((float)(view0.getRight() - view1.getRight() + (v - v1))), 0.0f});
        valueAnimator2.addUpdateListener(w.translationXListener(this.d));
        valueAnimator2.setDuration(this.f);
        valueAnimator2.setInterpolator(A.of(z, a.FAST_OUT_SLOW_IN_INTERPOLATOR));
        animatorSet0.playTogether(new Animator[]{valueAnimator0, valueAnimator1, valueAnimator2});
        return animatorSet0;
    }

    public n addEndAnchoredViews(Collection collection0) {
        this.d.addAll(collection0);
        return this;
    }

    public n addEndAnchoredViews(View[] arr_view) {
        Collections.addAll(this.d, arr_view);
        return this;
    }

    public n addListener(AnimatorListenerAdapter animatorListenerAdapter0) {
        this.c.add(animatorListenerAdapter0);
        return this;
    }

    public Animator getCollapseAnimator() {
        Animator animator0 = this.a(false);
        animator0.addListener(new m(this));
        for(Object object0: this.c) {
            animator0.addListener(((AnimatorListenerAdapter)object0));
        }
        return animator0;
    }

    public Animator getExpandAnimator() {
        Animator animator0 = this.a(true);
        animator0.addListener(new l(this));
        for(Object object0: this.c) {
            animator0.addListener(((AnimatorListenerAdapter)object0));
        }
        return animator0;
    }

    public n setAdditionalUpdateListener(ValueAnimator.AnimatorUpdateListener valueAnimator$AnimatorUpdateListener0) {
        this.e = valueAnimator$AnimatorUpdateListener0;
        return this;
    }

    public n setCollapsedViewOffsetY(int v) {
        this.g = v;
        return this;
    }

    public n setDuration(long v) {
        this.f = v;
        return this;
    }

    public n setExpandedViewOffsetY(int v) {
        this.h = v;
        return this;
    }
}

