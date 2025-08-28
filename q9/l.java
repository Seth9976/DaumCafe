package Q9;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import kotlin.jvm.internal.A;

public final class l extends AnimatorListenerAdapter {
    public final View b;

    public l(View view0) {
        this.b = view0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        A.checkNotNullParameter(animator0, "animation");
        this.b.animate().setStartDelay(100L).alpha(0.0f).setDuration(600L).setListener(null);
    }
}

