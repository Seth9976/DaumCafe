package com.google.android.material.internal;

import G0.u;
import android.view.View;
import androidx.core.view.b;

public final class x extends b {
    public final NavigationMenuItemView d;

    public x(NavigationMenuItemView navigationMenuItemView0) {
        this.d = navigationMenuItemView0;
        super();
    }

    @Override  // androidx.core.view.b
    public void onInitializeAccessibilityNodeInfo(View view0, u u0) {
        super.onInitializeAccessibilityNodeInfo(view0, u0);
        u0.setCheckable(this.d.y);
    }
}

