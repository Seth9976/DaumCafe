package androidx.compose.ui.text;

import B.e;
import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class y {
    public static final int $stable = 8;
    public final z a;
    public final int b;
    public final int c;

    public y(z z0, int v, int v1) {
        super();
        this.a = z0;
        this.b = v;
        this.c = v1;
    }

    public final z component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final y copy(z z0, int v, int v1) {
        return new y(z0, v, v1);
    }

    public static y copy$default(y y0, z z0, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            z0 = y0.a;
        }
        if((v2 & 2) != 0) {
            v = y0.b;
        }
        if((v2 & 4) != 0) {
            v1 = y0.c;
        }
        return y0.copy(z0, v, v1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof y)) {
            return false;
        }
        if(!A.areEqual(this.a, ((y)object0).a)) {
            return false;
        }
        return this.b == ((y)object0).b ? this.c == ((y)object0).c : false;
    }

    public final int getEndIndex() {
        return this.c;
    }

    public final z getIntrinsics() {
        return this.a;
    }

    public final int getStartIndex() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.c + j0.c(this.b, this.a.hashCode() * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", startIndex=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", endIndex=");
        return e.r(stringBuilder0, this.c, ')');
    }
}

