package b0;

import B.e;
import androidx.compose.animation.j0;

public final class o {
    public static final int $stable;
    public final int a;
    public final int b;
    public final boolean c;

    public o(int v, int v1, boolean z) {
        super();
        this.a = v;
        this.b = v1;
        this.c = z;
    }

    public final int component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final boolean component3() {
        return this.c;
    }

    public final o copy(int v, int v1, boolean z) {
        return new o(v, v1, z);
    }

    public static o copy$default(o o0, int v, int v1, boolean z, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = o0.a;
        }
        if((v2 & 2) != 0) {
            v1 = o0.b;
        }
        if((v2 & 4) != 0) {
            z = o0.c;
        }
        return o0.copy(v, v1, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof o)) {
            return false;
        }
        if(this.a != ((o)object0).a) {
            return false;
        }
        return this.b == ((o)object0).b ? this.c == ((o)object0).c : false;
    }

    public final int getEnd() {
        return this.b;
    }

    public final int getStart() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.c) + j0.c(this.b, this.a * 0x1F, 0x1F);
    }

    public final boolean isRtl() {
        return this.c;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("BidiRun(start=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", end=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", isRtl=");
        return e.s(stringBuilder0, this.c, ')');
    }
}

