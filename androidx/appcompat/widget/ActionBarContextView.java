package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.G0;
import androidx.core.view.a1;
import k.a;
import k.f;
import k.g;
import k.j;
import q.p;
import r.T1;
import r.c;
import r.l2;

public class ActionBarContextView extends c {
    public CharSequence j;
    public CharSequence k;
    public View l;
    public View m;
    public View n;
    public LinearLayout o;
    public TextView p;
    public TextView q;
    public final int r;
    public final int s;
    public boolean t;
    public final int u;

    public ActionBarContextView(Context context0) {
        this(context0, null);
    }

    public ActionBarContextView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, a.actionModeStyle);
    }

    public ActionBarContextView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        T1 t10 = T1.obtainStyledAttributes(context0, attributeSet0, j.ActionMode, v, 0);
        this.setBackground(t10.getDrawable(j.ActionMode_background));
        this.r = t10.getResourceId(j.ActionMode_titleTextStyle, 0);
        this.s = t10.getResourceId(j.ActionMode_subtitleTextStyle, 0);
        this.f = t10.getLayoutDimension(j.ActionMode_height, 0);
        this.u = t10.getResourceId(j.ActionMode_closeItemLayout, g.abc_action_mode_close_item_material);
        t10.recycle();
    }

    @Override  // r.c
    public void animateToVisibility(int v) {
        super.animateToVisibility(v);
    }

    @Override  // r.c
    public boolean canShowOverflowMenu() {
        return super.canShowOverflowMenu();
    }

    public void closeMode() {
        if(this.l == null) {
            this.killMode();
        }
    }

    @Override  // r.c
    public void dismissPopupMenus() {
        super.dismissPopupMenus();
    }

    public final void e() {
        if(this.o == null) {
            LayoutInflater.from(this.getContext()).inflate(g.abc_action_bar_title_item, this);
            LinearLayout linearLayout0 = (LinearLayout)this.getChildAt(this.getChildCount() - 1);
            this.o = linearLayout0;
            this.p = (TextView)linearLayout0.findViewById(f.action_bar_title);
            this.q = (TextView)this.o.findViewById(f.action_bar_subtitle);
            int v = this.r;
            if(v != 0) {
                this.p.setTextAppearance(this.getContext(), v);
            }
            int v1 = this.s;
            if(v1 != 0) {
                this.q.setTextAppearance(this.getContext(), v1);
            }
        }
        this.p.setText(this.j);
        this.q.setText(this.k);
        boolean z = TextUtils.isEmpty(this.j);
        boolean z1 = TextUtils.isEmpty(this.k);
        int v2 = 8;
        this.q.setVisibility((z1 ? 8 : 0));
        LinearLayout linearLayout1 = this.o;
        if(!z || !z1) {
            v2 = 0;
        }
        linearLayout1.setVisibility(v2);
        if(this.o.getParent() == null) {
            this.addView(this.o);
        }
    }

    @Override  // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return new ViewGroup.MarginLayoutParams(this.getContext(), attributeSet0);
    }

    @Override  // r.c
    public int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override  // r.c
    public int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.k;
    }

    public CharSequence getTitle() {
        return this.j;
    }

    @Override  // r.c
    public boolean hideOverflowMenu() {
        return this.e == null ? false : this.e.hideOverflowMenu();
    }

    public void initForMode(p.c c0) {
        View view0 = this.l;
        if(view0 == null) {
            View view1 = LayoutInflater.from(this.getContext()).inflate(this.u, this, false);
            this.l = view1;
            this.addView(view1);
        }
        else if(view0.getParent() == null) {
            this.addView(this.l);
        }
        View view2 = this.l.findViewById(f.action_mode_close_button);
        this.m = view2;
        view2.setOnClickListener(new r.g(c0));
        p p0 = (p)c0.getMenu();
        b b0 = this.e;
        if(b0 != null) {
            b0.dismissPopupMenus();
        }
        b b1 = new b(this.getContext());
        this.e = b1;
        b1.setReserveOverflow(true);
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = new ViewGroup.LayoutParams(-2, -1);
        p0.addMenuPresenter(this.e, this.c);
        ActionMenuView actionMenuView0 = (ActionMenuView)this.e.getMenuView(this);
        this.d = actionMenuView0;
        actionMenuView0.setBackground(null);
        this.addView(this.d, viewGroup$LayoutParams0);
    }

    @Override  // r.c
    public boolean isOverflowMenuShowPending() {
        return super.isOverflowMenuShowPending();
    }

    @Override  // r.c
    public boolean isOverflowMenuShowing() {
        return this.e == null ? false : this.e.isOverflowMenuShowing();
    }

    @Override  // r.c
    public boolean isOverflowReserved() {
        return super.isOverflowReserved();
    }

    public boolean isTitleOptional() {
        return this.t;
    }

    public void killMode() {
        this.removeAllViews();
        this.n = null;
        this.d = null;
        this.e = null;
        View view0 = this.m;
        if(view0 != null) {
            view0.setOnClickListener(null);
        }
    }

    @Override  // android.view.ViewGroup
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b b0 = this.e;
        if(b0 != null) {
            b0.hideOverflowMenu();
            this.e.hideSubMenus();
        }
    }

    @Override  // r.c
    public boolean onHoverEvent(MotionEvent motionEvent0) {
        return super.onHoverEvent(motionEvent0);
    }

    @Override  // android.view.ViewGroup
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        boolean z1 = l2.isLayoutRtl(this);
        int v4 = z1 ? v2 - v - this.getPaddingRight() : this.getPaddingLeft();
        int v5 = this.getPaddingTop();
        int v6 = v3 - v1 - this.getPaddingTop() - this.getPaddingBottom();
        if(this.l != null && this.l.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)this.l.getLayoutParams();
            int v7 = z1 ? viewGroup$MarginLayoutParams0.rightMargin : viewGroup$MarginLayoutParams0.leftMargin;
            int v8 = z1 ? viewGroup$MarginLayoutParams0.leftMargin : viewGroup$MarginLayoutParams0.rightMargin;
            int v9 = z1 ? v4 - v7 : v4 + v7;
            int v10 = c.d(v9, v5, v6, this.l, z1) + v9;
            v4 = z1 ? v10 - v8 : v10 + v8;
        }
        if(this.o != null && this.n == null && this.o.getVisibility() != 8) {
            v4 += c.d(v4, v5, v6, this.o, z1);
        }
        View view0 = this.n;
        if(view0 != null) {
            c.d(v4, v5, v6, view0, z1);
        }
        int v11 = z1 ? this.getPaddingLeft() : v2 - v - this.getPaddingRight();
        ActionMenuView actionMenuView0 = this.d;
        if(actionMenuView0 != null) {
            c.d(v11, v5, v6, actionMenuView0, !z1);
        }
    }

    @Override  // android.view.View
    public final void onMeasure(int v, int v1) {
        int v2 = 0x40000000;
        if(View.MeasureSpec.getMode(v) != 0x40000000) {
            throw new IllegalStateException(this.getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if(View.MeasureSpec.getMode(v1) == 0) {
            throw new IllegalStateException(this.getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int v3 = View.MeasureSpec.getSize(v);
        int v4 = this.f > 0 ? this.f : View.MeasureSpec.getSize(v1);
        int v5 = this.getPaddingTop();
        int v6 = this.getPaddingBottom() + v5;
        int v7 = v3 - this.getPaddingLeft() - this.getPaddingRight();
        int v8 = v4 - v6;
        int v9 = View.MeasureSpec.makeMeasureSpec(v8, 0x80000000);
        View view0 = this.l;
        if(view0 != null) {
            int v10 = c.c(view0, v7, v9);
            ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)this.l.getLayoutParams();
            v7 = v10 - (viewGroup$MarginLayoutParams0.leftMargin + viewGroup$MarginLayoutParams0.rightMargin);
        }
        if(this.d != null && this.d.getParent() == this) {
            v7 = c.c(this.d, v7, v9);
        }
        LinearLayout linearLayout0 = this.o;
        if(linearLayout0 != null && this.n == null) {
            if(this.t) {
                this.o.measure(0, v9);
                int v12 = this.o.getMeasuredWidth();
                boolean z = v12 <= v7;
                if(z) {
                    v7 -= v12;
                }
                this.o.setVisibility((z ? 0 : 8));
            }
            else {
                v7 = c.c(linearLayout0, v7, v9);
            }
        }
        View view1 = this.n;
        if(view1 != null) {
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = view1.getLayoutParams();
            int v13 = viewGroup$LayoutParams0.width;
            if(v13 >= 0) {
                v7 = Math.min(v13, v7);
            }
            int v14 = viewGroup$LayoutParams0.height;
            if(v14 == -2) {
                v2 = 0x80000000;
            }
            if(v14 >= 0) {
                v8 = Math.min(v14, v8);
            }
            this.n.measure(View.MeasureSpec.makeMeasureSpec(v7, (v13 == -2 ? 0x80000000 : 0x40000000)), View.MeasureSpec.makeMeasureSpec(v8, v2));
        }
        if(this.f <= 0) {
            int v15 = this.getChildCount();
            int v16 = 0;
            for(int v11 = 0; v11 < v15; ++v11) {
                int v17 = this.getChildAt(v11).getMeasuredHeight() + v6;
                if(v17 > v16) {
                    v16 = v17;
                }
            }
            this.setMeasuredDimension(v3, v16);
            return;
        }
        this.setMeasuredDimension(v3, v4);
    }

    @Override  // r.c
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        return super.onTouchEvent(motionEvent0);
    }

    @Override  // r.c
    public void postShowOverflowMenu() {
        super.postShowOverflowMenu();
    }

    @Override  // r.c
    public void setContentHeight(int v) {
        this.f = v;
    }

    public void setCustomView(View view0) {
        View view1 = this.n;
        if(view1 != null) {
            this.removeView(view1);
        }
        this.n = view0;
        if(view0 != null) {
            LinearLayout linearLayout0 = this.o;
            if(linearLayout0 != null) {
                this.removeView(linearLayout0);
                this.o = null;
            }
        }
        if(view0 != null) {
            this.addView(view0);
        }
        this.requestLayout();
    }

    public void setSubtitle(CharSequence charSequence0) {
        this.k = charSequence0;
        this.e();
    }

    public void setTitle(CharSequence charSequence0) {
        this.j = charSequence0;
        this.e();
        G0.setAccessibilityPaneTitle(this, charSequence0);
    }

    public void setTitleOptional(boolean z) {
        if(z != this.t) {
            this.requestLayout();
        }
        this.t = z;
    }

    @Override  // r.c
    public void setVisibility(int v) {
        super.setVisibility(v);
    }

    @Override  // r.c
    public a1 setupAnimatorToVisibility(int v, long v1) {
        return super.setupAnimatorToVisibility(v, v1);
    }

    @Override  // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override  // r.c
    public boolean showOverflowMenu() {
        return this.e == null ? false : this.e.showOverflowMenu();
    }
}

