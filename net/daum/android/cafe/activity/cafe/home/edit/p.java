package net.daum.android.cafe.activity.cafe.home.edit;

import B.e;
import androidx.compose.animation.j0;

public final class p extends q {
    public static final int $stable;
    public final int a;
    public final int b;
    public final int c;

    public p(int v, int v1, int v2) {
        super(null);
        this.a = v;
        this.b = v1;
        this.c = v2;
    }

    public final int component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final p copy(int v, int v1, int v2) {
        return new p(v, v1, v2);
    }

    public static p copy$default(p p0, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 1) != 0) {
            v = p0.a;
        }
        if((v3 & 2) != 0) {
            v1 = p0.b;
        }
        if((v3 & 4) != 0) {
            v2 = p0.c;
        }
        return p0.copy(v, v1, v2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof p)) {
            return false;
        }
        if(this.a != ((p)object0).a) {
            return false;
        }
        return this.b == ((p)object0).b ? this.c == ((p)object0).c : false;
    }

    public final int getIndex() {
        return this.a;
    }

    public final int getPercentage() {
        return this.b;
    }

    public final int getTotal() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.c + j0.c(this.b, this.a * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Uploading(index=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", percentage=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", total=");
        return e.l(this.c, ")", stringBuilder0);
    }
}

