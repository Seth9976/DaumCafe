package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.G0;
import h5.b;
import java.util.List;
import q0.c;
import q0.f;
import y5.a;

@Deprecated
public abstract class ExpandableBehavior extends c {
    public int b;

    public ExpandableBehavior() {
        super();
        this.b = 0;
    }

    public ExpandableBehavior(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.b = 0;
    }

    public abstract void a(View arg1, View arg2, boolean arg3, boolean arg4);

    public static ExpandableBehavior from(View view0, Class class0) {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        if(!(viewGroup$LayoutParams0 instanceof f)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        c c0 = ((f)viewGroup$LayoutParams0).getBehavior();
        if(!(c0 instanceof ExpandableBehavior)) {
            throw new IllegalArgumentException("The view is not associated with ExpandableBehavior");
        }
        return (ExpandableBehavior)class0.cast(c0);
    }

    @Override  // q0.c
    public abstract boolean layoutDependsOn(CoordinatorLayout arg1, View arg2, View arg3);

    @Override  // q0.c
    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout0, View view0, View view1) {
        int v = 2;
        if(!((b)view1).isExpanded()) {
            if(this.b == 1) {
            label_5:
                if(((b)view1).isExpanded()) {
                    v = 1;
                }
                this.b = v;
                this.a(((View)(((b)view1))), view0, ((b)view1).isExpanded(), true);
                return true;
            }
        }
        else if(this.b == 0 || this.b == 2) {
            goto label_5;
        }
        return false;
    }

    @Override  // q0.c
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, View view0, int v) {
        b b0;
        if(!G0.isLaidOut(view0)) {
            List list0 = coordinatorLayout0.getDependencies(view0);
            int v1 = list0.size();
            for(int v2 = 0; true; ++v2) {
                b0 = null;
                if(v2 >= v1) {
                    break;
                }
                View view1 = (View)list0.get(v2);
                if(this.layoutDependsOn(coordinatorLayout0, view0, view1)) {
                    b0 = (b)view1;
                    break;
                }
            }
            int v3 = 2;
            if(b0 != null) {
                if(!b0.isExpanded()) {
                    if(this.b == 1) {
                    label_19:
                        if(b0.isExpanded()) {
                            v3 = 1;
                        }
                        this.b = v3;
                        view0.getViewTreeObserver().addOnPreDrawListener(new a(this, view0, v3, b0));
                    }
                }
                else if(this.b == 0 || this.b == 2) {
                    goto label_19;
                }
            }
        }
        return false;
    }
}

