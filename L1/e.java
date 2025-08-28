package L1;

import android.graphics.Rect;
import android.view.View;
import androidx.core.view.G0;
import androidx.core.view.K1;
import androidx.core.view.b0;
import androidx.viewpager.widget.ViewPager;

public final class e implements b0 {
    public final Rect b;
    public final ViewPager c;

    public e(ViewPager viewPager0) {
        super();
        this.c = viewPager0;
        this.b = new Rect();
    }

    @Override  // androidx.core.view.b0
    public K1 onApplyWindowInsets(View view0, K1 k10) {
        K1 k11 = G0.onApplyWindowInsets(view0, k10);
        if(k11.isConsumed()) {
            return k11;
        }
        int v = k11.getSystemWindowInsetLeft();
        Rect rect0 = this.b;
        rect0.left = v;
        rect0.top = k11.getSystemWindowInsetTop();
        rect0.right = k11.getSystemWindowInsetRight();
        rect0.bottom = k11.getSystemWindowInsetBottom();
        ViewPager viewPager0 = this.c;
        int v1 = viewPager0.getChildCount();
        for(int v2 = 0; v2 < v1; ++v2) {
            K1 k12 = G0.dispatchApplyWindowInsets(viewPager0.getChildAt(v2), k11);
            rect0.left = Math.min(k12.getSystemWindowInsetLeft(), rect0.left);
            rect0.top = Math.min(k12.getSystemWindowInsetTop(), rect0.top);
            rect0.right = Math.min(k12.getSystemWindowInsetRight(), rect0.right);
            rect0.bottom = Math.min(k12.getSystemWindowInsetBottom(), rect0.bottom);
        }
        return k11.replaceSystemWindowInsets(rect0.left, rect0.top, rect0.right, rect0.bottom);
    }
}

