package androidx.compose.ui.semantics;

import B.e;
import Z7.A;
import Z7.h;
import kotlin.jvm.internal.s;

public final class j {
    public static final int $stable;
    public static final i Companion;
    public final float a;
    public final h b;
    public final int c;
    public static final j d;

    static {
        j.Companion = new i(null);
        j.d = new j(0.0f, A.rangeTo(0.0f, 0.0f), 0, 4, null);
    }

    public j(float f, h h0, int v) {
        super();
        this.a = f;
        this.b = h0;
        this.c = v;
        if(Float.isNaN(f)) {
            throw new IllegalArgumentException("current must not be NaN");
        }
    }

    public j(float f, h h0, int v, int v1, s s0) {
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(f, h0, v);
    }

    public static final j access$getIndeterminate$cp() {
        return j.d;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof j)) {
            return false;
        }
        return this.a == ((j)object0).a && kotlin.jvm.internal.A.areEqual(this.b, ((j)object0).b) ? this.c == ((j)object0).c : false;
    }

    public final float getCurrent() {
        return this.a;
    }

    public final h getRange() {
        return this.b;
    }

    public final int getSteps() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return (this.b.hashCode() + Float.hashCode(this.a) * 0x1F) * 0x1F + this.c;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ProgressBarRangeInfo(current=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", range=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", steps=");
        return e.r(stringBuilder0, this.c, ')');
    }
}

