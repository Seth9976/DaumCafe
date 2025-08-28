package androidx.glance.session;

import kotlin.coroutines.m;
import kotlin.time.g;
import kotlinx.coroutines.V;

public final class r implements q, V {
    public final V b;
    public final long c;

    public r(V v0) {
        super();
        this.b = v0;
        this.c = g.Companion.getINFINITE-UwyO8pc();
    }

    @Override  // androidx.glance.session.q
    public void addTime-LRDsOJo(long v) {
    }

    @Override  // androidx.glance.session.q, kotlinx.coroutines.V
    public m getCoroutineContext() {
        return this.b.getCoroutineContext();
    }

    @Override  // androidx.glance.session.q
    public long getTimeLeft-UwyO8pc() {
        return this.c;
    }

    @Override  // androidx.glance.session.q
    public void startTimer-LRDsOJo(long v) {
    }
}

