package e1;

import android.content.Context;
import androidx.compose.animation.j0;
import androidx.compose.ui.graphics.b0;
import f1.a;
import kotlin.jvm.internal.s;

public final class b implements a {
    public static final int $stable;
    public final long a;
    public final long b;

    public b(long v, long v1, s s0) {
        super();
        this.a = v;
        this.b = v1;
    }

    public final long component1-0d7_KjU() {
        return this.a;
    }

    public final long component2-0d7_KjU() {
        return this.b;
    }

    public final b copy--OWjLjI(long v, long v1) {
        return new b(v, v1, null);
    }

    public static b copy--OWjLjI$default(b b0, long v, long v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = b0.a;
        }
        if((v2 & 2) != 0) {
            v1 = b0.b;
        }
        return b0.copy--OWjLjI(v, v1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof b)) {
            return false;
        }
        return b0.equals-impl0(this.a, ((b)object0).a) ? b0.equals-impl0(this.b, ((b)object0).b) : false;
    }

    @Override  // f1.a
    public long getColor-vNxB06k(Context context0) {
        return this.getColor-vNxB06k(c.isNightMode(context0));
    }

    // 去混淆评级： 低(20)
    public final long getColor-vNxB06k(boolean z) {
        return z ? this.b : this.a;
    }

    public final long getDay-0d7_KjU() {
        return this.a;
    }

    public final long getNight-0d7_KjU() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return b0.hashCode-impl(this.b) + b0.hashCode-impl(this.a) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("DayNightColorProvider(day=");
        j0.z(this.a, ", night=", stringBuilder0);
        stringBuilder0.append(b0.toString-impl(this.b));
        stringBuilder0.append(')');
        return stringBuilder0.toString();
    }
}

