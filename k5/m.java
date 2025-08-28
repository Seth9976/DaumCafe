package k5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class m extends AnimatorListenerAdapter {
    public final boolean b;
    public final int c;
    public final n d;

    public m(n n0, boolean z, int v) {
        this.d = n0;
        this.b = z;
        this.c = v;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        this.d.b.setTranslationX(0.0f);
        this.d.updateBackProgress(0.0f, this.b, this.c);
    }
}

