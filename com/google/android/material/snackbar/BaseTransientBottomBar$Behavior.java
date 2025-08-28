package com.google.android.material.snackbar;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import s5.s;

public class BaseTransientBottomBar.Behavior extends SwipeDismissBehavior {
    public final s m;

    public BaseTransientBottomBar.Behavior() {
        super();
        this.m = new s(this);
    }

    @Override  // com.google.android.material.behavior.SwipeDismissBehavior
    public boolean canSwipeDismissView(View view0) {
        return this.m.canSwipeDismissView(view0);
    }

    @Override  // com.google.android.material.behavior.SwipeDismissBehavior
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout0, View view0, MotionEvent motionEvent0) {
        this.m.onInterceptTouchEvent(coordinatorLayout0, view0, motionEvent0);
        return super.onInterceptTouchEvent(coordinatorLayout0, view0, motionEvent0);
    }
}

