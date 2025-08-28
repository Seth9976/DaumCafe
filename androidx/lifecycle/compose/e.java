package androidx.lifecycle.compose;

import U7.l;
import androidx.lifecycle.C;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;
import kotlin.jvm.internal.Ref.ObjectRef;

public final class e implements C {
    public final int b;
    public final Ref.ObjectRef c;
    public final l d;
    public final F e;

    public e(F f0, Ref.ObjectRef ref$ObjectRef0, l l0, int v) {
        this.b = v;
        this.e = f0;
        this.c = ref$ObjectRef0;
        this.d = l0;
        super();
    }

    @Override  // androidx.lifecycle.C
    public final void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        if(this.b != 0) {
            LifecycleEffectKt.LifecycleStartEffectImpl.1.1.invoke$lambda$1(((n)this.e), this.c, this.d, f0, lifecycle$Event0);
            return;
        }
        LifecycleEffectKt.LifecycleResumeEffectImpl.1.1.invoke$lambda$1(((androidx.lifecycle.compose.l)this.e), this.c, this.d, f0, lifecycle$Event0);
    }
}

