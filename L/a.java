package l;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import k.j;

public class a extends ViewGroup.MarginLayoutParams {
    public int gravity;

    public a(int v) {
        this(-2, -1, v);
    }

    public a(int v, int v1) {
        super(v, v1);
        this.gravity = 0x800013;
    }

    public a(int v, int v1, int v2) {
        super(v, v1);
        this.gravity = v2;
    }

    public a(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.gravity = 0;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, j.ActionBarLayout);
        this.gravity = typedArray0.getInt(j.ActionBarLayout_android_layout_gravity, 0);
        typedArray0.recycle();
    }

    public a(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        super(viewGroup$LayoutParams0);
        this.gravity = 0;
    }

    public a(a a0) {
        super(a0);
        this.gravity = 0;
        this.gravity = a0.gravity;
    }
}

