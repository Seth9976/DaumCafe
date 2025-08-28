package androidx.compose.ui.text;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class d {
    public final Object a;
    public final int b;
    public int c;
    public final String d;

    public d(Object object0, int v, int v1, String s) {
        super();
        this.a = object0;
        this.b = v;
        this.c = v1;
        this.d = s;
    }

    public d(Object object0, int v, int v1, String s, int v2, s s1) {
        if((v2 & 4) != 0) {
            v1 = 0x80000000;
        }
        if((v2 & 8) != 0) {
            s = "";
        }
        this(object0, v, v1, s);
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

    public final d copy(Object object0, int v, int v1, String s) {
        return new d(object0, v, v1, s);
    }

    public static d copy$default(d d0, Object object0, int v, int v1, String s, int v2, Object object1) {
        if((v2 & 1) != 0) {
            object0 = d0.a;
        }
        if((v2 & 2) != 0) {
            v = d0.b;
        }
        if((v2 & 4) != 0) {
            v1 = d0.c;
        }
        if((v2 & 8) != 0) {
            s = d0.d;
        }
        return d0.copy(object0, v, v1, s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof d)) {
            return false;
        }
        if(!A.areEqual(this.a, ((d)object0).a)) {
            return false;
        }
        if(this.b != ((d)object0).b) {
            return false;
        }
        return this.c == ((d)object0).c ? A.areEqual(this.d, ((d)object0).d) : false;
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

    public final void setEnd(int v) {
        this.c = v;
    }

    public final g toRange(int v) {
        int v1 = this.c;
        if(v1 != 0x80000000) {
            v = v1;
        }
        if(v == 0x80000000) {
            throw new IllegalStateException("Item.end should be set first");
        }
        return new g(this.a, this.b, v, this.d);
    }

    public static g toRange$default(d d0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = 0x80000000;
        }
        return d0.toRange(v);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("MutableRange(item=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", start=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", end=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", tag=");
        return j0.q(stringBuilder0, this.d, ')');
    }
}

