package o5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class w extends AnimatorListenerAdapter {
    public final boolean b;
    public final x c;

    public w(x x0, boolean z) {
        this.c = x0;
        this.b = z;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        x.a(this.c, (this.b ? 1.0f : 0.0f));
        this.c.c.resetClipBoundsAndCornerRadius();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationStart(Animator animator0) {
        x.a(this.c, (this.b ? 0.0f : 1.0f));
    }
}

