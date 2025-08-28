package com.google.android.material.floatingactionbutton;

import O4.l;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.j;
import i5.t;
import java.util.List;
import q0.c;
import q0.f;

public class ExtendedFloatingActionButton.ExtendedFloatingActionButtonBehavior extends c {
    public Rect b;
    public boolean c;
    public boolean d;

    public ExtendedFloatingActionButton.ExtendedFloatingActionButtonBehavior() {
        super();
        this.c = false;
        this.d = true;
    }

    public ExtendedFloatingActionButton.ExtendedFloatingActionButtonBehavior(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, l.ExtendedFloatingActionButton_Behavior_Layout);
        this.c = typedArray0.getBoolean(l.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoHide, false);
        this.d = typedArray0.getBoolean(l.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoShrink, true);
        typedArray0.recycle();
    }

    public final boolean a(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, t t0) {
        f f0 = (f)t0.getLayoutParams();
        int v = 0;
        if(!this.c && !this.d || f0.getAnchorId() != appBarLayout0.getId()) {
            return false;
        }
        if(this.b == null) {
            this.b = new Rect();
        }
        Rect rect0 = this.b;
        j.getDescendantRect(coordinatorLayout0, appBarLayout0, rect0);
        if(rect0.bottom <= appBarLayout0.getMinimumHeightForVisibleOverlappingContent()) {
            t0.e((this.d ? 2 : 1), null);
            return true;
        }
        if(this.d) {
            v = 3;
        }
        t0.e(v, null);
        return true;
    }

    public final boolean b(View view0, t t0) {
        f f0 = (f)t0.getLayoutParams();
        int v = 0;
        if(!this.c && !this.d || f0.getAnchorId() != view0.getId()) {
            return false;
        }
        f f1 = (f)t0.getLayoutParams();
        int v1 = 2;
        if(view0.getTop() < t0.getHeight() / 2 + f1.topMargin) {
            if(!this.d) {
                v1 = 1;
            }
            t0.e(v1, null);
            return true;
        }
        if(this.d) {
            v = 3;
        }
        t0.e(v, null);
        return true;
    }

    @Override  // q0.c
    public boolean getInsetDodgeRect(CoordinatorLayout coordinatorLayout0, View view0, Rect rect0) {
        return this.getInsetDodgeRect(coordinatorLayout0, ((t)view0), rect0);
    }

    public boolean getInsetDodgeRect(CoordinatorLayout coordinatorLayout0, t t0, Rect rect0) {
        return super.getInsetDodgeRect(coordinatorLayout0, t0, rect0);
    }

    public boolean isAutoHideEnabled() {
        return this.c;
    }

    public boolean isAutoShrinkEnabled() {
        return this.d;
    }

    @Override  // q0.c
    public void onAttachedToLayoutParams(f f0) {
        if(f0.dodgeInsetEdges == 0) {
            f0.dodgeInsetEdges = 80;
        }
    }

    @Override  // q0.c
    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout0, View view0, View view1) {
        return this.onDependentViewChanged(coordinatorLayout0, ((t)view0), view1);
    }

    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout0, t t0, View view0) {
        if(view0 instanceof AppBarLayout) {
            this.a(coordinatorLayout0, ((AppBarLayout)view0), t0);
            return false;
        }
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        if((viewGroup$LayoutParams0 instanceof f ? ((f)viewGroup$LayoutParams0).getBehavior() instanceof BottomSheetBehavior : false)) {
            this.b(view0, t0);
        }
        return false;
    }

    @Override  // q0.c
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, View view0, int v) {
        return this.onLayoutChild(coordinatorLayout0, ((t)view0), v);
    }

    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, t t0, int v) {
        List list0 = coordinatorLayout0.getDependencies(t0);
        int v1 = list0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            View view0 = (View)list0.get(v2);
            if(!(view0 instanceof AppBarLayout)) {
                ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
                if(!(viewGroup$LayoutParams0 instanceof f ? ((f)viewGroup$LayoutParams0).getBehavior() instanceof BottomSheetBehavior : false) || !this.b(view0, t0)) {
                    continue;
                }
                break;
            }
            else if(this.a(coordinatorLayout0, ((AppBarLayout)view0), t0)) {
                break;
            }
        }
        coordinatorLayout0.onLayoutChild(t0, v);
        return true;
    }

    public void setAutoHideEnabled(boolean z) {
        this.c = z;
    }

    public void setAutoShrinkEnabled(boolean z) {
        this.d = z;
    }
}

