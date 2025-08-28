package com.google.android.material.appbar;

import G0.H;
import G0.z;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

public final class c implements H {
    public final CoordinatorLayout a;
    public final AppBarLayout b;
    public final View c;
    public final int d;
    public final BaseBehavior e;

    public c(BaseBehavior appBarLayout$BaseBehavior0, CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, View view0, int v) {
        super();
        this.e = appBarLayout$BaseBehavior0;
        this.a = coordinatorLayout0;
        this.b = appBarLayout0;
        this.c = view0;
        this.d = v;
    }

    @Override  // G0.H
    public boolean perform(View view0, z z0) {
        this.e.onNestedPreScroll(this.a, this.b, this.c, 0, this.d, new int[]{0, 0}, 1);
        return true;
    }
}

