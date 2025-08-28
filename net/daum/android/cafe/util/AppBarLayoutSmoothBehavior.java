package net.daum.android.cafe.util;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout.Behavior;
import com.google.android.material.appbar.AppBarLayout;

public class AppBarLayoutSmoothBehavior extends Behavior {
    public int s;
    public boolean t;

    public AppBarLayoutSmoothBehavior() {
        super();
        this.s = -1;
    }

    public AppBarLayoutSmoothBehavior(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.s = -1;
    }

    @Override  // com.google.android.material.appbar.AppBarLayout$BaseBehavior
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, View view2, int v, int v1) {
        return this.onStartNestedScroll(coordinatorLayout0, ((AppBarLayout)view0), view1, view2, v, v1);
    }

    @Override  // com.google.android.material.appbar.AppBarLayout$Behavior
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, View view0, View view1, int v, int v1) {
        int v2 = this.s;
        if(v2 != -1) {
            this.onStopNestedScroll(coordinatorLayout0, appBarLayout0, view1, v2);
            this.t = true;
        }
        this.s = v1;
        return super.onStartNestedScroll(coordinatorLayout0, appBarLayout0, view0, view1, v, v1);
    }

    @Override  // com.google.android.material.appbar.AppBarLayout$BaseBehavior
    public void onStopNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v) {
        this.onStopNestedScroll(coordinatorLayout0, ((AppBarLayout)view0), view1, v);
    }

    @Override  // com.google.android.material.appbar.AppBarLayout$Behavior
    public void onStopNestedScroll(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, View view0, int v) {
        if(this.t) {
            this.t = false;
            return;
        }
        if(this.s == -1) {
            return;
        }
        this.s = -1;
        super.onStopNestedScroll(coordinatorLayout0, appBarLayout0, view0, 0);
    }
}

