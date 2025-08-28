package androidx.compose.runtime.snapshots;

import U7.l;
import U7.p;
import kotlin.collections.s0;
import kotlin.h;

public final class j implements f {
    public final int a;
    public final h b;

    public j(h h0, int v) {
        this.a = v;
        this.b = h0;
        super();
    }

    @Override  // androidx.compose.runtime.snapshots.f
    public final void dispose() {
        if(this.a != 0) {
            l l0 = (l)this.b;
            Object object0 = s.getLock();
            __monitor_enter(object0);
            try {
                s.access$setGlobalWriteObservers$p(s0.minus(s.access$getGlobalWriteObservers$p(), l0));
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            s.access$advanceGlobalSnapshot();
            return;
        }
        p p0 = (p)this.b;
        Object object1 = s.getLock();
        __monitor_enter(object1);
        try {
            s.access$setApplyObservers$p(s0.minus(s.access$getApplyObservers$p(), p0));
        }
        catch(Throwable throwable1) {
            __monitor_exit(object1);
            throw throwable1;
        }
        __monitor_exit(object1);
    }
}

