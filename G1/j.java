package G1;

import android.view.animation.Animation.AnimationListener;
import android.view.animation.Animation;

public final class j implements Animation.AnimationListener {
    public final p a;

    public j(p p0) {
        super();
        this.a = p0;
    }

    @Override  // android.view.animation.Animation$AnimationListener
    public void onAnimationEnd(Animation animation0) {
        p p0 = this.a;
        if(!p0.s) {
            p0.h(null);
        }
    }

    @Override  // android.view.animation.Animation$AnimationListener
    public void onAnimationRepeat(Animation animation0) {
    }

    @Override  // android.view.animation.Animation$AnimationListener
    public void onAnimationStart(Animation animation0) {
    }
}

