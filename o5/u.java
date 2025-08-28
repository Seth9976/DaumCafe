package o5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.search.SearchView.TransitionState;
import com.google.android.material.search.d;

public final class u extends AnimatorListenerAdapter {
    public final x b;

    public u(x x0) {
        this.b = x0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        d d0 = this.b.a;
        if(!this.b.a.b() && d0.y) {
            d0.requestFocusAndShowKeyboard();
        }
        d0.setTransitionState(SearchView.TransitionState.SHOWN);
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationStart(Animator animator0) {
        this.b.c.setVisibility(0);
        this.b.a.setTransitionState(SearchView.TransitionState.SHOWING);
    }
}

