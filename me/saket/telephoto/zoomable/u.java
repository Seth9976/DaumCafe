package me.saket.telephoto.zoomable;

import androidx.compose.ui.graphics.painter.Painter;
import kotlin.jvm.internal.A;
import kotlin.time.g;

public final class u {
    public static final int $stable;
    public final s a;
    public final long b;
    public final Painter c;

    public u(s s0, long v, Painter painter0, int v1, kotlin.jvm.internal.s s1) {
        if((v1 & 2) != 0) {
            v = g.Companion.getZERO-UwyO8pc();
        }
        if((v1 & 4) != 0) {
            painter0 = null;
        }
        this(s0, v, painter0, null);
    }

    public u(s s0, long v, Painter painter0, kotlin.jvm.internal.s s1) {
        super();
        this.a = s0;
        this.b = v;
        this.c = painter0;
    }

    public final s component1() {
        return this.a;
    }

    public final long component2-UwyO8pc() {
        return this.b;
    }

    public final Painter component3() {
        return this.c;
    }

    public final u copy-8Mi8wO0(s s0, long v, Painter painter0) {
        return new u(s0, v, painter0, null);
    }

    public static u copy-8Mi8wO0$default(u u0, s s0, long v, Painter painter0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s0 = u0.a;
        }
        if((v1 & 2) != 0) {
            v = u0.b;
        }
        if((v1 & 4) != 0) {
            painter0 = u0.c;
        }
        return u0.copy-8Mi8wO0(s0, v, painter0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof u)) {
            return false;
        }
        if(!A.areEqual(this.a, ((u)object0).a)) {
            return false;
        }
        return g.equals-impl0(this.b, ((u)object0).b) ? A.areEqual(this.c, ((u)object0).c) : false;
    }

    public final long getCrossfadeDuration-UwyO8pc() {
        return this.b;
    }

    public final s getDelegate() {
        return this.a;
    }

    public final Painter getPlaceholder() {
        return this.c;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.a == null ? 0 : this.a.hashCode();
        int v2 = g.hashCode-impl(this.b);
        Painter painter0 = this.c;
        if(painter0 != null) {
            v = painter0.hashCode();
        }
        return (v2 + v1 * 0x1F) * 0x1F + v;
    }

    @Override
    public String toString() {
        String s = g.toString-impl(this.b);
        return "ResolveResult(delegate=" + this.a + ", crossfadeDuration=" + s + ", placeholder=" + this.c + ")";
    }
}

