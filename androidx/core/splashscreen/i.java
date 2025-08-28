package androidx.core.splashscreen;

import android.view.View.OnLayoutChangeListener;
import android.view.View;
import kotlin.jvm.internal.A;

public final class i implements View.OnLayoutChangeListener {
    public final o b;
    public final t c;

    public i(o o0, t t0) {
        super();
        this.b = o0;
        this.c = t0;
    }

    @Override  // android.view.View$OnLayoutChangeListener
    public void onLayoutChange(View view0, int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7) {
        A.checkNotNullParameter(view0, "view");
        if(!view0.isAttachedToWindow()) {
            return;
        }
        view0.removeOnLayoutChangeListener(this);
        o o0 = this.b;
        boolean z = o0.getSplashScreenWaitPredicate().shouldKeepOnScreen();
        t t0 = this.c;
        if(!z) {
            o0.dispatchOnExitAnimation(t0);
            return;
        }
        o.access$setMSplashScreenViewProvider$p(o0, t0);
    }
}

