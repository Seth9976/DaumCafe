package com.airbnb.lottie;

public final class u implements B {
    public final C a;
    public final float b;
    public final float c;

    public u(C c0, float f, float f1) {
        super();
        this.a = c0;
        this.b = f;
        this.c = f1;
    }

    @Override  // com.airbnb.lottie.B
    public final void run(j j0) {
        this.a.setMinAndMaxProgress(this.b, this.c);
    }
}

