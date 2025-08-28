package net.daum.android.cafe.v5.di.components.homemain;

import androidx.lifecycle.O0;
import androidx.lifecycle.P0;

public final class d implements P0 {
    public static final int $stable = 8;
    public final O0 b;

    public d() {
        super();
        this.b = new O0();
    }

    public final void clear() {
        this.getViewModelStore().clear();
    }

    @Override  // androidx.lifecycle.P0
    public O0 getViewModelStore() {
        return this.b;
    }
}

