package androidx.compose.foundation.text.input;

import B.e;
import kotlin.jvm.internal.s;

public final class p implements r {
    public static final int $stable;
    public final int a;
    public final int b;

    public p() {
        this(0, 0, 3, null);
    }

    public p(int v, int v1) {
        super();
        this.a = v;
        this.b = v1;
        if(1 > v || v > v1) {
            throw new IllegalArgumentException(("Expected 1 ≤ minHeightInLines ≤ maxHeightInLines, were " + v + ", " + v1).toString());
        }
    }

    public p(int v, int v1, int v2, s s0) {
        if((v2 & 1) != 0) {
            v = 1;
        }
        if((v2 & 2) != 0) {
            v1 = 0x7FFFFFFF;
        }
        this(v, v1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        Class class0 = object0.getClass();
        if(p.class != class0) {
            return false;
        }
        return this.a == ((p)object0).a ? this.b == ((p)object0).b : false;
    }

    public final int getMaxHeightInLines() {
        return this.b;
    }

    public final int getMinHeightInLines() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a * 0x1F + this.b;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("MultiLine(minHeightInLines=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", maxHeightInLines=");
        return e.r(stringBuilder0, this.b, ')');
    }
}

