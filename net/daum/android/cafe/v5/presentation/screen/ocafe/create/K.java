package net.daum.android.cafe.v5.presentation.screen.ocafe.create;

import U7.a;
import U7.l;
import dagger.hilt.android.lifecycle.HiltViewModelExtensions;
import n1.c;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseAppCompatActivity;

public final class k implements a {
    public final CafeNewBaseAppCompatActivity b;
    public final l c;

    public k(CafeNewBaseAppCompatActivity cafeNewBaseAppCompatActivity0, l l0) {
        this.b = cafeNewBaseAppCompatActivity0;
        this.c = l0;
        super();
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final c invoke() {
        return HiltViewModelExtensions.withCreationCallback(this.b.getDefaultViewModelCreationExtras(), this.c);
    }
}

