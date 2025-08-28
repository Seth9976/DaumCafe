package androidx.lifecycle;

import androidx.savedstate.h;
import kotlin.jvm.internal.A;

public final class t implements C {
    public final y b;
    public final h c;

    public t(h h0, y y0) {
        super();
        this.b = y0;
        this.c = h0;
    }

    @Override  // androidx.lifecycle.C
    public void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        A.checkNotNullParameter(f0, "source");
        A.checkNotNullParameter(lifecycle$Event0, "event");
        if(lifecycle$Event0 == Lifecycle.Event.ON_START) {
            this.b.removeObserver(this);
            this.c.runOnNextRecreation(s.class);
        }
    }
}

