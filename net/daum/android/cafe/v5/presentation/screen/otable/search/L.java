package net.daum.android.cafe.v5.presentation.screen.otable.search;

import U7.a;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import dagger.hilt.android.lifecycle.HiltViewModelExtensions;
import n1.c;

public final class l implements a {
    public final a b;
    public final U7.l c;

    public l(a a0, U7.l l0) {
        this.b = a0;
        this.c = l0;
        super();
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final c invoke() {
        P0 p00 = (P0)this.b.invoke();
        return p00 instanceof r ? HiltViewModelExtensions.withCreationCallback(((r)p00).getDefaultViewModelCreationExtras(), this.c) : HiltViewModelExtensions.withCreationCallback(n1.a.INSTANCE, this.c);
    }
}

