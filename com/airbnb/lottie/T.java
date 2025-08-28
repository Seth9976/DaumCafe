package com.airbnb.lottie;

public final class t implements B {
    public final int a;
    public final C b;
    public final int c;

    public t(C c0, int v, int v1) {
        this.a = v1;
        this.b = c0;
        this.c = v;
        super();
    }

    @Override  // com.airbnb.lottie.B
    public final void run(j j0) {
        switch(this.a) {
            case 0: {
                this.b.setFrame(this.c);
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

