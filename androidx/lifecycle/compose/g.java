package androidx.lifecycle.compose;

import androidx.compose.runtime.Y;
import androidx.lifecycle.C;
import androidx.lifecycle.F;
import kotlin.jvm.internal.Ref.ObjectRef;

public final class g implements Y {
    public final F a;
    public final C b;
    public final Ref.ObjectRef c;

    public g(F f0, C c0, Ref.ObjectRef ref$ObjectRef0) {
        this.a = f0;
        this.b = c0;
        this.c = ref$ObjectRef0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.getLifecycle().removeObserver(this.b);
        j j0 = (j)this.c.element;
        if(j0 != null) {
            ((k)j0).runPauseOrOnDisposeEffect();
        }
    }
}

