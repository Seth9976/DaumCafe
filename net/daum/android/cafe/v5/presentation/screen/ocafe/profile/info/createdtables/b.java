package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables;

import U7.a;
import U7.l;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import dagger.hilt.android.lifecycle.HiltViewModelExtensions;
import n1.c;

public final class b implements a {
    public final a b;
    public final l c;

    public b(a a0, l l0) {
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

