package p7;

import androidx.lifecycle.C;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;

public final class r implements C {
    public final s b;

    public r(s s0) {
        super();
        this.b = s0;
    }

    @Override  // androidx.lifecycle.C
    public void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        if(lifecycle$Event0 == Lifecycle.Event.ON_DESTROY) {
            this.b.a = null;
            this.b.b = null;
            this.b.c = null;
        }
    }
}

