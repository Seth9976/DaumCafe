package androidx.compose.ui.text;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class g {
    public static final int $stable;
    public final Object a;
    public final int b;
    public final int c;
    public final String d;

    public g(Object object0, int v, int v1) {
        this(object0, v, v1, "");
    }

    public g(Object object0, int v, int v1, String s) {
        super();
        this.a = object0;
        this.b = v;
        this.c = v1;
        this.d = s;
        if(v > v1) {
            throw new IllegalArgumentException("Reversed range is not supported");
        }
    }

    public final Object component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final String component4() {
        return this.d;
    }

    public final g copy(Object object0, int v, int v1, String s) {
        return new g(object0, v, v1, s);
    }

    public static g copy$default(g g0, Object object0, int v, int v1, String s, int v2, Object object1) {
        if((v2 & 1) != 0) {
            object0 = g0.a;
        }
        if((v2 & 2) != 0) {
            v = g0.b;
        }
        if((v2 & 4) != 0) {
            v1 = g0.c;
        }
        if((v2 & 8) != 0) {
            s = g0.d;
        }
        return g0.copy(object0, v, v1, s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof g)) {
            return false;
        }
        if(!A.areEqual(this.a, ((g)object0).a)) {
            return false;
        }
        if(this.b != ((g)object0).b) {
            return false;
        }
        return this.c == ((g)object0).c ? A.areEqual(this.d, ((g)object0).d) : false;
    }

    public final int getEnd() {
        return this.c;
    }

    public final Object getItem() {
        return this.a;
    }

    public final int getStart() {
        return this.b;
    }

    public final String getTag() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return this.a == null ? this.d.hashCode() + j0.c(this.c, j0.c(this.b, 0, 0x1F), 0x1F) : this.d.hashCode() + j0.c(this.c, j0.c(this.b, this.a.hashCode() * 0x1F, 0x1F), 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Range(item=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", start=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", end=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", tag=");
        return j0.q(stringBuilder0, this.d, ')');
    }
}

