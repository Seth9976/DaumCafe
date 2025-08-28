package net.daum.android.cafe.v5.di.components.homemain;

import U7.a;
import androidx.lifecycle.O0;

public final class g implements a {
    public final a b;

    public g(a a0) {
        this.b = a0;
        super();
    }

    public final O0 invoke() {
        return ((d)this.b.invoke()).getViewModelStore();
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

