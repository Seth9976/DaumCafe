package com.google.android.material.search;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import q0.c;

public class SearchView.Behavior extends c {
    public SearchView.Behavior() {
        super();
    }

    public SearchView.Behavior(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
    }

    @Override  // q0.c
    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout0, View view0, View view1) {
        return this.onDependentViewChanged(coordinatorLayout0, ((d)view0), view1);
    }

    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout0, d d0, View view0) {
        if(!d0.isSetupWithSearchBar() && view0 instanceof b) {
            d0.setupWithSearchBar(((b)view0));
        }
        return false;
    }
}

