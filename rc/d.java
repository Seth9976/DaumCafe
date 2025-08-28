package rc;

import android.animation.Animator;
import android.view.View;
import wd.h;

public final class d extends h {
    public final View b;
    public final boolean c;

    public d(View view0, boolean z) {
        this.b = view0;
        this.c = z;
        super();
    }

    @Override  // wd.h
    public void onAnimationStart(Animator animator0) {
        super.onAnimationStart(animator0);
        this.b.setVisibility((this.c ? 0 : 8));
    }
}

