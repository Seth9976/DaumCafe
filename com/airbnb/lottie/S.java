package com.airbnb.lottie;

public final class s implements B {
    public final int a;
    public final C b;
    public final String c;

    public s(C c0, String s, int v) {
        this.a = v;
        this.b = c0;
        this.c = s;
        super();
    }

    @Override  // com.airbnb.lottie.B
    public final void run(j j0) {
        switch(this.a) {
            case 0: {
                this.b.setMinAndMaxFrame(this.c);
                return;
            }
            case 1: {
                this.b.setMaxFrame(this.c);
                return;
            }
            default: {
                this.b.setMinFrame(this.c);
            }
        }
    }
}

