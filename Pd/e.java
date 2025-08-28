package Pd;

import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.LinearLayout.LayoutParams;

public final class e extends Animation {
    public static final int COLLAPSE = 1;
    public static final int EXPAND;
    public final View b;
    public final int c;
    public final int d;
    public final LinearLayout.LayoutParams e;

    public e(View view0, int v) {
        super();
        this.b = view0;
        int v1 = view0.getMeasuredHeight();
        this.c = v1;
        LinearLayout.LayoutParams linearLayout$LayoutParams0 = (LinearLayout.LayoutParams)view0.getLayoutParams();
        this.e = linearLayout$LayoutParams0;
        this.d = v;
        linearLayout$LayoutParams0.bottomMargin = v == 0 ? -v1 : 0;
        view0.setVisibility(0);
    }

    @Override  // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation0) {
        super.applyTransformation(f, transformation0);
        int v = this.d;
        int v1 = this.c;
        View view0 = this.b;
        LinearLayout.LayoutParams linearLayout$LayoutParams0 = this.e;
        if(Float.compare(f, 1.0f) < 0) {
            linearLayout$LayoutParams0.bottomMargin = v == 0 ? ((int)(((float)v1) * f)) - v1 : -((int)(((float)v1) * f));
            Log.d("ExpandCollapseAnimation", "anim height " + linearLayout$LayoutParams0.bottomMargin);
            view0.requestLayout();
            return;
        }
        if(v == 0) {
            linearLayout$LayoutParams0.bottomMargin = 0;
            view0.requestLayout();
            return;
        }
        linearLayout$LayoutParams0.bottomMargin = -v1;
        view0.setVisibility(8);
        view0.requestLayout();
    }
}

