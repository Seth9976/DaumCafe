package androidx.compose.material3;

import O7.a;
import U7.l;
import Z7.q;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.internal.n;
import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.i;

public final class f0 implements i {
    public final LazyListState b;
    public final l c;
    public final n d;
    public final q e;

    public f0(LazyListState lazyListState0, l l0, n n0, q q0) {
        super();
        this.b = lazyListState0;
        this.c = l0;
        this.d = n0;
        this.e = q0;
    }

    public final Object emit(int v, d d0) {
        int v1 = this.b.getFirstVisibleItemIndex();
        int v2 = this.b.getFirstVisibleItemIndex();
        Long long0 = a.boxLong(this.d.getMonth(this.e.getFirst() + v1 / 12, v2 % 12 + 1).getStartUtcTimeMillis());
        this.c.invoke(long0);
        return L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((Number)object0).intValue(), d0);
    }
}

