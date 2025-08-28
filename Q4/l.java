package Q4;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.FrameLayout.LayoutParams;

public final class l extends FrameLayout.LayoutParams {
    public static final int COLLAPSE_MODE_OFF = 0;
    public static final int COLLAPSE_MODE_PARALLAX = 2;
    public static final int COLLAPSE_MODE_PIN = 1;
    public int a;
    public float b;

    public l(int v, int v1) {
        super(v, v1);
        this.a = 0;
        this.b = 0.5f;
    }

    public l(int v, int v1, int v2) {
        super(v, v1, v2);
        this.a = 0;
        this.b = 0.5f;
    }

    public l(l l0) {
        super(l0);
        this.a = 0;
        this.b = 0.5f;
        this.a = l0.a;
        this.b = l0.b;
    }

    public l(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.a = 0;
        this.b = 0.5f;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, O4.l.CollapsingToolbarLayout_Layout);
        this.a = typedArray0.getInt(O4.l.CollapsingToolbarLayout_Layout_layout_collapseMode, 0);
        this.setParallaxMultiplier(typedArray0.getFloat(O4.l.CollapsingToolbarLayout_Layout_layout_collapseParallaxMultiplier, 0.5f));
        typedArray0.recycle();
    }

    public l(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        super(viewGroup$LayoutParams0);
        this.a = 0;
        this.b = 0.5f;
    }

    public l(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
        super(viewGroup$MarginLayoutParams0);
        this.a = 0;
        this.b = 0.5f;
    }

    public l(FrameLayout.LayoutParams frameLayout$LayoutParams0) {
        super(frameLayout$LayoutParams0);
        this.a = 0;
        this.b = 0.5f;
    }

    public int getCollapseMode() {
        return this.a;
    }

    public float getParallaxMultiplier() {
        return this.b;
    }

    public void setCollapseMode(int v) {
        this.a = v;
    }

    public void setParallaxMultiplier(float f) {
        this.b = f;
    }
}

