package o5;

import P4.a;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.G0;
import androidx.core.view.G;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.A;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.M;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.internal.V;
import com.google.android.material.internal.o;
import com.google.android.material.internal.p;
import com.google.android.material.internal.w;
import com.google.android.material.internal.z;
import com.google.android.material.search.b;
import com.google.android.material.search.d;
import k5.l;
import y0.c;

public final class x {
    public final d a;
    public final View b;
    public final ClippableRoundedCornerLayout c;
    public final FrameLayout d;
    public final FrameLayout e;
    public final MaterialToolbar f;
    public final Toolbar g;
    public final TextView h;
    public final EditText i;
    public final ImageButton j;
    public final View k;
    public final TouchObserverFrameLayout l;
    public final l m;
    public AnimatorSet n;
    public b o;

    public x(d d0) {
        super();
        this.a = d0;
        this.b = d0.b;
        this.c = d0.c;
        this.d = d0.f;
        this.e = d0.g;
        this.f = d0.h;
        this.g = d0.i;
        this.h = d0.j;
        this.i = d0.k;
        this.j = d0.l;
        this.k = d0.m;
        this.l = d0.n;
        this.m = new l(d0.c);
    }

    public static void a(x x0, float f) {
        x0.j.setAlpha(f);
        x0.k.setAlpha(f);
        x0.l.setAlpha(f);
        if(x0.a.isMenuItemsAnimated()) {
            ActionMenuView actionMenuView0 = M.getActionMenuView(x0.f);
            if(actionMenuView0 != null) {
                actionMenuView0.setAlpha(f);
            }
        }
    }

    public final void b(AnimatorSet animatorSet0) {
        ImageButton imageButton0 = M.getNavigationIconButton(this.f);
        if(imageButton0 == null) {
            return;
        }
        Drawable drawable0 = c.unwrap(imageButton0.getDrawable());
        if(this.a.isAnimatedNavigationIcon()) {
            if(drawable0 instanceof n.b) {
                ValueAnimator valueAnimator0 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
                valueAnimator0.addUpdateListener(new X4.b(((n.b)drawable0), 5));
                animatorSet0.playTogether(new Animator[]{valueAnimator0});
            }
            if(drawable0 instanceof o) {
                ValueAnimator valueAnimator1 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
                valueAnimator1.addUpdateListener(new X4.b(((o)drawable0), 6));
                animatorSet0.playTogether(new Animator[]{valueAnimator1});
            }
        }
        else {
            if(drawable0 instanceof n.b) {
                ((n.b)drawable0).setProgress(1.0f);
            }
            if(drawable0 instanceof o) {
                ((o)drawable0).setProgress(1.0f);
            }
        }
    }

    public final AnimatorSet c(boolean z) {
        AnimatorSet animatorSet0 = new AnimatorSet();
        MaterialToolbar materialToolbar0 = this.f;
        ImageButton imageButton0 = M.getNavigationIconButton(materialToolbar0);
        if(imageButton0 != null) {
            ValueAnimator valueAnimator0 = ValueAnimator.ofFloat(new float[]{((float)this.f(imageButton0)), 0.0f});
            valueAnimator0.addUpdateListener(w.translationXListener(new View[]{imageButton0}));
            ValueAnimator valueAnimator1 = ValueAnimator.ofFloat(new float[]{((float)this.g()), 0.0f});
            valueAnimator1.addUpdateListener(w.translationYListener(new View[]{imageButton0}));
            animatorSet0.playTogether(new Animator[]{valueAnimator0, valueAnimator1});
        }
        ActionMenuView actionMenuView0 = M.getActionMenuView(materialToolbar0);
        if(actionMenuView0 != null) {
            ValueAnimator valueAnimator2 = ValueAnimator.ofFloat(new float[]{((float)this.e(actionMenuView0)), 0.0f});
            valueAnimator2.addUpdateListener(w.translationXListener(new View[]{actionMenuView0}));
            ValueAnimator valueAnimator3 = ValueAnimator.ofFloat(new float[]{((float)this.g()), 0.0f});
            valueAnimator3.addUpdateListener(w.translationYListener(new View[]{actionMenuView0}));
            animatorSet0.playTogether(new Animator[]{valueAnimator2, valueAnimator3});
        }
        animatorSet0.setDuration((z ? 300L : 0xFAL));
        animatorSet0.setInterpolator(A.of(z, a.FAST_OUT_SLOW_IN_INTERPOLATOR));
        return animatorSet0;
    }

    public void cancelBackProgress() {
        this.m.cancelBackProgress(this.o);
        AnimatorSet animatorSet0 = this.n;
        if(animatorSet0 != null) {
            animatorSet0.reverse();
        }
        this.n = null;
    }

    public final AnimatorSet d(boolean z) {
        AnimatorSet animatorSet0 = new AnimatorSet();
        if(this.n == null) {
            AnimatorSet animatorSet1 = new AnimatorSet();
            this.b(animatorSet1);
            animatorSet1.setDuration((z ? 300L : 0xFAL));
            animatorSet1.setInterpolator(A.of(z, a.FAST_OUT_SLOW_IN_INTERPOLATOR));
            animatorSet0.playTogether(new Animator[]{animatorSet1, this.c(z)});
        }
        ValueAnimator valueAnimator0 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        valueAnimator0.setDuration((z ? 300L : 0xFAL));
        valueAnimator0.setInterpolator(A.of(z, (z ? a.LINEAR_INTERPOLATOR : a.FAST_OUT_SLOW_IN_INTERPOLATOR)));
        valueAnimator0.addUpdateListener(w.alphaListener(new View[]{this.b}));
        l l0 = this.m;
        Rect rect0 = l0.getInitialHideToClipBounds();
        Rect rect1 = l0.getInitialHideFromClipBounds();
        d d0 = this.a;
        if(rect0 == null) {
            rect0 = V.calculateRectFromBounds(d0);
        }
        ClippableRoundedCornerLayout clippableRoundedCornerLayout0 = this.c;
        if(rect1 == null) {
            rect1 = V.calculateOffsetRectFromBounds(clippableRoundedCornerLayout0, this.o);
        }
        Rect rect2 = new Rect(rect1);
        float f = this.o.getCornerSize();
        float f1 = Math.max(clippableRoundedCornerLayout0.getCornerRadius(), l0.getExpandedCornerSize());
        ValueAnimator valueAnimator1 = ValueAnimator.ofObject(new z(rect2), new Object[]{rect1, rect0});
        valueAnimator1.addUpdateListener(new q(this, f, f1, rect2));
        valueAnimator1.setDuration((z ? 300L : 0xFAL));
        valueAnimator1.setInterpolator(A.of(z, a.FAST_OUT_SLOW_IN_INTERPOLATOR));
        ValueAnimator valueAnimator2 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        valueAnimator2.setDuration((z ? 50L : 42L));
        valueAnimator2.setStartDelay((z ? 0xFAL : 0L));
        valueAnimator2.setInterpolator(A.of(z, a.LINEAR_INTERPOLATOR));
        valueAnimator2.addUpdateListener(w.alphaListener(new View[]{this.j}));
        AnimatorSet animatorSet2 = new AnimatorSet();
        ValueAnimator valueAnimator3 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        valueAnimator3.setDuration((z ? 150L : 83L));
        valueAnimator3.setStartDelay((z ? 75L : 0L));
        valueAnimator3.setInterpolator(A.of(z, a.LINEAR_INTERPOLATOR));
        valueAnimator3.addUpdateListener(w.alphaListener(new View[]{this.k, this.l}));
        ValueAnimator valueAnimator4 = ValueAnimator.ofFloat(new float[]{((float)this.l.getHeight()) * 0.05f / 2.0f, 0.0f});
        valueAnimator4.setDuration((z ? 300L : 0xFAL));
        valueAnimator4.setInterpolator(A.of(z, a.FAST_OUT_SLOW_IN_INTERPOLATOR));
        valueAnimator4.addUpdateListener(w.translationYListener(new View[]{this.k}));
        ValueAnimator valueAnimator5 = ValueAnimator.ofFloat(new float[]{0.95f, 1.0f});
        valueAnimator5.setDuration((z ? 300L : 0xFAL));
        valueAnimator5.setInterpolator(A.of(z, a.FAST_OUT_SLOW_IN_INTERPOLATOR));
        valueAnimator5.addUpdateListener(w.scaleListener(new View[]{this.l}));
        animatorSet2.playTogether(new Animator[]{valueAnimator3, valueAnimator4, valueAnimator5});
        AnimatorSet animatorSet3 = this.i(this.d, z, false);
        Toolbar toolbar0 = this.g;
        AnimatorSet animatorSet4 = this.i(toolbar0, z, false);
        ValueAnimator valueAnimator6 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        valueAnimator6.setDuration((z ? 300L : 0xFAL));
        valueAnimator6.setInterpolator(A.of(z, a.FAST_OUT_SLOW_IN_INTERPOLATOR));
        if(d0.isMenuItemsAnimated()) {
            valueAnimator6.addUpdateListener(new p(M.getActionMenuView(toolbar0), M.getActionMenuView(this.f)));
        }
        animatorSet0.playTogether(new Animator[]{valueAnimator0, valueAnimator1, valueAnimator2, animatorSet2, animatorSet3, animatorSet4, valueAnimator6, this.i(this.i, z, true), this.i(this.h, z, true)});
        animatorSet0.addListener(new o5.w(this, z));
        return animatorSet0;
    }

    public final int e(View view0) {
        int v = G.getMarginEnd(((ViewGroup.MarginLayoutParams)view0.getLayoutParams()));
        return V.isLayoutRtl(this.o) ? this.o.getLeft() - v : this.o.getRight() - this.a.getWidth() + v;
    }

    public final int f(View view0) {
        int v = G.getMarginStart(((ViewGroup.MarginLayoutParams)view0.getLayoutParams()));
        int v1 = G0.getPaddingStart(this.o);
        return V.isLayoutRtl(this.o) ? this.o.getWidth() - this.o.getRight() + v - v1 : this.o.getLeft() - v + v1;
    }

    public void finishBackProgress() {
        long v = this.j().getTotalDuration();
        this.m.finishBackProgress(v, this.o);
        if(this.n != null) {
            this.c(false).start();
            this.n.resume();
        }
        this.n = null;
    }

    public final int g() {
        int v = this.e.getTop();
        int v1 = this.e.getBottom();
        int v2 = this.o.getTop();
        return (this.o.getBottom() + v2) / 2 - (v1 + v) / 2;
    }

    public final AnimatorSet h(boolean z) {
        AnimatorSet animatorSet0 = new AnimatorSet();
        ValueAnimator valueAnimator0 = ValueAnimator.ofFloat(new float[]{((float)this.c.getHeight()), 0.0f});
        valueAnimator0.addUpdateListener(w.translationYListener(new View[]{this.c}));
        animatorSet0.playTogether(new Animator[]{valueAnimator0});
        this.b(animatorSet0);
        animatorSet0.setInterpolator(A.of(z, a.FAST_OUT_SLOW_IN_INTERPOLATOR));
        animatorSet0.setDuration((z ? 350L : 300L));
        return animatorSet0;
    }

    public final AnimatorSet i(View view0, boolean z, boolean z1) {
        ValueAnimator valueAnimator0 = ValueAnimator.ofFloat(new float[]{((float)(z1 ? this.f(view0) : this.e(view0))), 0.0f});
        valueAnimator0.addUpdateListener(w.translationXListener(new View[]{view0}));
        ValueAnimator valueAnimator1 = ValueAnimator.ofFloat(new float[]{((float)this.g()), 0.0f});
        valueAnimator1.addUpdateListener(w.translationYListener(new View[]{view0}));
        AnimatorSet animatorSet0 = new AnimatorSet();
        animatorSet0.playTogether(new Animator[]{valueAnimator0, valueAnimator1});
        animatorSet0.setDuration((z ? 300L : 0xFAL));
        animatorSet0.setInterpolator(A.of(z, a.FAST_OUT_SLOW_IN_INTERPOLATOR));
        return animatorSet0;
    }

    public final AnimatorSet j() {
        d d0 = this.a;
        if(this.o != null) {
            if(d0.b()) {
                d0.clearFocusAndHideKeyboard();
            }
            AnimatorSet animatorSet0 = this.d(false);
            animatorSet0.addListener(new t(this));
            animatorSet0.start();
            return animatorSet0;
        }
        if(d0.b()) {
            d0.clearFocusAndHideKeyboard();
        }
        AnimatorSet animatorSet1 = this.h(false);
        animatorSet1.addListener(new v(this));
        animatorSet1.start();
        return animatorSet1;
    }

    public androidx.activity.d onHandleBackInvoked() {
        return this.m.onHandleBackInvoked();
    }

    public void updateBackProgress(androidx.activity.d d0) {
        if(d0.getProgress() <= 0.0f) {
            return;
        }
        b b0 = this.o;
        float f = b0.getCornerSize();
        this.m.updateBackProgress(d0, b0, f);
        AnimatorSet animatorSet0 = this.n;
        if(animatorSet0 == null) {
            d d1 = this.a;
            if(d1.b()) {
                d1.clearFocusAndHideKeyboard();
            }
            if(!d1.isAnimatedNavigationIcon()) {
                return;
            }
            AnimatorSet animatorSet1 = new AnimatorSet();
            this.b(animatorSet1);
            animatorSet1.setDuration(0xFAL);
            animatorSet1.setInterpolator(A.of(false, a.FAST_OUT_SLOW_IN_INTERPOLATOR));
            this.n = animatorSet1;
            animatorSet1.start();
            this.n.pause();
            return;
        }
        animatorSet0.setCurrentPlayTime(((long)(d0.getProgress() * ((float)this.n.getDuration()))));
    }
}

