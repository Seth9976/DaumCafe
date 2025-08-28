package androidx.compose.ui.graphics;

import B.e;
import O.i;
import androidx.compose.animation.j0;
import kotlin.jvm.internal.s;

public final class u1 {
    public static final t1 Companion;
    public final long a;
    public final long b;
    public final float c;
    public static final u1 d;

    static {
        u1.Companion = new t1(null);
        u1.d = new u1(0L, 0L, 0.0f, 7, null);
    }

    public u1(long v, long v1, float f, int v2, s s0) {
        if((v2 & 1) != 0) {
            v = e0.Color(0xFF000000L);
        }
        if((v2 & 2) != 0) {
            v1 = i.Companion.getZero-F1C5BW0();
        }
        if((v2 & 4) != 0) {
            f = 0.0f;
        }
        this(v, v1, f, null);
    }

    public u1(long v, long v1, float f, s s0) {
        super();
        this.a = v;
        this.b = v1;
        this.c = f;
    }

    public static final u1 access$getNone$cp() {
        return u1.d;
    }

    public final u1 copy-qcb84PM(long v, long v1, float f) {
        return new u1(v, v1, f, null);
    }

    public static u1 copy-qcb84PM$default(u1 u10, long v, long v1, float f, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = u10.a;
        }
        if((v2 & 2) != 0) {
            v1 = u10.b;
        }
        if((v2 & 4) != 0) {
            f = u10.c;
        }
        return u10.copy-qcb84PM(v, v1, f);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof u1)) {
            return false;
        }
        if(!b0.equals-impl0(this.a, ((u1)object0).a)) {
            return false;
        }
        return i.equals-impl0(this.b, ((u1)object0).b) ? this.c == ((u1)object0).c : false;
    }

    public final float getBlurRadius() {
        return this.c;
    }

    public static void getBlurRadius$annotations() {
    }

    public final long getColor-0d7_KjU() {
        return this.a;
    }

    public static void getColor-0d7_KjU$annotations() {
    }

    public final long getOffset-F1C5BW0() {
        return this.b;
    }

    public static void getOffset-F1C5BW0$annotations() {
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.c) + (i.hashCode-impl(this.b) + b0.hashCode-impl(this.a) * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Shadow(color=");
        j0.z(this.a, ", offset=", stringBuilder0);
        stringBuilder0.append(i.toString-impl(this.b));
        stringBuilder0.append(", blurRadius=");
        return e.q(stringBuilder0, this.c, ')');
    }
}

