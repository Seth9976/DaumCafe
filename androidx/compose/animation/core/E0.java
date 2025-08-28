package androidx.compose.animation.core;

import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class e0 implements H {
    public static final int $stable;
    public final int a;
    public final C b;
    public final RepeatMode c;
    public final long d;

    @f
    public e0(int v, C c0, RepeatMode repeatMode0) {
        this(v, c0, repeatMode0, o0.constructor-impl$default(0, 0, 2, null), null);
    }

    public e0(int v, C c0, RepeatMode repeatMode0, int v1, s s0) {
        if((v1 & 4) != 0) {
            repeatMode0 = RepeatMode.Restart;
        }
        this(v, c0, repeatMode0);
    }

    public e0(int v, C c0, RepeatMode repeatMode0, long v1, int v2, s s0) {
        if((v2 & 4) != 0) {
            repeatMode0 = RepeatMode.Restart;
        }
        if((v2 & 8) != 0) {
            v1 = o0.constructor-impl$default(0, 0, 2, null);
        }
        this(v, c0, repeatMode0, v1, null);
    }

    public e0(int v, C c0, RepeatMode repeatMode0, long v1, s s0) {
        super();
        this.a = v;
        this.b = c0;
        this.c = repeatMode0;
        this.d = v1;
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof e0 && ((e0)object0).a == this.a && A.areEqual(((e0)object0).b, this.b) && ((e0)object0).c == this.c && o0.equals-impl0(((e0)object0).d, this.d);
    }

    public final C getAnimation() {
        return this.b;
    }

    public final long getInitialStartOffset-Rmkjzm4() {
        return this.d;
    }

    public final int getIterations() {
        return this.a;
    }

    public final RepeatMode getRepeatMode() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return o0.hashCode-impl(this.d) + (this.c.hashCode() + (this.b.hashCode() + this.a * 0x1F) * 0x1F) * 0x1F;
    }

    @Override  // androidx.compose.animation.core.H
    public I0 vectorize(F0 f00) {
        return this.vectorize(f00);
    }

    @Override  // androidx.compose.animation.core.H
    public O0 vectorize(F0 f00) {
        N0 n00 = this.b.vectorize(f00);
        return new W0(this.a, n00, this.c, this.d, null);
    }
}

