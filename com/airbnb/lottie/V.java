package com.airbnb.lottie;

public final class v implements B {
    public final C a;
    public final int b;
    public final int c;

    public v(C c0, int v, int v1) {
        super();
        this.a = c0;
        this.b = v;
        this.c = v1;
    }

    @Override  // com.airbnb.lottie.B
    public final void run(j j0) {
        this.a.setMinAndMaxFrame(this.b, this.c);
    }
}

