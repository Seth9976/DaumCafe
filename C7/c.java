package c7;

import android.view.animation.Animation.AnimationListener;
import android.view.animation.Animation;

public final class c implements Animation.AnimationListener {
    public final e a;
    public final g b;

    public c(g g0, e e0) {
        super();
        this.b = g0;
        this.a = e0;
    }

    @Override  // android.view.animation.Animation$AnimationListener
    public void onAnimationEnd(Animation animation0) {
    }

    @Override  // android.view.animation.Animation$AnimationListener
    public void onAnimationRepeat(Animation animation0) {
        e e0 = this.a;
        e0.storeOriginals();
        e0.goToNextColor();
        e0.setStartTrim(e0.getEndTrim());
        g g0 = this.b;
        if(g0.c) {
            g0.c = false;
            animation0.setDuration(0x535L);
            e0.setShowArrow(false);
            return;
        }
        g0.h = (g0.h + 1.0f) % 5.0f;
    }

    @Override  // android.view.animation.Animation$AnimationListener
    public void onAnimationStart(Animation animation0) {
        this.b.h = 0.0f;
    }
}

