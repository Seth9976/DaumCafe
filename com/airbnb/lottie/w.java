package com.airbnb.lottie;

import q2.e;
import x2.c;

public final class w implements B {
    public final C a;
    public final e b;
    public final Object c;
    public final c d;

    public w(C c0, e e0, Object object0, c c1) {
        super();
        this.a = c0;
        this.b = e0;
        this.c = object0;
        this.d = c1;
    }

    @Override  // com.airbnb.lottie.B
    public final void run(j j0) {
        this.a.addValueCallback(this.b, this.c, this.d);
    }
}

