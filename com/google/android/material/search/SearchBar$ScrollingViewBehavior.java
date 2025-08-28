package com.google.android.material.search;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior;
import com.google.android.material.appbar.AppBarLayout;

public class SearchBar.ScrollingViewBehavior extends ScrollingViewBehavior {
    public boolean i;

    public SearchBar.ScrollingViewBehavior() {
        super();
        this.i = false;
    }

    public SearchBar.ScrollingViewBehavior(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.i = false;
    }

    @Override  // com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior
    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout0, View view0, View view1) {
        boolean z = super.onDependentViewChanged(coordinatorLayout0, view0, view1);
        if(!this.i && view1 instanceof AppBarLayout) {
            this.i = true;
            ((AppBarLayout)view1).setBackgroundColor(0);
            ((AppBarLayout)view1).setTargetElevation(0.0f);
        }
        return z;
    }
}

