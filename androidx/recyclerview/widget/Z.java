package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

public final class z extends AnimatorListenerAdapter {
    public final z1 b;
    public final View c;
    public final ViewPropertyAnimator d;
    public final F e;

    public z(View view0, ViewPropertyAnimator viewPropertyAnimator0, F f0, z1 z10) {
        this.e = f0;
        this.b = z10;
        this.c = view0;
        this.d = viewPropertyAnimator0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationCancel(Animator animator0) {
        this.c.setAlpha(1.0f);
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        this.d.setListener(null);
        this.e.dispatchAddFinished(this.b);
        this.e.o.remove(this.b);
        this.e.c();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationStart(Animator animator0) {
        this.e.dispatchAddStarting(this.b);
    }
}

