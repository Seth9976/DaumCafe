package k5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

public final class k extends AnimatorListenerAdapter {
    public final View b;

    public k(View view0) {
        this.b = view0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        View view0 = this.b;
        if(view0 != null) {
            view0.setVisibility(0);
        }
    }
}

