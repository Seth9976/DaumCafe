package androidx.compose.foundation.lazy.layout;

import java.util.ArrayList;
import java.util.List;

public final class a0 implements j0 {
    public final ArrayList a;
    public final c0 b;

    public a0(c0 c00) {
        this.b = c00;
        super();
        this.a = new ArrayList();
    }

    public final List getRequests() {
        return this.a;
    }

    @Override  // androidx.compose.foundation.lazy.layout.j0
    public void schedulePrefetch(int v) {
        this.schedulePrefetch-0kLqBqw(v, d0.access$getZeroConstraints$p());
    }

    @Override  // androidx.compose.foundation.lazy.layout.j0
    public void schedulePrefetch-0kLqBqw(int v, long v1) {
        c0 c00 = this.b;
        n0 n00 = c00.getPrefetchHandleProvider$foundation_release();
        if(n00 == null) {
            return;
        }
        p0 p00 = n00.createNestedPrefetchRequest-VKLhPVY(v, v1, c0.access$getPrefetchMetrics$p(c00));
        this.a.add(p00);
    }
}

