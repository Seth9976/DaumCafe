package o5;

import android.animation.AnimatorSet;

public final class r implements Runnable {
    public final int b;
    public final x c;

    public r(x x0, int v) {
        this.b = v;
        this.c = x0;
        super();
    }

    @Override
    public final void run() {
        if(this.b != 0) {
            float f = (float)this.c.c.getHeight();
            this.c.c.setTranslationY(f);
            AnimatorSet animatorSet0 = this.c.h(true);
            animatorSet0.addListener(new u(this.c));
            animatorSet0.start();
            return;
        }
        AnimatorSet animatorSet1 = this.c.d(true);
        animatorSet1.addListener(new s(this.c));
        animatorSet1.start();
    }
}

