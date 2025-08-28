package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

public final class m1 extends AnimatorListenerAdapter {
    public final u1 b;
    public final View c;

    public m1(View view0, u1 u10) {
        this.b = u10;
        this.c = view0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        this.b.setFraction(1.0f);
        p1.a(this.c, this.b);
    }
}

