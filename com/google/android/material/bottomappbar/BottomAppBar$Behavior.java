package com.google.android.material.bottomappbar;

import O4.a;
import T4.k;
import T4.l;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.G0;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.lang.ref.WeakReference;
import q0.f;

public class BottomAppBar.Behavior extends HideBottomViewOnScrollBehavior {
    public final Rect n;
    public WeakReference o;
    public int p;
    public final l q;

    public BottomAppBar.Behavior() {
        super();
        this.q = new l(this);
        this.n = new Rect();
    }

    public BottomAppBar.Behavior(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.q = new l(this);
        this.n = new Rect();
    }

    @Override  // com.google.android.material.behavior.HideBottomViewOnScrollBehavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, View view0, int v) {
        return this.onLayoutChild(coordinatorLayout0, ((b)view0), v);
    }

    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, b b0, int v) {
        this.o = new WeakReference(b0);
        View view0 = b0.z();
        if(view0 != null && !G0.isLaidOut(view0)) {
            b.I(b0, view0);
            this.p = ((f)view0.getLayoutParams()).bottomMargin;
            if(view0 instanceof FloatingActionButton) {
                if(b0.e0 == 0 && b0.i0) {
                    G0.setElevation(((FloatingActionButton)view0), 0.0f);
                    ((FloatingActionButton)view0).setCompatElevation(0.0f);
                }
                if(((FloatingActionButton)view0).getShowMotionSpec() == null) {
                    ((FloatingActionButton)view0).setShowMotionSpecResource(a.mtrl_fab_show_motion_spec);
                }
                if(((FloatingActionButton)view0).getHideMotionSpec() == null) {
                    ((FloatingActionButton)view0).setHideMotionSpecResource(a.mtrl_fab_hide_motion_spec);
                }
                ((FloatingActionButton)view0).addOnHideAnimationListener(b0.u0);
                ((FloatingActionButton)view0).addOnShowAnimationListener(new k(b0));
                ((FloatingActionButton)view0).addTransformationCallback(b0.v0);
            }
            view0.addOnLayoutChangeListener(this.q);
            b0.F();
        }
        coordinatorLayout0.onLayoutChild(b0, v);
        return super.onLayoutChild(coordinatorLayout0, b0, v);
    }

    @Override  // com.google.android.material.behavior.HideBottomViewOnScrollBehavior
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, View view2, int v, int v1) {
        return this.onStartNestedScroll(coordinatorLayout0, ((b)view0), view1, view2, v, v1);
    }

    // 去混淆评级： 低(20)
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout0, b b0, View view0, View view1, int v, int v1) {
        return b0.getHideOnScroll() && super.onStartNestedScroll(coordinatorLayout0, b0, view0, view1, v, v1);
    }
}

