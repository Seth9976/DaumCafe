package androidx.navigation;

import androidx.lifecycle.C;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;
import androidx.savedstate.h;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public final class v implements C {
    public final int b;
    public final Object c;

    public v(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // androidx.lifecycle.C
    public final void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        if(this.b != 0) {
            h h0 = (h)this.c;
            A.checkNotNullParameter(h0, "this$0");
            A.checkNotNullParameter(f0, "<anonymous parameter 0>");
            A.checkNotNullParameter(lifecycle$Event0, "event");
            if(lifecycle$Event0 == Lifecycle.Event.ON_START) {
                h0.f = true;
                return;
            }
            if(lifecycle$Event0 == Lifecycle.Event.ON_STOP) {
                h0.f = false;
            }
            return;
        }
        NavController navController0 = (NavController)this.c;
        A.checkNotNullParameter(navController0, "this$0");
        A.checkNotNullParameter(f0, "<anonymous parameter 0>");
        A.checkNotNullParameter(lifecycle$Event0, "event");
        navController0.t = lifecycle$Event0.getTargetState();
        if(navController0.c != null) {
            for(Object object0: s0.toMutableList(navController0.g)) {
                ((s)object0).handleLifecycleEvent(lifecycle$Event0);
            }
        }
    }
}

