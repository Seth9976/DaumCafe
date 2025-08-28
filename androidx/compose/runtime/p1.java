package androidx.compose.runtime;

import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.i;

public final class P1 implements i {
    public final Y0 b;

    public P1(Y0 y00) {
        super();
        this.b = y00;
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        ((ProduceStateScopeImpl)this.b).setValue(object0);
        return L.INSTANCE;
    }
}

