package U0;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import androidx.drawerlayout.widget.DrawerLayout;

public final class f extends ViewGroup.MarginLayoutParams {
    public float a;
    public boolean b;
    public int c;
    public int gravity;

    public f(int v, int v1) {
        super(v, v1);
        this.gravity = 0;
    }

    public f(int v, int v1, int v2) {
        this(v, v1);
        this.gravity = v2;
    }

    public f(f f0) {
        super(f0);
        this.gravity = 0;
        this.gravity = f0.gravity;
    }

    public f(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.gravity = 0;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, DrawerLayout.N);
        this.gravity = typedArray0.getInt(0, 0);
        typedArray0.recycle();
    }

    public f(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        super(viewGroup$LayoutParams0);
        this.gravity = 0;
    }

    public f(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
        super(viewGroup$MarginLayoutParams0);
        this.gravity = 0;
    }
}

