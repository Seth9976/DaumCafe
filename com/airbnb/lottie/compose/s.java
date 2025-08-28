package com.airbnb.lottie.compose;

import U7.l;
import kotlin.jvm.internal.A;
import x2.b;
import x2.c;

public final class s extends c {
    public final l d;

    public s(l l0) {
        this.d = l0;
        super();
    }

    @Override  // x2.c
    public Object getValue(b b0) {
        A.checkNotNullParameter(b0, "frameInfo");
        return this.d.invoke(b0);
    }
}

