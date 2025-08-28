package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import q.C;
import q.F;
import q.n;
import q.o;
import q.p;
import q.t;
import r.O0;
import r.l2;
import r.u;
import r.v;
import r.w;
import r.x;
import r.y;

public class ActionMenuView extends LinearLayoutCompat implements F, o {
    public final int A;
    public y B;
    public p q;
    public Context r;
    public int s;
    public boolean t;
    public b u;
    public C v;
    public n w;
    public boolean x;
    public int y;
    public final int z;

    public ActionMenuView(Context context0) {
        this(context0, null);
    }

    public ActionMenuView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.setBaselineAligned(false);
        DisplayMetrics displayMetrics0 = context0.getResources().getDisplayMetrics();
        this.z = (int)(56.0f * displayMetrics0.density);
        this.A = (int)(displayMetrics0.density * 4.0f);
        this.r = context0;
        this.s = 0;
    }

    @Override  // androidx.appcompat.widget.LinearLayoutCompat
    public final O0 c() {
        O0 o00 = new w(-2, -2);
        o00.gravity = 16;
        return o00;
    }

    @Override  // androidx.appcompat.widget.LinearLayoutCompat
    public final boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return viewGroup$LayoutParams0 instanceof w;
    }

    @Override  // androidx.appcompat.widget.LinearLayoutCompat
    public final O0 d(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return ActionMenuView.f(viewGroup$LayoutParams0);
    }

    public void dismissPopupMenus() {
        b b0 = this.u;
        if(b0 != null) {
            b0.dismissPopupMenus();
        }
    }

    @Override  // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
        return false;
    }

    public static w f(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        if(viewGroup$LayoutParams0 != null) {
            w w0 = viewGroup$LayoutParams0 instanceof w ? new w(((w)viewGroup$LayoutParams0)) : new w(viewGroup$LayoutParams0);
            if(w0.gravity <= 0) {
                w0.gravity = 16;
            }
            return w0;
        }
        w w1 = new w(-2, -2);
        w1.gravity = 16;
        return w1;
    }

    public final boolean g(int v) {
        boolean z = false;
        if(v == 0) {
            return false;
        }
        View view0 = this.getChildAt(v - 1);
        View view1 = this.getChildAt(v);
        if(v < this.getChildCount() && view0 instanceof u) {
            z = ((u)view0).needsDividerAfter();
        }
        return v > 0 && view1 instanceof u ? z | ((u)view1).needsDividerBefore() : z;
    }

    @Override  // androidx.appcompat.widget.LinearLayoutCompat
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = new w(-2, -2);
        viewGroup$LayoutParams0.gravity = 16;
        return viewGroup$LayoutParams0;
    }

    @Override  // androidx.appcompat.widget.LinearLayoutCompat
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return this.generateLayoutParams(attributeSet0);
    }

    @Override  // androidx.appcompat.widget.LinearLayoutCompat
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return ActionMenuView.f(viewGroup$LayoutParams0);
    }

    @Override  // androidx.appcompat.widget.LinearLayoutCompat
    public O0 generateLayoutParams(AttributeSet attributeSet0) {
        return this.generateLayoutParams(attributeSet0);
    }

    public w generateLayoutParams(AttributeSet attributeSet0) {
        return new w(this.getContext(), attributeSet0);
    }

    public w generateOverflowButtonLayoutParams() {
        w w0 = new w(-2, -2);
        w0.gravity = 16;
        w0.isOverflowButton = true;
        return w0;
    }

    public Menu getMenu() {
        if(this.q == null) {
            Context context0 = this.getContext();
            p p0 = new p(context0);
            this.q = p0;
            p0.setCallback(new x(this));
            b b0 = new b(context0);
            this.u = b0;
            b0.setReserveOverflow(true);
            b b1 = this.u;
            C c0 = this.v;
            if(c0 == null) {
                c0 = new v();  // 初始化器: Ljava/lang/Object;-><init>()V
            }
            b1.setCallback(c0);
            this.q.addMenuPresenter(this.u, this.r);
            this.u.setMenuView(this);
        }
        return this.q;
    }

    public Drawable getOverflowIcon() {
        this.getMenu();
        return this.u.getOverflowIcon();
    }

    public int getPopupTheme() {
        return this.s;
    }

    @Override  // q.F
    public int getWindowAnimations() {
        return 0;
    }

    public static int h(View view0, int v, int v1, int v2, int v3) {
        w w0 = (w)view0.getLayoutParams();
        int v4 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(v2) - v3, View.MeasureSpec.getMode(v2));
        ActionMenuItemView actionMenuItemView0 = view0 instanceof ActionMenuItemView ? ((ActionMenuItemView)view0) : null;
        boolean z = false;
        boolean z1 = actionMenuItemView0 != null && actionMenuItemView0.hasText();
        int v5 = 2;
        if(v1 <= 0 || z1 && v1 < 2) {
            v5 = 0;
        }
        else {
            view0.measure(View.MeasureSpec.makeMeasureSpec(v1 * v, 0x80000000), v4);
            int v6 = view0.getMeasuredWidth();
            int v7 = v6 / v;
            if(v6 % v != 0) {
                ++v7;
            }
            if(!z1 || v7 >= 2) {
                v5 = v7;
            }
        }
        if(!w0.isOverflowButton && z1) {
            z = true;
        }
        w0.expandable = z;
        w0.cellsUsed = v5;
        view0.measure(View.MeasureSpec.makeMeasureSpec(v * v5, 0x40000000), v4);
        return v5;
    }

    public boolean hideOverflowMenu() {
        return this.u != null && this.u.hideOverflowMenu();
    }

    @Override  // q.F
    public void initialize(p p0) {
        this.q = p0;
    }

    @Override  // q.o
    public boolean invokeItem(t t0) {
        return this.q.performItemAction(t0, 0);
    }

    public boolean isOverflowMenuShowPending() {
        return this.u != null && this.u.isOverflowMenuShowPending();
    }

    public boolean isOverflowMenuShowing() {
        return this.u != null && this.u.isOverflowMenuShowing();
    }

    public boolean isOverflowReserved() {
        return this.t;
    }

    @Override  // android.view.View
    public void onConfigurationChanged(Configuration configuration0) {
        super.onConfigurationChanged(configuration0);
        b b0 = this.u;
        if(b0 != null) {
            b0.updateMenuView(false);
            if(this.u.isOverflowMenuShowing()) {
                this.u.hideOverflowMenu();
                this.u.showOverflowMenu();
            }
        }
    }

    @Override  // android.view.ViewGroup
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.dismissPopupMenus();
    }

    @Override  // androidx.appcompat.widget.LinearLayoutCompat
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v15;
        int v14;
        if(!this.x) {
            super.onLayout(z, v, v1, v2, v3);
            return;
        }
        int v4 = this.getChildCount();
        int v5 = (v3 - v1) / 2;
        int v6 = this.getDividerWidth();
        int v7 = v2 - v;
        int v8 = v7 - this.getPaddingRight() - this.getPaddingLeft();
        boolean z1 = l2.isLayoutRtl(this);
        int v10 = 0;
        int v11 = 0;
        for(int v9 = 0; v9 < v4; ++v9) {
            View view0 = this.getChildAt(v9);
            if(view0.getVisibility() != 8) {
                w w0 = (w)view0.getLayoutParams();
                if(w0.isOverflowButton) {
                    int v12 = view0.getMeasuredWidth();
                    if(this.g(v9)) {
                        v12 += v6;
                    }
                    int v13 = view0.getMeasuredHeight();
                    if(z1) {
                        v14 = this.getPaddingLeft() + w0.leftMargin;
                        v15 = v14 + v12;
                    }
                    else {
                        v15 = this.getWidth() - this.getPaddingRight() - w0.rightMargin;
                        v14 = v15 - v12;
                    }
                    int v16 = v5 - v13 / 2;
                    view0.layout(v14, v16, v15, v13 + v16);
                    v8 -= v12;
                    v10 = 1;
                }
                else {
                    v8 -= view0.getMeasuredWidth() + w0.leftMargin + w0.rightMargin;
                    this.g(v9);
                    ++v11;
                }
            }
        }
        if(v4 == 1 && v10 == 0) {
            View view1 = this.getChildAt(0);
            int v17 = view1.getMeasuredWidth();
            int v18 = view1.getMeasuredHeight();
            int v19 = v7 / 2 - v17 / 2;
            int v20 = v5 - v18 / 2;
            view1.layout(v19, v20, v17 + v19, v18 + v20);
            return;
        }
        int v21 = v11 - (v10 ^ 1);
        int v22 = Math.max(0, (v21 <= 0 ? 0 : v8 / v21));
        if(z1) {
            int v23 = this.getWidth() - this.getPaddingRight();
            for(int v24 = 0; v24 < v4; ++v24) {
                View view2 = this.getChildAt(v24);
                w w1 = (w)view2.getLayoutParams();
                if(view2.getVisibility() != 8 && !w1.isOverflowButton) {
                    int v25 = v23 - w1.rightMargin;
                    int v26 = view2.getMeasuredWidth();
                    int v27 = view2.getMeasuredHeight();
                    int v28 = v5 - v27 / 2;
                    view2.layout(v25 - v26, v28, v25, v27 + v28);
                    v23 = v25 - (v26 + w1.leftMargin + v22);
                }
            }
            return;
        }
        int v29 = this.getPaddingLeft();
        for(int v30 = 0; v30 < v4; ++v30) {
            View view3 = this.getChildAt(v30);
            w w2 = (w)view3.getLayoutParams();
            if(view3.getVisibility() != 8 && !w2.isOverflowButton) {
                int v31 = v29 + w2.leftMargin;
                int v32 = view3.getMeasuredWidth();
                int v33 = view3.getMeasuredHeight();
                int v34 = v5 - v33 / 2;
                view3.layout(v31, v34, v31 + v32, v33 + v34);
                v29 = v32 + w2.rightMargin + v22 + v31;
            }
        }
    }

    @Override  // androidx.appcompat.widget.LinearLayoutCompat
    public final void onMeasure(int v, int v1) {
        int v39;
        int v38;
        int v32;
        int v31;
        int v23;
        boolean z = this.x;
        boolean z1 = View.MeasureSpec.getMode(v) == 0x40000000;
        this.x = z1;
        if(z != z1) {
            this.y = 0;
        }
        int v2 = View.MeasureSpec.getSize(v);
        if(this.x) {
            p p0 = this.q;
            if(p0 != null && v2 != this.y) {
                this.y = v2;
                p0.onItemsChanged(true);
            }
        }
        int v3 = this.getChildCount();
        if(this.x && v3 > 0) {
            int v4 = View.MeasureSpec.getMode(v1);
            int v5 = View.MeasureSpec.getSize(v);
            int v6 = View.MeasureSpec.getSize(v1);
            int v7 = this.getPaddingLeft();
            int v8 = this.getPaddingRight();
            int v9 = this.getPaddingTop();
            int v10 = this.getPaddingBottom() + v9;
            int v11 = ViewGroup.getChildMeasureSpec(v1, v10, -2);
            int v12 = v5 - (v8 + v7);
            int v13 = this.z;
            int v14 = v12 / v13;
            if(v14 == 0) {
                this.setMeasuredDimension(v12, 0);
                return;
            }
            int v15 = v12 % v13 / v14 + v13;
            int v16 = this.getChildCount();
            int v17 = 0;
            int v18 = 0;
            int v19 = 0;
            int v20 = 0;
            boolean z2 = false;
            long v22 = 0L;
            for(int v21 = 0; true; ++v21) {
                v23 = this.A;
                if(v21 >= v16) {
                    break;
                }
                View view0 = this.getChildAt(v21);
                if(view0.getVisibility() != 8) {
                    ++v18;
                    if(view0 instanceof ActionMenuItemView) {
                        view0.setPadding(v23, 0, v23, 0);
                    }
                    w w0 = (w)view0.getLayoutParams();
                    w0.a = false;
                    w0.extraPixels = 0;
                    w0.cellsUsed = 0;
                    w0.expandable = false;
                    w0.leftMargin = 0;
                    w0.rightMargin = 0;
                    w0.preventEdgeOffset = view0 instanceof ActionMenuItemView && ((ActionMenuItemView)view0).hasText();
                    int v24 = ActionMenuView.h(view0, v15, (w0.isOverflowButton ? 1 : v14), v11, v10);
                    v19 = Math.max(v19, v24);
                    if(w0.expandable) {
                        ++v20;
                    }
                    if(w0.isOverflowButton) {
                        z2 = true;
                    }
                    v14 -= v24;
                    v17 = Math.max(v17, view0.getMeasuredHeight());
                    if(v24 == 1) {
                        v22 |= (long)(1 << v21);
                    }
                }
            }
            int v25 = 0;
            while(true) {
                if(v20 <= 0 || v14 <= 0) {
                    goto label_106;
                }
                int v26 = 0x7FFFFFFF;
                int v28 = 0;
                long v29 = 0L;
                for(int v27 = 0; v27 < v16; ++v27) {
                    w w1 = (w)this.getChildAt(v27).getLayoutParams();
                    if(w1.expandable) {
                        int v30 = w1.cellsUsed;
                        if(v30 < v26) {
                            v29 = 1L << v27;
                            v26 = v30;
                            v28 = 1;
                        }
                        else if(v30 == v26) {
                            v29 |= 1L << v27;
                            ++v28;
                        }
                    }
                }
                v31 = v17;
                v32 = v25;
                v22 |= v29;
                if(v28 <= v14) {
                    int v33 = v26 + 1;
                    for(int v34 = 0; v34 < v16; ++v34) {
                        View view1 = this.getChildAt(v34);
                        w w2 = (w)view1.getLayoutParams();
                        if((v29 & ((long)(1 << v34))) != 0L) {
                            if(z2 && v18 == 2 && w2.preventEdgeOffset && v14 == 1) {
                                view1.setPadding(v23 + v15, 0, v23, 0);
                            }
                            ++w2.cellsUsed;
                            w2.a = true;
                            --v14;
                        }
                        else if(w2.cellsUsed == v33) {
                            v22 |= (long)(1 << v34);
                        }
                    }
                    v17 = v31;
                    v25 = 1;
                    continue;
                label_106:
                    v31 = v17;
                    v32 = v25;
                }
                break;
            }
            boolean z3 = !z2 && v18 == 1;
            if(v14 > 0 && v22 != 0L && (v14 < v18 - 1 || z3 || v19 > 1)) {
                float f = (float)Long.bitCount(v22);
                if(!z3) {
                    if(Long.compare(v22 & 1L, 0L) != 0 && !((w)this.getChildAt(0).getLayoutParams()).preventEdgeOffset) {
                        f -= 0.5f;
                    }
                    if((v22 & ((long)(1 << v16 - 1))) != 0L && !((w)this.getChildAt(v16 - 1).getLayoutParams()).preventEdgeOffset) {
                        f -= 0.5f;
                    }
                }
                int v35 = f > 0.0f ? ((int)(((float)(v14 * v15)) / f)) : 0;
                for(int v36 = 0; v36 < v16; ++v36) {
                    if((v22 & ((long)(1 << v36))) != 0L) {
                        View view2 = this.getChildAt(v36);
                        w w3 = (w)view2.getLayoutParams();
                        if(view2 instanceof ActionMenuItemView) {
                            w3.extraPixels = v35;
                            w3.a = true;
                            if(v36 == 0 && !w3.preventEdgeOffset) {
                                w3.leftMargin = -v35 / 2;
                            }
                            v32 = 1;
                        }
                        else if(w3.isOverflowButton) {
                            w3.extraPixels = v35;
                            w3.a = true;
                            w3.rightMargin = -v35 / 2;
                            v32 = 1;
                        }
                        else {
                            if(v36 != 0) {
                                w3.leftMargin = v35 / 2;
                            }
                            if(v36 != v16 - 1) {
                                w3.rightMargin = v35 / 2;
                            }
                        }
                    }
                }
            }
            if(v32 != 0) {
                for(int v37 = 0; v37 < v16; ++v37) {
                    View view3 = this.getChildAt(v37);
                    w w4 = (w)view3.getLayoutParams();
                    if(w4.a) {
                        view3.measure(View.MeasureSpec.makeMeasureSpec(w4.cellsUsed * v15 + w4.extraPixels, 0x40000000), v11);
                    }
                }
            }
            if(v4 == 0x40000000) {
                v39 = v6;
                v38 = v12;
            }
            else {
                v38 = v12;
                v39 = v31;
            }
            this.setMeasuredDimension(v38, v39);
            return;
        }
        for(int v40 = 0; v40 < v3; ++v40) {
            w w5 = (w)this.getChildAt(v40).getLayoutParams();
            w5.rightMargin = 0;
            w5.leftMargin = 0;
        }
        super.onMeasure(v, v1);
    }

    public p peekMenu() {
        return this.q;
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.u.setExpandedActionViewsExclusive(z);
    }

    public void setMenuCallbacks(C c0, n n0) {
        this.v = c0;
        this.w = n0;
    }

    public void setOnMenuItemClickListener(y y0) {
        this.B = y0;
    }

    public void setOverflowIcon(Drawable drawable0) {
        this.getMenu();
        this.u.setOverflowIcon(drawable0);
    }

    public void setOverflowReserved(boolean z) {
        this.t = z;
    }

    public void setPopupTheme(int v) {
        if(this.s != v) {
            this.s = v;
            if(v == 0) {
                this.r = this.getContext();
                return;
            }
            this.r = new ContextThemeWrapper(this.getContext(), v);
        }
    }

    public void setPresenter(b b0) {
        this.u = b0;
        b0.setMenuView(this);
    }

    public boolean showOverflowMenu() {
        return this.u != null && this.u.showOverflowMenu();
    }
}

