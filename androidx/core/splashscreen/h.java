package androidx.core.splashscreen;

import android.view.View;
import android.view.ViewTreeObserver.OnPreDrawListener;

public final class h implements ViewTreeObserver.OnPreDrawListener {
    public final o b;
    public final View c;

    public h(o o0, View view0) {
        super();
        this.b = o0;
        this.c = view0;
    }

    @Override  // android.view.ViewTreeObserver$OnPreDrawListener
    public boolean onPreDraw() {
        o o0 = this.b;
        if(o0.getSplashScreenWaitPredicate().shouldKeepOnScreen()) {
            return false;
        }
        this.c.getViewTreeObserver().removeOnPreDrawListener(this);
        t t0 = o.access$getMSplashScreenViewProvider$p(o0);
        if(t0 != null) {
            o0.dispatchOnExitAnimation(t0);
        }
        return true;
    }
}

