package androidx.compose.foundation.text.input.internal;

import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.i;

public final class a implements i {
    public final P b;

    public a(P p0) {
        super();
        this.b = p0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((L)object0), d0);
    }

    public final Object emit(L l0, d d0) {
        ((InputMethodManagerImpl)this.b).startStylusHandwriting();
        return L.INSTANCE;
    }
}

