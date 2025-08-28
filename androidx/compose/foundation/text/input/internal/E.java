package androidx.compose.foundation.text.input.internal;

import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.i;

public final class e implements i {
    public final r b;

    public e(r r0) {
        super();
        this.b = r0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((L)object0), d0);
    }

    public final Object emit(L l0, d d0) {
        this.b.startStylusHandwriting();
        return L.INSTANCE;
    }
}

