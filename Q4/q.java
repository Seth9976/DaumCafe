package Q4;

import B0.a;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.G0;
import androidx.core.view.K1;
import androidx.core.view.z;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.search.SearchBar.ScrollingViewBehavior;
import java.util.List;
import q0.f;

public abstract class q extends r {
    public final Rect e;
    public final Rect f;
    public int g;
    public int h;

    public q() {
        super();
        this.e = new Rect();
        this.f = new Rect();
        this.g = 0;
    }

    public q(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.e = new Rect();
        this.f = new Rect();
        this.g = 0;
    }

    @Override  // Q4.r
    public final void b(CoordinatorLayout coordinatorLayout0, View view0, int v) {
        AppBarLayout appBarLayout0 = this.c(coordinatorLayout0.getDependencies(view0));
        int v1 = 0;
        if(appBarLayout0 != null) {
            f f0 = (f)view0.getLayoutParams();
            int v2 = coordinatorLayout0.getPaddingLeft() + f0.leftMargin;
            int v3 = appBarLayout0.getBottom() + f0.topMargin;
            int v4 = coordinatorLayout0.getWidth() - coordinatorLayout0.getPaddingRight() - f0.rightMargin;
            int v5 = coordinatorLayout0.getHeight();
            int v6 = appBarLayout0.getBottom();
            int v7 = coordinatorLayout0.getPaddingBottom();
            Rect rect0 = this.e;
            rect0.set(v2, v3, v4, v6 + v5 - v7 - f0.bottomMargin);
            K1 k10 = coordinatorLayout0.getLastWindowInsets();
            if(k10 != null && G0.getFitsSystemWindows(coordinatorLayout0) && !G0.getFitsSystemWindows(view0)) {
                int v8 = rect0.left;
                rect0.left = k10.getSystemWindowInsetLeft() + v8;
                rect0.right -= k10.getSystemWindowInsetRight();
            }
            int v9 = f0.gravity == 0 ? 0x800033 : f0.gravity;
            int v10 = view0.getMeasuredWidth();
            int v11 = view0.getMeasuredHeight();
            Rect rect1 = this.f;
            z.apply(v9, v10, v11, rect0, rect1, v);
            if(this.h != 0) {
                v1 = a.clamp(((int)(this.d(appBarLayout0) * ((float)this.h))), 0, this.h);
            }
            view0.layout(rect1.left, rect1.top - v1, rect1.right, rect1.bottom - v1);
            this.g = rect1.top - appBarLayout0.getBottom();
            return;
        }
        coordinatorLayout0.onLayoutChild(view0, v);
        this.g = 0;
    }

    public abstract AppBarLayout c(List arg1);

    public float d(View view0) {
        return 1.0f;
    }

    public int e(View view0) {
        return view0.getMeasuredHeight();
    }

    public final int getOverlayTop() {
        return this.h;
    }

    @Override  // q0.c
    public boolean onMeasureChild(CoordinatorLayout coordinatorLayout0, View view0, int v, int v1, int v2, int v3) {
        int v4 = view0.getLayoutParams().height;
        if(v4 == -2 || v4 == -1) {
            AppBarLayout appBarLayout0 = this.c(coordinatorLayout0.getDependencies(view0));
            if(appBarLayout0 != null) {
                int v5 = View.MeasureSpec.getSize(v2);
                if(v5 <= 0) {
                    v5 = coordinatorLayout0.getHeight();
                }
                else if(G0.getFitsSystemWindows(appBarLayout0)) {
                    K1 k10 = coordinatorLayout0.getLastWindowInsets();
                    if(k10 != null) {
                        int v6 = k10.getSystemWindowInsetTop();
                        v5 += k10.getSystemWindowInsetBottom() + v6;
                    }
                }
                int v7 = this.e(appBarLayout0) + v5;
                int v8 = appBarLayout0.getMeasuredHeight();
                if(this instanceof SearchBar.ScrollingViewBehavior) {
                    view0.setTranslationY(((float)(-v8)));
                }
                else {
                    view0.setTranslationY(0.0f);
                    v7 -= v8;
                }
                coordinatorLayout0.onMeasureChild(view0, v, v1, View.MeasureSpec.makeMeasureSpec(v7, (v4 == -1 ? 0x40000000 : 0x80000000)), v3);
                return true;
            }
        }
        return false;
    }

    public final void setOverlayTop(int v) {
        this.h = v;
    }
}

