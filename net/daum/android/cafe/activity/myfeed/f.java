package net.daum.android.cafe.activity.myfeed;

import U7.a;
import androidx.lifecycle.J0;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseAppCompatActivity;

public final class f implements a {
    public final CafeNewBaseAppCompatActivity b;

    public f(CafeNewBaseAppCompatActivity cafeNewBaseAppCompatActivity0) {
        this.b = cafeNewBaseAppCompatActivity0;
        super();
    }

    public final J0 invoke() {
        return this.b.getDefaultViewModelProviderFactory();
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

