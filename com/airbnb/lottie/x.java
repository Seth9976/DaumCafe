package com.airbnb.lottie;

public final class x implements B {
    public final int a;
    public final C b;
    public final float c;

    public x(C c0, float f, int v) {
        this.a = v;
        this.b = c0;
        this.c = f;
        super();
    }

    @Override  // com.airbnb.lottie.B
    public final void run(j j0) {
        switch(this.a) {
            case 0: {
                this.b.setMaxProgress(this.c);
                return;
            }
            case 1: {
                this.b.setMinProgress(this.c);
                return;
            }
            default: {
                this.b.setProgress(this.c);
            }
        }
    }
}

