package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode.Callback;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import k.f;
import k.j;
import r.e;
import r.v1;

public class ActionBarContainer extends FrameLayout {
    public boolean b;
    public v1 c;
    public View d;
    public View e;
    public Drawable f;
    public Drawable g;
    public Drawable h;
    public final boolean i;
    public boolean j;
    public final int k;

    public ActionBarContainer(Context context0) {
        this(context0, null);
    }

    public ActionBarContainer(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.setBackground(new e(this));
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, j.ActionBar);
        this.f = typedArray0.getDrawable(j.ActionBar_background);
        this.g = typedArray0.getDrawable(j.ActionBar_backgroundStacked);
        this.k = typedArray0.getDimensionPixelSize(j.ActionBar_height, -1);
        boolean z = true;
        if(this.getId() == f.split_action_bar) {
            this.i = true;
            this.h = typedArray0.getDrawable(j.ActionBar_backgroundSplit);
        }
        typedArray0.recycle();
        if(!this.i) {
            if(this.f != null || this.g != null) {
                z = false;
            }
        }
        else if(this.h != null) {
            z = false;
        }
        this.setWillNotDraw(z);
    }

    public static int a(View view0) {
        FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
        return view0.getMeasuredHeight() + frameLayout$LayoutParams0.topMargin + frameLayout$LayoutParams0.bottomMargin;
    }

    @Override  // android.view.ViewGroup
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        if(this.f != null && this.f.isStateful()) {
            this.f.setState(this.getDrawableState());
        }
        if(this.g != null && this.g.isStateful()) {
            this.g.setState(this.getDrawableState());
        }
        if(this.h != null && this.h.isStateful()) {
            this.h.setState(this.getDrawableState());
        }
    }

    public View getTabContainer() {
        return this.c;
    }

    @Override  // android.view.ViewGroup
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable0 = this.f;
        if(drawable0 != null) {
            drawable0.jumpToCurrentState();
        }
        Drawable drawable1 = this.g;
        if(drawable1 != null) {
            drawable1.jumpToCurrentState();
        }
        Drawable drawable2 = this.h;
        if(drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
    }

    @Override  // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.d = this.findViewById(f.action_bar);
        this.e = this.findViewById(f.action_context_bar);
    }

    @Override  // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent0) {
        super.onHoverEvent(motionEvent0);
        return true;
    }

    // 去混淆评级： 低(20)
    @Override  // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
        return this.b || super.onInterceptTouchEvent(motionEvent0);
    }

    @Override  // android.widget.FrameLayout
    public void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        v1 v10 = this.c;
        int v4 = 1;
        int v5 = 0;
        boolean z1 = v10 != null && v10.getVisibility() != 8;
        if(v10 != null && v10.getVisibility() != 8) {
            int v6 = this.getMeasuredHeight();
            FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)v10.getLayoutParams();
            v10.layout(v, v6 - v10.getMeasuredHeight() - frameLayout$LayoutParams0.bottomMargin, v2, v6 - frameLayout$LayoutParams0.bottomMargin);
        }
        if(this.i) {
            Drawable drawable0 = this.h;
            if(drawable0 == null) {
                v4 = 0;
            }
            else {
                drawable0.setBounds(0, 0, this.getMeasuredWidth(), this.getMeasuredHeight());
            }
        }
        else {
            if(this.f != null) {
                if(this.d.getVisibility() == 0) {
                    this.f.setBounds(this.d.getLeft(), this.d.getTop(), this.d.getRight(), this.d.getBottom());
                }
                else if(this.e == null || this.e.getVisibility() != 0) {
                    this.f.setBounds(0, 0, 0, 0);
                }
                else {
                    this.f.setBounds(this.e.getLeft(), this.e.getTop(), this.e.getRight(), this.e.getBottom());
                }
                v5 = 1;
            }
            this.j = z1;
            if(z1) {
                Drawable drawable1 = this.g;
                if(drawable1 == null) {
                    v4 = v5;
                }
                else {
                    drawable1.setBounds(v10.getLeft(), v10.getTop(), v10.getRight(), v10.getBottom());
                }
            }
            else {
                v4 = v5;
            }
        }
        if(v4 != 0) {
            this.invalidate();
        }
    }

    @Override  // android.widget.FrameLayout
    public void onMeasure(int v, int v1) {
        int v4;
        if(this.d == null && View.MeasureSpec.getMode(v1) == 0x80000000) {
            int v2 = this.k;
            if(v2 >= 0) {
                v1 = View.MeasureSpec.makeMeasureSpec(Math.min(v2, View.MeasureSpec.getSize(v1)), 0x80000000);
            }
        }
        super.onMeasure(v, v1);
        if(this.d == null) {
            return;
        }
        int v3 = View.MeasureSpec.getMode(v1);
        if(this.c != null && this.c.getVisibility() != 8 && v3 != 0x40000000) {
            View view0 = this.d;
            if(view0 == null || view0.getVisibility() == 8 || view0.getMeasuredHeight() == 0) {
                View view1 = this.e;
                v4 = view1 == null || view1.getVisibility() == 8 || view1.getMeasuredHeight() == 0 ? 0 : ActionBarContainer.a(this.e);
            }
            else {
                v4 = ActionBarContainer.a(this.d);
            }
            int v5 = v3 == 0x80000000 ? View.MeasureSpec.getSize(v1) : 0x7FFFFFFF;
            this.setMeasuredDimension(this.getMeasuredWidth(), Math.min(ActionBarContainer.a(this.c) + v4, v5));
        }
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        super.onTouchEvent(motionEvent0);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable0) {
        Drawable drawable1 = this.f;
        if(drawable1 != null) {
            drawable1.setCallback(null);
            this.unscheduleDrawable(this.f);
        }
        this.f = drawable0;
        if(drawable0 != null) {
            drawable0.setCallback(this);
            View view0 = this.d;
            if(view0 != null) {
                this.f.setBounds(view0.getLeft(), this.d.getTop(), this.d.getRight(), this.d.getBottom());
            }
        }
        boolean z = false;
        if(!this.i) {
            if(this.f == null && this.g == null) {
                z = true;
            }
        }
        else if(this.h == null) {
            z = true;
        }
        this.setWillNotDraw(z);
        this.invalidate();
        r.f.invalidateOutline(this);
    }

    public void setSplitBackground(Drawable drawable0) {
        Drawable drawable1 = this.h;
        if(drawable1 != null) {
            drawable1.setCallback(null);
            this.unscheduleDrawable(this.h);
        }
        this.h = drawable0;
        boolean z = this.i;
        boolean z1 = false;
        if(drawable0 != null) {
            drawable0.setCallback(this);
            if(z) {
                Drawable drawable2 = this.h;
                if(drawable2 != null) {
                    drawable2.setBounds(0, 0, this.getMeasuredWidth(), this.getMeasuredHeight());
                }
            }
        }
        if(!z) {
            if(this.f == null && this.g == null) {
                z1 = true;
            }
        }
        else if(this.h == null) {
            z1 = true;
        }
        this.setWillNotDraw(z1);
        this.invalidate();
        r.f.invalidateOutline(this);
    }

    public void setStackedBackground(Drawable drawable0) {
        Drawable drawable1 = this.g;
        if(drawable1 != null) {
            drawable1.setCallback(null);
            this.unscheduleDrawable(this.g);
        }
        this.g = drawable0;
        if(drawable0 != null) {
            drawable0.setCallback(this);
            if(this.j) {
                Drawable drawable2 = this.g;
                if(drawable2 != null) {
                    drawable2.setBounds(this.c.getLeft(), this.c.getTop(), this.c.getRight(), this.c.getBottom());
                }
            }
        }
        boolean z = false;
        if(!this.i) {
            if(this.f == null && this.g == null) {
                z = true;
            }
        }
        else if(this.h == null) {
            z = true;
        }
        this.setWillNotDraw(z);
        this.invalidate();
        r.f.invalidateOutline(this);
    }

    public void setTabContainer(v1 v10) {
        v1 v11 = this.c;
        if(v11 != null) {
            this.removeView(v11);
        }
        this.c = v10;
        if(v10 != null) {
            this.addView(v10);
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = v10.getLayoutParams();
            viewGroup$LayoutParams0.width = -1;
            viewGroup$LayoutParams0.height = -2;
            v10.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z) {
        this.b = z;
        this.setDescendantFocusability((z ? 0x60000 : 0x40000));
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
        super.setVisibility(v);
        Drawable drawable0 = this.f;
        if(drawable0 != null) {
            drawable0.setVisible(v == 0, false);
        }
        Drawable drawable1 = this.g;
        if(drawable1 != null) {
            drawable1.setVisible(v == 0, false);
        }
        Drawable drawable2 = this.h;
        if(drawable2 != null) {
            drawable2.setVisible(v == 0, false);
        }
    }

    @Override  // android.view.ViewGroup
    public ActionMode startActionModeForChild(View view0, ActionMode.Callback actionMode$Callback0) {
        return null;
    }

    @Override  // android.view.ViewGroup
    public ActionMode startActionModeForChild(View view0, ActionMode.Callback actionMode$Callback0, int v) {
        return v == 0 ? null : super.startActionModeForChild(view0, actionMode$Callback0, v);
    }

    // 去混淆评级： 中等(70)
    @Override  // android.view.View
    public final boolean verifyDrawable(Drawable drawable0) {
        return drawable0 == this.f && !this.i || drawable0 == this.g && this.j || drawable0 == this.h && this.i || super.verifyDrawable(drawable0);
    }
}

