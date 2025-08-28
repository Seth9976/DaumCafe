package kotlinx.coroutines.flow;

import java.util.Collection;
import kotlin.L;
import kotlin.coroutines.d;

public final class p implements i {
    public final Collection b;

    public p(Collection collection0) {
        super();
        this.b = collection0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        this.b.add(object0);
        return L.INSTANCE;
    }
}

