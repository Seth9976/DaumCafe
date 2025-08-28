package androidx.compose.ui.platform;

import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.i;

public final class b2 implements i {
    public final S0 b;

    public b2(S0 s00) {
        super();
        this.b = s00;
    }

    public final Object emit(float f, d d0) {
        this.b.setScaleFactor(f);
        return L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((Number)object0).floatValue(), d0);
    }
}

