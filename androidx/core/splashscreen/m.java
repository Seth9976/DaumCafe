package androidx.core.splashscreen;

import android.view.View;
import android.view.ViewTreeObserver.OnPreDrawListener;

public final class m implements ViewTreeObserver.OnPreDrawListener {
    public final n b;
    public final View c;

    public m(n n0, View view0) {
        super();
        this.b = n0;
        this.c = view0;
    }

    @Override  // android.view.ViewTreeObserver$OnPreDrawListener
    public boolean onPreDraw() {
        if(this.b.getSplashScreenWaitPredicate().shouldKeepOnScreen()) {
            return false;
        }
        this.c.getViewTreeObserver().removeOnPreDrawListener(this);
        return true;
    }
}

