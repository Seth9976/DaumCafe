package com.google.android.material.internal;

import android.view.View;
import androidx.core.view.K1;
import androidx.core.view.b0;

public final class Q implements b0 {
    public final T b;
    public final U c;

    public Q(T t0, U u0) {
        super();
        this.b = t0;
        this.c = u0;
    }

    @Override  // androidx.core.view.b0
    public K1 onApplyWindowInsets(View view0, K1 k10) {
        U u0 = new U(this.c);
        return this.b.onApplyWindowInsets(view0, k10, u0);
    }
}

