package o5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class d extends AnimatorListenerAdapter {
    public final j b;

    public d(j j0) {
        this.b = j0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        for(Object object0: this.b.a) {
            ((b)object0).onAnimationEnd();
        }
    }
}

