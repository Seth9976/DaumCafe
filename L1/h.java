package L1;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup.LayoutParams;
import androidx.viewpager.widget.ViewPager;

public final class h extends ViewGroup.LayoutParams {
    public float a;
    public boolean b;
    public int c;
    public int d;
    public int gravity;
    public boolean isDecor;

    public h() {
        super(-1, -1);
        this.a = 0.0f;
    }

    public h(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.a = 0.0f;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, ViewPager.e0);
        this.gravity = typedArray0.getInteger(0, 0x30);
        typedArray0.recycle();
    }
}

