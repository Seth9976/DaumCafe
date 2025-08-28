package androidx.compose.animation;

import androidx.compose.ui.g;
import androidx.compose.ui.layout.B;
import kotlin.jvm.internal.A;

public final class p extends o0 {
    public static final int $stable;
    public static final o Key;
    public final B a;
    public final g b;

    static {
        p.Key = new o(null);
    }

    public p(B b0, g g0) {
        super(null);
        this.a = b0;
        this.b = g0;
    }

    public final B component1() {
        return this.a;
    }

    public final g component2() {
        return this.b;
    }

    public final p copy(B b0, g g0) {
        return new p(b0, g0);
    }

    public static p copy$default(p p0, B b0, g g0, int v, Object object0) {
        if((v & 1) != 0) {
            b0 = p0.a;
        }
        if((v & 2) != 0) {
            g0 = p0.b;
        }
        return p0.copy(b0, g0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof p)) {
            return false;
        }
        return A.areEqual(this.a, ((p)object0).a) ? A.areEqual(this.b, ((p)object0).b) : false;
    }

    public final g getAlignment() {
        return this.b;
    }

    public final B getContentScale() {
        return this.a;
    }

    @Override  // androidx.compose.animation.o0
    public p0 getKey$animation_release() {
        return p.Key;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "ContentScaleTransitionEffect(contentScale=" + this.a + ", alignment=" + this.b + ')';
    }
}

