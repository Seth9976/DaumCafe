package androidx.compose.animation.core;

import kotlin.jvm.internal.A;

public final class m0 implements e {
    public final e a;
    public final long b;

    public m0(e e0, long v) {
        super();
        this.a = e0;
        this.b = v;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof m0 ? ((m0)object0).b == this.b && A.areEqual(((m0)object0).a, this.a) : false;
    }

    public final e getAnimationSpec() {
        return this.a;
    }

    public final long getStartDelayNanos() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.b) + this.a.hashCode() * 0x1F;
    }

    @Override  // androidx.compose.animation.core.e
    public I0 vectorize(F0 f00) {
        return new n0(this.a.vectorize(f00), this.b);
    }
}

