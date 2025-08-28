package Q4;

import O4.l;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.LinearLayout.LayoutParams;

public final class g extends LinearLayout.LayoutParams {
    public static final int SCROLL_EFFECT_COMPRESS = 1;
    public static final int SCROLL_EFFECT_NONE = 0;
    public static final int SCROLL_FLAG_ENTER_ALWAYS = 4;
    public static final int SCROLL_FLAG_ENTER_ALWAYS_COLLAPSED = 8;
    public static final int SCROLL_FLAG_EXIT_UNTIL_COLLAPSED = 2;
    public static final int SCROLL_FLAG_NO_SCROLL = 0;
    public static final int SCROLL_FLAG_SCROLL = 1;
    public static final int SCROLL_FLAG_SNAP = 16;
    public static final int SCROLL_FLAG_SNAP_MARGINS = 0x20;
    public int a;
    public e b;
    public Interpolator c;

    public g(int v, int v1) {
        super(v, v1);
        this.a = 1;
    }

    public g(int v, int v1, float f) {
        super(v, v1, f);
        this.a = 1;
    }

    public g(g g0) {
        super(g0);
        this.a = 1;
        this.a = g0.a;
        this.b = g0.b;
        this.c = g0.c;
    }

    public g(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.a = 1;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, l.AppBarLayout_Layout);
        this.a = typedArray0.getInt(l.AppBarLayout_Layout_layout_scrollFlags, 0);
        this.setScrollEffect(typedArray0.getInt(l.AppBarLayout_Layout_layout_scrollEffect, 0));
        if(typedArray0.hasValue(l.AppBarLayout_Layout_layout_scrollInterpolator)) {
            this.c = AnimationUtils.loadInterpolator(context0, typedArray0.getResourceId(l.AppBarLayout_Layout_layout_scrollInterpolator, 0));
        }
        typedArray0.recycle();
    }

    public g(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        super(viewGroup$LayoutParams0);
        this.a = 1;
    }

    public g(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
        super(viewGroup$MarginLayoutParams0);
        this.a = 1;
    }

    public g(LinearLayout.LayoutParams linearLayout$LayoutParams0) {
        super(linearLayout$LayoutParams0);
        this.a = 1;
    }

    public e getScrollEffect() {
        return this.b;
    }

    public int getScrollFlags() {
        return this.a;
    }

    public Interpolator getScrollInterpolator() {
        return this.c;
    }

    public void setScrollEffect(int v) {
        this.b = v == 1 ? new f() : null;
    }

    public void setScrollEffect(e e0) {
        this.b = e0;
    }

    public void setScrollFlags(int v) {
        this.a = v;
    }

    public void setScrollInterpolator(Interpolator interpolator0) {
        this.c = interpolator0;
    }
}

