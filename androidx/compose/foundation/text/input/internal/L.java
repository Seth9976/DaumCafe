package androidx.compose.foundation.text.input.internal;

import B.e;
import androidx.compose.animation.j0;

public final class l {
    public int a;
    public int b;
    public int c;
    public int d;

    public l(int v, int v1, int v2, int v3) {
        super();
        this.a = v;
        this.b = v1;
        this.c = v2;
        this.d = v3;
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

    public final int component4() {
        return this.d;
    }

    public final l copy(int v, int v1, int v2, int v3) {
        return new l(v, v1, v2, v3);
    }

    public static l copy$default(l l0, int v, int v1, int v2, int v3, int v4, Object object0) {
        if((v4 & 1) != 0) {
            v = l0.a;
        }
        if((v4 & 2) != 0) {
            v1 = l0.b;
        }
        if((v4 & 4) != 0) {
            v2 = l0.c;
        }
        if((v4 & 8) != 0) {
            v3 = l0.d;
        }
        return l0.copy(v, v1, v2, v3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof l)) {
            return false;
        }
        if(this.a != ((l)object0).a) {
            return false;
        }
        if(this.b != ((l)object0).b) {
            return false;
        }
        return this.c == ((l)object0).c ? this.d == ((l)object0).d : false;
    }

    public final int getOriginalEnd() {
        return this.d;
    }

    public final int getOriginalStart() {
        return this.c;
    }

    public final int getPreEnd() {
        return this.b;
    }

    public final int getPreStart() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.d + j0.c(this.c, j0.c(this.b, this.a * 0x1F, 0x1F), 0x1F);
    }

    public final void setOriginalEnd(int v) {
        this.d = v;
    }

    public final void setOriginalStart(int v) {
        this.c = v;
    }

    public final void setPreEnd(int v) {
        this.b = v;
    }

    public final void setPreStart(int v) {
        this.a = v;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Change(preStart=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", preEnd=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", originalStart=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", originalEnd=");
        return e.r(stringBuilder0, this.d, ')');
    }
}

