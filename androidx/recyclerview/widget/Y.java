package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

public final class y extends AnimatorListenerAdapter {
    public final z1 b;
    public final ViewPropertyAnimator c;
    public final View d;
    public final F e;

    public y(View view0, ViewPropertyAnimator viewPropertyAnimator0, F f0, z1 z10) {
        this.e = f0;
        this.b = z10;
        this.c = viewPropertyAnimator0;
        this.d = view0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        this.c.setListener(null);
        this.d.setAlpha(1.0f);
        this.e.dispatchRemoveFinished(this.b);
        this.e.q.remove(this.b);
        this.e.c();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationStart(Animator animator0) {
        this.e.dispatchRemoveStarting(this.b);
    }
}

