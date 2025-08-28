package androidx.compose.animation;

import java.util.Map;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class n0 {
    public static final int $stable;
    public final C a;
    public final i0 b;
    public final ChangeSize c;
    public final N d;
    public final boolean e;
    public final Map f;

    public n0() {
        this(null, null, null, null, false, null, 0x3F, null);
    }

    public n0(C c0, i0 i00, ChangeSize changeSize0, N n0, boolean z, Map map0) {
        super();
        this.a = c0;
        this.b = i00;
        this.c = changeSize0;
        this.d = n0;
        this.e = z;
        this.f = map0;
    }

    public n0(C c0, i0 i00, ChangeSize changeSize0, N n0, boolean z, Map map0, int v, s s0) {
        if((v & 16) != 0) {
            z = false;
        }
        if((v & 0x20) != 0) {
            map0 = G0.emptyMap();
        }
        this(((v & 1) == 0 ? c0 : null), ((v & 2) == 0 ? i00 : null), ((v & 4) == 0 ? changeSize0 : null), ((v & 8) == 0 ? n0 : null), z, map0);
    }

    public final C component1() {
        return this.a;
    }

    public final i0 component2() {
        return this.b;
    }

    public final ChangeSize component3() {
        return this.c;
    }

    public final N component4() {
        return this.d;
    }

    public final boolean component5() {
        return this.e;
    }

    public final Map component6() {
        return this.f;
    }

    public final n0 copy(C c0, i0 i00, ChangeSize changeSize0, N n0, boolean z, Map map0) {
        return new n0(c0, i00, changeSize0, n0, z, map0);
    }

    public static n0 copy$default(n0 n00, C c0, i0 i00, ChangeSize changeSize0, N n0, boolean z, Map map0, int v, Object object0) {
        if((v & 1) != 0) {
            c0 = n00.a;
        }
        if((v & 2) != 0) {
            i00 = n00.b;
        }
        if((v & 4) != 0) {
            changeSize0 = n00.c;
        }
        if((v & 8) != 0) {
            n0 = n00.d;
        }
        if((v & 16) != 0) {
            z = n00.e;
        }
        if((v & 0x20) != 0) {
            map0 = n00.f;
        }
        return n00.copy(c0, i00, changeSize0, n0, z, map0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof n0)) {
            return false;
        }
        if(!A.areEqual(this.a, ((n0)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((n0)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((n0)object0).c)) {
            return false;
        }
        if(!A.areEqual(this.d, ((n0)object0).d)) {
            return false;
        }
        return this.e == ((n0)object0).e ? A.areEqual(this.f, ((n0)object0).f) : false;
    }

    public final ChangeSize getChangeSize() {
        return this.c;
    }

    public final Map getEffectsMap() {
        return this.f;
    }

    public final C getFade() {
        return this.a;
    }

    public final boolean getHold() {
        return this.e;
    }

    public final N getScale() {
        return this.d;
    }

    public final i0 getSlide() {
        return this.b;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.a == null ? 0 : this.a.hashCode();
        int v2 = this.b == null ? 0 : this.b.hashCode();
        int v3 = this.c == null ? 0 : this.c.hashCode();
        N n0 = this.d;
        if(n0 != null) {
            v = n0.hashCode();
        }
        return this.f.hashCode() + j0.f((((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v) * 0x1F, 0x1F, this.e);
    }

    @Override
    public String toString() {
        return "TransitionData(fade=" + this.a + ", slide=" + this.b + ", changeSize=" + this.c + ", scale=" + this.d + ", hold=" + this.e + ", effectsMap=" + this.f + ')';
    }
}

