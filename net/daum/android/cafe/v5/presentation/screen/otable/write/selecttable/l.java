package net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable;

import U7.a;
import dagger.hilt.android.lifecycle.HiltViewModelExtensions;
import n1.c;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseAppCompatActivity;

public final class l implements a {
    public final CafeNewBaseAppCompatActivity b;
    public final U7.l c;

    public l(CafeNewBaseAppCompatActivity cafeNewBaseAppCompatActivity0, U7.l l0) {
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

