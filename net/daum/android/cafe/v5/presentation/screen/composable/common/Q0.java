package net.daum.android.cafe.v5.presentation.screen.composable.common;

import U7.a;
import androidx.compose.runtime.D0;
import kotlin.L;

public final class q0 implements a {
    public final a b;
    public final D0 c;

    public q0(a a0, D0 d00) {
        super();
        this.b = a0;
        this.c = d00;
    }

    @Override  // U7.a
    public final Object invoke() {
        this.c.setValue(Boolean.TRUE);
        this.b.invoke();
        return L.INSTANCE;
    }
}

