package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.b0;
import androidx.compose.runtime.snapshots.k;
import androidx.compose.runtime.snapshots.l;

public final class w implements r {
    public final LazyListState a;

    public w(LazyListState lazyListState0) {
        super();
        this.a = lazyListState0;
    }

    @Override  // androidx.compose.foundation.lazy.r
    public b0 schedulePrefetch(int v) {
        long v1;
        k k0 = l.Companion;
        LazyListState lazyListState0 = this.a;
        l l0 = k0.getCurrentThreadSnapshot();
        U7.l l1 = l0 == null ? null : l0.getReadObserver();
        l l2 = k0.makeCurrentNonObservable(l0);
        try {
            v1 = ((o)lazyListState0.f.getValue()).getChildConstraints-msEJaDk();
        }
        catch(Throwable throwable0) {
            k0.restoreNonObservable(l0, l2, l1);
            throw throwable0;
        }
        k0.restoreNonObservable(l0, l2, l1);
        return lazyListState0.getPrefetchState$foundation_release().schedulePrefetch-0kLqBqw(v, v1);
    }
}

