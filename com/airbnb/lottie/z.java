package com.airbnb.lottie;

public final class z implements B {
    public final C a;
    public final String b;
    public final String c;
    public final boolean d;

    public z(C c0, String s, String s1, boolean z) {
        super();
        this.a = c0;
        this.b = s;
        this.c = s1;
        this.d = z;
    }

    @Override  // com.airbnb.lottie.B
    public final void run(j j0) {
        this.a.setMinAndMaxFrame(this.b, this.c, this.d);
    }
}

