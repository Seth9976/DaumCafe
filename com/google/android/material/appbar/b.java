package com.google.android.material.appbar;

import G0.u;
import android.view.View;
import android.widget.ScrollView;

public final class b extends androidx.core.view.b {
    public final BaseBehavior d;

    public b(BaseBehavior appBarLayout$BaseBehavior0) {
        this.d = appBarLayout$BaseBehavior0;
        super();
    }

    @Override  // androidx.core.view.b
    public void onInitializeAccessibilityNodeInfo(View view0, u u0) {
        super.onInitializeAccessibilityNodeInfo(view0, u0);
        u0.setScrollable(this.d.r);
        u0.setClassName(ScrollView.class.getName());
    }
}

