package r;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.ActionBarOverlayLayout;

public final class h extends AnimatorListenerAdapter {
    public final ActionBarOverlayLayout b;

    public h(ActionBarOverlayLayout actionBarOverlayLayout0) {
        this.b = actionBarOverlayLayout0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationCancel(Animator animator0) {
        this.b.x = null;
        this.b.k = false;
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        this.b.x = null;
        this.b.k = false;
    }
}

