package androidx.work.impl.constraints;

import androidx.work.impl.model.K;
import kotlin.L;
import kotlinx.coroutines.flow.i;

public final class g implements i {
    public final f b;
    public final K c;

    public g(f f0, K k0) {
        super();
        this.b = f0;
        this.c = k0;
    }

    public final Object emit(d d0, kotlin.coroutines.d d1) {
        this.b.onConstraintsStateChanged(this.c, d0);
        return L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, kotlin.coroutines.d d0) {
        return this.emit(((d)object0), d0);
    }
}

