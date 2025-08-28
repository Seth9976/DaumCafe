package o5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.search.SearchView.TransitionState;

public final class v extends AnimatorListenerAdapter {
    public final x b;

    public v(x x0) {
        this.b = x0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        x x0 = this.b;
        x0.c.setVisibility(8);
        if(!x0.a.b()) {
            x0.a.clearFocusAndHideKeyboard();
        }
        x0.a.setTransitionState(SearchView.TransitionState.HIDDEN);
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationStart(Animator animator0) {
        this.b.a.setTransitionState(SearchView.TransitionState.HIDING);
    }
}

