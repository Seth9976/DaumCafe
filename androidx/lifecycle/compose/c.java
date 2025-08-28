package androidx.lifecycle.compose;

import androidx.compose.runtime.a2;
import androidx.lifecycle.C;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;

public final class c implements C {
    public final Lifecycle.Event b;
    public final a2 c;

    public c(Lifecycle.Event lifecycle$Event0, a2 a20) {
        super();
        this.b = lifecycle$Event0;
        this.c = a20;
    }

    @Override  // androidx.lifecycle.C
    public final void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        androidx.lifecycle.compose.LifecycleEffectKt.LifecycleEventEffect.1.1.invoke$lambda$0(this.b, this.c, f0, lifecycle$Event0);
    }
}

