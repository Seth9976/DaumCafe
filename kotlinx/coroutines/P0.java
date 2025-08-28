package kotlinx.coroutines;

import kotlin.collections.v;
import kotlinx.coroutines.internal.t;

public abstract class p0 extends L {
    public long b;
    public boolean c;
    public v d;

    public p0() {
        super();
    }

    public final void decrementUseCount(boolean z) {
        long v = this.b - (z ? 0x100000000L : 1L);
        this.b = v;
        if(v > 0L) {
            return;
        }
        if(this.c) {
            this.shutdown();
        }
    }

    public static void decrementUseCount$default(p0 p00, boolean z, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if((v & 1) != 0) {
            z = false;
        }
        p00.decrementUseCount(z);
    }

    public final void dispatchUnconfined(g0 g00) {
        v v0 = this.d;
        if(v0 == null) {
            v0 = new v();
            this.d = v0;
        }
        v0.addLast(g00);
    }

    public final void incrementUseCount(boolean z) {
        this.b = (z ? 0x100000000L : 1L) + this.b;
        if(!z) {
            this.c = true;
        }
    }

    public static void incrementUseCount$default(p0 p00, boolean z, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if((v & 1) != 0) {
            z = false;
        }
        p00.incrementUseCount(z);
    }

    public final boolean isActive() {
        return this.b > 0L;
    }

    public final boolean isUnconfinedLoopActive() {
        return this.b >= 0x100000000L;
    }

    public final boolean isUnconfinedQueueEmpty() {
        return this.d == null ? true : this.d.isEmpty();
    }

    @Override  // kotlinx.coroutines.L
    public final L limitedParallelism(int v) {
        t.checkParallelism(v);
        return this;
    }

    public long processNextEvent() {
        return this.processUnconfinedEvent() ? 0L : 0x7FFFFFFFFFFFFFFFL;
    }

    public final boolean processUnconfinedEvent() {
        v v0 = this.d;
        if(v0 == null) {
            return false;
        }
        g0 g00 = (g0)v0.removeFirstOrNull();
        if(g00 == null) {
            return false;
        }
        g00.run();
        return true;
    }

    public boolean shouldBeProcessedFromContext() [...] // Inlined contents

    public void shutdown() {
    }
}

