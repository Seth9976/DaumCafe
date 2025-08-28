package androidx.compose.animation;

import O7.a;
import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.ProduceStateScopeImpl;
import androidx.compose.runtime.Y0;
import androidx.compose.runtime.a2;
import kotlin.L;
import kotlin.coroutines.d;

public final class i implements kotlinx.coroutines.flow.i {
    public final Y0 b;
    public final Transition c;
    public final a2 d;

    public i(Y0 y00, Transition transition0, a2 a20) {
        super();
        this.b = y00;
        this.c = transition0;
        this.d = a20;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((Boolean)object0).booleanValue(), d0);
    }

    public final Object emit(boolean z, d d0) {
        boolean z1 = z ? ((Boolean)AnimatedVisibilityKt.access$AnimatedEnterExitImpl$lambda$2(this.d).invoke(this.c.getCurrentState(), this.c.getTargetState())).booleanValue() : false;
        ((ProduceStateScopeImpl)this.b).setValue(a.boxBoolean(z1));
        return L.INSTANCE;
    }
}

