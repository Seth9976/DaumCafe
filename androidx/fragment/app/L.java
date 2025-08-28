package androidx.fragment.app;

import android.util.Log;
import kotlin.jvm.internal.A;

public final class l implements Runnable {
    public final int b;
    public final j1 c;
    public final DefaultSpecialEffectsController.TransitionEffect d;

    public l(j1 j10, DefaultSpecialEffectsController.TransitionEffect defaultSpecialEffectsController$TransitionEffect0, int v) {
        this.b = v;
        this.c = j10;
        this.d = defaultSpecialEffectsController$TransitionEffect0;
        super();
    }

    @Override
    public final void run() {
        if(this.b != 0) {
            j1 j10 = this.c;
            A.checkNotNullParameter(j10, "$operation");
            DefaultSpecialEffectsController.TransitionEffect defaultSpecialEffectsController$TransitionEffect0 = this.d;
            A.checkNotNullParameter(defaultSpecialEffectsController$TransitionEffect0, "this$0");
            if(A0.isLoggingEnabled(2)) {
                Log.v("FragmentManager", "Transition for operation " + j10 + " has completed");
            }
            j10.completeEffect(defaultSpecialEffectsController$TransitionEffect0);
            return;
        }
        j1 j11 = this.c;
        A.checkNotNullParameter(j11, "$operation");
        DefaultSpecialEffectsController.TransitionEffect defaultSpecialEffectsController$TransitionEffect1 = this.d;
        A.checkNotNullParameter(defaultSpecialEffectsController$TransitionEffect1, "this$0");
        if(A0.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "Transition for operation " + j11 + " has completed");
        }
        j11.completeEffect(defaultSpecialEffectsController$TransitionEffect1);
    }
}

