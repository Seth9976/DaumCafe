package f1;

import android.content.Context;
import androidx.compose.ui.graphics.b0;
import kotlin.jvm.internal.s;

public final class j implements a {
    public static final int $stable;
    public final long a;

    public j(long v, s s0) {
        super();
        this.a = v;
    }

    public final long component1-0d7_KjU() {
        return this.a;
    }

    public final j copy-8_81llA(long v) {
        return new j(v, null);
    }

    public static j copy-8_81llA$default(j j0, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = j0.a;
        }
        return j0.copy-8_81llA(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof j ? b0.equals-impl0(this.a, ((j)object0).a) : false;
    }

    public final long getColor-0d7_KjU() {
        return this.a;
    }

    @Override  // f1.a
    public long getColor-vNxB06k(Context context0) {
        return this.a;
    }

    @Override
    public int hashCode() {
        return b0.hashCode-impl(this.a);
    }

    @Override
    public String toString() {
        return "FixedColorProvider(color=" + b0.toString-impl(this.a) + ')';
    }
}

