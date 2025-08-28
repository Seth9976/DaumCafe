package com.google.android.material.behavior;

import O4.b;
import P4.a;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;
import k5.o;
import q0.c;

public class HideBottomViewOnScrollBehavior extends c {
    public static final int STATE_SCROLLED_DOWN = 1;
    public static final int STATE_SCROLLED_UP = 2;
    public final LinkedHashSet b;
    public int c;
    public int d;
    public TimeInterpolator e;
    public TimeInterpolator f;
    public int g;
    public int h;
    public int i;
    public ViewPropertyAnimator j;
    public static final int k;
    public static final int l;
    public static final int m;

    static {
        HideBottomViewOnScrollBehavior.k = b.motionDurationLong2;
        HideBottomViewOnScrollBehavior.l = b.motionDurationMedium4;
        HideBottomViewOnScrollBehavior.m = b.motionEasingEmphasizedInterpolator;
    }

    public HideBottomViewOnScrollBehavior() {
        super();
        this.b = new LinkedHashSet();
        this.g = 0;
        this.h = 2;
        this.i = 0;
    }

    public HideBottomViewOnScrollBehavior(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.b = new LinkedHashSet();
        this.g = 0;
        this.h = 2;
        this.i = 0;
    }

    public void addOnScrollStateChangedListener(S4.b b0) {
        this.b.add(b0);
    }

    public void clearOnScrollStateChangedListeners() {
        this.b.clear();
    }

    public boolean isScrolledDown() {
        return this.h == 1;
    }

    public boolean isScrolledUp() {
        return this.h == 2;
    }

    @Override  // q0.c
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, View view0, int v) {
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)view0.getLayoutParams();
        this.g = view0.getMeasuredHeight() + viewGroup$MarginLayoutParams0.bottomMargin;
        this.c = o.resolveThemeDuration(view0.getContext(), HideBottomViewOnScrollBehavior.k, 0xE1);
        this.d = o.resolveThemeDuration(view0.getContext(), HideBottomViewOnScrollBehavior.l, 0xAF);
        this.e = o.resolveThemeInterpolator(view0.getContext(), HideBottomViewOnScrollBehavior.m, a.LINEAR_OUT_SLOW_IN_INTERPOLATOR);
        this.f = o.resolveThemeInterpolator(view0.getContext(), HideBottomViewOnScrollBehavior.m, a.FAST_OUT_LINEAR_IN_INTERPOLATOR);
        return super.onLayoutChild(coordinatorLayout0, view0, v);
    }

    @Override  // q0.c
    public void onNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v, int v1, int v2, int v3, int v4, int[] arr_v) {
        if(v1 > 0) {
            this.slideDown(view0);
            return;
        }
        if(v1 < 0) {
            this.slideUp(view0);
        }
    }

    @Override  // q0.c
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, View view2, int v, int v1) {
        return v == 2;
    }

    public void removeOnScrollStateChangedListener(S4.b b0) {
        this.b.remove(b0);
    }

    public void setAdditionalHiddenOffsetY(View view0, int v) {
        this.i = v;
        if(this.h == 1) {
            view0.setTranslationY(((float)(this.g + v)));
        }
    }

    public void slideDown(View view0) {
        this.slideDown(view0, true);
    }

    public void slideDown(View view0, boolean z) {
        if(this.isScrolledDown()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator0 = this.j;
        if(viewPropertyAnimator0 != null) {
            viewPropertyAnimator0.cancel();
            view0.clearAnimation();
        }
        this.h = 1;
        Iterator iterator0 = this.b.iterator();
        if(!iterator0.hasNext()) {
            int v = this.g + this.i;
            if(z) {
                long v1 = (long)this.d;
                TimeInterpolator timeInterpolator0 = this.f;
                this.j = view0.animate().translationY(((float)v)).setInterpolator(timeInterpolator0).setDuration(v1).setListener(new S4.a(this));
                return;
            }
            view0.setTranslationY(((float)v));
            return;
        }
        Object object0 = iterator0.next();
        object0.getClass();
        throw new ClassCastException();
    }

    public void slideUp(View view0) {
        this.slideUp(view0, true);
    }

    public void slideUp(View view0, boolean z) {
        if(this.isScrolledUp()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator0 = this.j;
        if(viewPropertyAnimator0 != null) {
            viewPropertyAnimator0.cancel();
            view0.clearAnimation();
        }
        this.h = 2;
        Iterator iterator0 = this.b.iterator();
        if(!iterator0.hasNext()) {
            if(z) {
                long v = (long)this.c;
                TimeInterpolator timeInterpolator0 = this.e;
                this.j = view0.animate().translationY(0.0f).setInterpolator(timeInterpolator0).setDuration(v).setListener(new S4.a(this));
                return;
            }
            view0.setTranslationY(0.0f);
            return;
        }
        Object object0 = iterator0.next();
        object0.getClass();
        throw new ClassCastException();
    }
}

