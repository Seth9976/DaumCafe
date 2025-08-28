package androidx.compose.animation;

import U7.p;
import androidx.compose.animation.core.H;
import g0.A;
import kotlin.jvm.internal.s;

public final class h0 implements g0 {
    public final boolean a;
    public final p b;

    public h0(boolean z, p p0) {
        super();
        this.a = z;
        this.b = p0;
    }

    public h0(boolean z, p p0, int v, s s0) {
        if((v & 1) != 0) {
            z = true;
        }
        this(z, p0);
    }

    @Override  // androidx.compose.animation.g0
    public H createAnimationSpec-TemP2vQ(long v, long v1) {
        A a0 = A.box-impl(v);
        A a1 = A.box-impl(v1);
        return (H)this.b.invoke(a0, a1);
    }

    @Override  // androidx.compose.animation.g0
    public boolean getClip() {
        return this.a;
    }

    public final p getSizeAnimationSpec() {
        return this.b;
    }
}

