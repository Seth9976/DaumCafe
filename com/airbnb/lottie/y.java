package com.airbnb.lottie;

public final class y implements B {
    public final int a;
    public final C b;

    public y(C c0, int v) {
        this.a = v;
        this.b = c0;
        super();
    }

    @Override  // com.airbnb.lottie.B
    public final void run(j j0) {
        if(this.a != 0) {
            this.b.playAnimation();
            return;
        }
        this.b.resumeAnimation();
    }
}

