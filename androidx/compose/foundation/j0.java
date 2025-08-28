package androidx.compose.foundation;

import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.e0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class j0 {
    public static final int $stable;
    public final long a;
    public final O0 b;

    public j0(long v, O0 o00, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = e0.Color(0xFF666666L);
        }
        if((v1 & 2) != 0) {
            o00 = PaddingKt.PaddingValues-YgX7TsA$default(0.0f, 0.0f, 3, null);
        }
        this(v, o00, null);
    }

    public j0(long v, O0 o00, s s0) {
        super();
        this.a = v;
        this.b = o00;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        Class class0 = object0 == null ? null : object0.getClass();
        if(!A.areEqual(j0.class, class0)) {
            return false;
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration");
        return b0.equals-impl0(this.a, ((j0)object0).a) ? A.areEqual(this.b, ((j0)object0).b) : false;
    }

    public final O0 getDrawPadding() {
        return this.b;
    }

    public final long getGlowColor-0d7_KjU() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + b0.hashCode-impl(this.a) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("OverscrollConfiguration(glowColor=");
        androidx.compose.animation.j0.z(this.a, ", drawPadding=", stringBuilder0);
        stringBuilder0.append(this.b);
        stringBuilder0.append(')');
        return stringBuilder0.toString();
    }
}

