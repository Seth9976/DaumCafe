package r5;

import P4.a;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup.MarginLayoutParams;
import com.bumptech.glide.h;
import com.google.android.material.sidesheet.SideSheetBehavior;

public final class f implements ValueAnimator.AnimatorUpdateListener {
    public final SideSheetBehavior b;
    public final ViewGroup.MarginLayoutParams c;
    public final int d;
    public final View e;

    public f(SideSheetBehavior sideSheetBehavior0, ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0, int v, View view0) {
        super();
        this.b = sideSheetBehavior0;
        this.c = viewGroup$MarginLayoutParams0;
        this.d = v;
        this.e = view0;
    }

    @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator0) {
        h h0 = this.b.b;
        float f = valueAnimator0.getAnimatedFraction();
        h0.g0(this.c, a.lerp(this.d, 0, f));
        this.e.requestLayout();
    }
}

