package k5;

import O4.d;
import X4.b;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.util.Log;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.V;

public final class l extends a {
    public final float g;
    public final float h;
    public float i;
    public Rect j;
    public Rect k;
    public Integer l;

    public l(View view0) {
        super(view0);
        Resources resources0 = view0.getResources();
        this.g = resources0.getDimension(d.m3_back_progress_main_container_min_edge_gap);
        this.h = resources0.getDimension(d.m3_back_progress_main_container_max_translation_y);
    }

    public final AnimatorSet b(View view0) {
        AnimatorSet animatorSet0 = new AnimatorSet();
        animatorSet0.playTogether(new Animator[]{ObjectAnimator.ofFloat(this.b, View.SCALE_X, new float[]{1.0f}), ObjectAnimator.ofFloat(this.b, View.SCALE_Y, new float[]{1.0f}), ObjectAnimator.ofFloat(this.b, View.TRANSLATION_X, new float[]{0.0f}), ObjectAnimator.ofFloat(this.b, View.TRANSLATION_Y, new float[]{0.0f})});
        animatorSet0.addListener(new k(view0));
        return animatorSet0;
    }

    public void cancelBackProgress(View view0) {
        if(this.a() == null) {
            return;
        }
        AnimatorSet animatorSet0 = this.b(view0);
        View view1 = this.b;
        if(view1 instanceof ClippableRoundedCornerLayout) {
            ValueAnimator valueAnimator0 = ValueAnimator.ofFloat(new float[]{((ClippableRoundedCornerLayout)view1).getCornerRadius(), ((float)this.getExpandedCornerSize())});
            valueAnimator0.addUpdateListener(new b(((ClippableRoundedCornerLayout)view1), 4));
            animatorSet0.playTogether(new Animator[]{valueAnimator0});
        }
        animatorSet0.setDuration(((long)this.e));
        animatorSet0.start();
        this.i = 0.0f;
        this.j = null;
        this.k = null;
    }

    public void finishBackProgress(long v, View view0) {
        AnimatorSet animatorSet0 = this.b(view0);
        animatorSet0.setDuration(v);
        animatorSet0.start();
        this.i = 0.0f;
        this.j = null;
        this.k = null;
    }

    public int getExpandedCornerSize() {
        if(this.l == null) {
            int[] arr_v = new int[2];
            View view0 = this.b;
            view0.getLocationOnScreen(arr_v);
            int v = 0;
            if(arr_v[1] == 0 && Build.VERSION.SDK_INT >= 0x1F) {
                WindowInsets windowInsets0 = view0.getRootWindowInsets();
                if(windowInsets0 != null) {
                    RoundedCorner roundedCorner0 = windowInsets0.getRoundedCorner(0);
                    int v1 = roundedCorner0 == null ? 0 : roundedCorner0.getRadius();
                    RoundedCorner roundedCorner1 = windowInsets0.getRoundedCorner(1);
                    int v2 = Math.max(v1, (roundedCorner1 == null ? 0 : roundedCorner1.getRadius()));
                    RoundedCorner roundedCorner2 = windowInsets0.getRoundedCorner(3);
                    int v3 = roundedCorner2 == null ? 0 : roundedCorner2.getRadius();
                    RoundedCorner roundedCorner3 = windowInsets0.getRoundedCorner(2);
                    if(roundedCorner3 != null) {
                        v = roundedCorner3.getRadius();
                    }
                    v = Math.max(v2, Math.max(v3, v));
                }
            }
            this.l = v;
        }
        return (int)this.l;
    }

    public Rect getInitialHideFromClipBounds() {
        return this.k;
    }

    public Rect getInitialHideToClipBounds() {
        return this.j;
    }

    public void startBackProgress(float f, View view0) {
        View view1 = this.b;
        this.j = V.calculateRectFromBounds(view1);
        if(view0 != null) {
            this.k = V.calculateOffsetRectFromBounds(view1, view0);
        }
        this.i = f;
    }

    public void startBackProgress(androidx.activity.d d0, View view0) {
        this.f = d0;
        this.startBackProgress(d0.getTouchY(), view0);
    }

    public void updateBackProgress(float f, boolean z, float f1, float f2) {
        float f3 = this.a.getInterpolation(f);
        View view0 = this.b;
        float f4 = (float)view0.getWidth();
        float f5 = (float)view0.getHeight();
        if(f4 > 0.0f && f5 > 0.0f) {
            float f6 = P4.a.lerp(1.0f, 0.9f, f3);
            float f7 = f1 - this.i;
            view0.setScaleX(f6);
            view0.setScaleY(f6);
            view0.setTranslationX(P4.a.lerp(0.0f, Math.max(0.0f, (f4 - 0.9f * f4) / 2.0f - this.g), f3) * ((float)(z ? 1 : -1)));
            view0.setTranslationY(P4.a.lerp(0.0f, Math.min(Math.max(0.0f, (f5 - f6 * f5) / 2.0f - this.g), this.h), Math.abs(f7) / f5) * Math.signum(f7));
            if(view0 instanceof ClippableRoundedCornerLayout) {
                ((ClippableRoundedCornerLayout)view0).updateCornerRadius(P4.a.lerp(this.getExpandedCornerSize(), f2, f3));
            }
        }
    }

    public void updateBackProgress(androidx.activity.d d0, View view0, float f) {
        if(this.f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        androidx.activity.d d1 = this.f;
        this.f = d0;
        if(d1 == null) {
            return;
        }
        if(view0 != null && view0.getVisibility() != 4) {
            view0.setVisibility(4);
        }
        this.updateBackProgress(d0.getProgress(), d0.getSwipeEdge() == 0, d0.getTouchY(), f);
    }
}

