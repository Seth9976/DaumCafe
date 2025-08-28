package androidx.compose.animation;

import androidx.compose.animation.core.Animatable;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class f0 {
    public static final int $stable = 8;
    public final Animatable a;
    public long b;

    public f0(Animatable animatable0, long v, s s0) {
        super();
        this.a = animatable0;
        this.b = v;
    }

    public final Animatable component1() {
        return this.a;
    }

    public final long component2-YbymL2g() {
        return this.b;
    }

    public final f0 copy-O0kMr_c(Animatable animatable0, long v) {
        return new f0(animatable0, v, null);
    }

    public static f0 copy-O0kMr_c$default(f0 f00, Animatable animatable0, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            animatable0 = f00.a;
        }
        if((v1 & 2) != 0) {
            v = f00.b;
        }
        return f00.copy-O0kMr_c(animatable0, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof f0)) {
            return false;
        }
        return A.areEqual(this.a, ((f0)object0).a) ? g0.A.equals-impl0(this.b, ((f0)object0).b) : false;
    }

    public final Animatable getAnim() {
        return this.a;
    }

    public final long getStartSize-YbymL2g() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return g0.A.hashCode-impl(this.b) + this.a.hashCode() * 0x1F;
    }

    public final void setStartSize-ozmzZPI(long v) {
        this.b = v;
    }

    @Override
    public String toString() {
        return "AnimData(anim=" + this.a + ", startSize=" + g0.A.toString-impl(this.b) + ')';
    }
}

