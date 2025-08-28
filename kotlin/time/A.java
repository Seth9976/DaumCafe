package kotlin.time;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class a implements x {
    public final x b;
    public final long c;

    public a(x x0, long v, s s0) {
        A.checkNotNullParameter(x0, "mark");
        super();
        this.b = x0;
        this.c = v;
    }

    @Override  // kotlin.time.x
    public long elapsedNow-UwyO8pc() {
        return g.minus-LRDsOJo(this.b.elapsedNow-UwyO8pc(), this.c);
    }

    public final long getAdjustment-UwyO8pc() {
        return this.c;
    }

    public final x getMark() {
        return this.b;
    }

    @Override  // kotlin.time.x
    public boolean hasNotPassedNow() {
        return w.hasNotPassedNow(this);
    }

    @Override  // kotlin.time.x
    public boolean hasPassedNow() {
        return w.hasPassedNow(this);
    }

    @Override  // kotlin.time.x
    public x minus-LRDsOJo(long v) {
        return w.minus-LRDsOJo(this, v);
    }

    @Override  // kotlin.time.x
    public x plus-LRDsOJo(long v) {
        long v1 = g.plus-LRDsOJo(this.c, v);
        return new a(this.b, v1, null);
    }
}

