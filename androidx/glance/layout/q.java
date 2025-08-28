package androidx.glance.layout;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import g0.j;
import java.util.List;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class q {
    public static final int $stable;
    public static final p Companion;
    public final float a;
    public final List b;
    public static final q c;

    static {
        q.Companion = new p(null);
        q.$stable = 8;
        q.c = new q(0.0f, null, 3, null);
    }

    public q(float f, List list0, int v, s s0) {
        if((v & 1) != 0) {
            f = 0.0f;
        }
        if((v & 2) != 0) {
            list0 = h0.emptyList();
        }
        this(f, list0, null);
    }

    public q(float f, List list0, s s0) {
        super();
        this.a = f;
        this.b = list0;
    }

    public q(int v) {
        this(0.0f, f0.listOf(v), 1, null);
    }

    public static final q access$getZero$cp() {
        return q.c;
    }

    public final float component1-D9Ej5fM() {
        return this.a;
    }

    public final List component2() {
        return this.b;
    }

    public final q copy-D5KLDUw(float f, List list0) {
        return new q(f, list0, null);
    }

    public static q copy-D5KLDUw$default(q q0, float f, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            f = q0.a;
        }
        if((v & 2) != 0) {
            list0 = q0.b;
        }
        return q0.copy-D5KLDUw(f, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof q)) {
            return false;
        }
        return j.equals-impl0(this.a, ((q)object0).a) ? A.areEqual(this.b, ((q)object0).b) : false;
    }

    public final float getDp-D9Ej5fM() {
        return this.a;
    }

    public final List getResourceIds() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + j.hashCode-impl(this.a) * 0x1F;
    }

    public final q plus(q q0) {
        List list0 = s0.plus(this.b, q0.b);
        return new q(this.a + q0.a, list0, null);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("PaddingDimension(dp=");
        j0.w(this.a, ", resourceIds=", stringBuilder0);
        return a.u(stringBuilder0, this.b, ')');
    }
}

