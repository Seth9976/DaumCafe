package androidx.compose.animation;

import U7.l;
import androidx.compose.animation.core.H;
import kotlin.jvm.internal.A;

public final class i0 {
    public static final int $stable;
    public final l a;
    public final H b;

    public i0(l l0, H h0) {
        super();
        this.a = l0;
        this.b = h0;
    }

    public final l component1() {
        return this.a;
    }

    public final H component2() {
        return this.b;
    }

    public final i0 copy(l l0, H h0) {
        return new i0(l0, h0);
    }

    public static i0 copy$default(i0 i00, l l0, H h0, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = i00.a;
        }
        if((v & 2) != 0) {
            h0 = i00.b;
        }
        return i00.copy(l0, h0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof i0)) {
            return false;
        }
        return A.areEqual(this.a, ((i0)object0).a) ? A.areEqual(this.b, ((i0)object0).b) : false;
    }

    public final H getAnimationSpec() {
        return this.b;
    }

    public final l getSlideOffset() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "Slide(slideOffset=" + this.a + ", animationSpec=" + this.b + ')';
    }
}

