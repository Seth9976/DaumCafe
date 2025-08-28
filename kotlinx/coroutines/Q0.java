package kotlinx.coroutines;

import kotlin.L;

public final class q0 extends s0 {
    public final r c;
    public final u0 d;

    public q0(u0 u00, long v, r r0) {
        this.d = u00;
        super(v);
        this.c = r0;
    }

    @Override
    public void run() {
        this.c.resumeUndispatched(this.d, L.INSTANCE);
    }

    @Override  // kotlinx.coroutines.s0
    public String toString() {
        return super.toString() + this.c;
    }
}

