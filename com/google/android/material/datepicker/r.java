package com.google.android.material.datepicker;

import android.view.View;
import androidx.core.view.K1;
import androidx.core.view.b0;

public final class r implements b0 {
    public final int b;
    public final View c;
    public final int d;

    public r(View view0, int v, int v1) {
        super();
        this.b = v;
        this.c = view0;
        this.d = v1;
    }

    @Override  // androidx.core.view.b0
    public K1 onApplyWindowInsets(View view0, K1 k10) {
        int v = k10.getInsets(7).top;
        View view1 = this.c;
        int v1 = this.b;
        if(v1 >= 0) {
            view1.getLayoutParams().height = v1 + v;
            view1.setLayoutParams(view1.getLayoutParams());
        }
        int v2 = view1.getPaddingLeft();
        int v3 = view1.getPaddingRight();
        int v4 = view1.getPaddingBottom();
        view1.setPadding(v2, this.d + v, v3, v4);
        return k10;
    }
}

