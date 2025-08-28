package net.daum.android.cafe.extension;

import A7.q;
import kotlin.jvm.internal.A;
import r3.O;
import r3.h;

public final class a0 implements q, h {
    public final int b;

    public a0(int v) {
        this.b = v;
        super();
    }

    @Override  // r3.h
    public void invokeListener(O o0) {
        o0.onRepeatModeChanged(this.b);
    }

    @Override  // A7.q
    public boolean test(Object object0) {
        A.checkNotNullParameter(object0, "it");
        return System.currentTimeMillis() - ViewKt.a >= ((long)this.b);
    }
}

