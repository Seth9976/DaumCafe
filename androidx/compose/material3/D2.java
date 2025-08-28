package androidx.compose.material3;

import B.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class d2 {
    public static final int $stable;
    public final a a;
    public final a b;
    public final a c;
    public final a d;
    public final a e;

    public d2() {
        this(null, null, null, null, null, 0x1F, null);
    }

    public d2(a a0, a a1, a a2, a a3, a a4) {
        super();
        this.a = a0;
        this.b = a1;
        this.c = a2;
        this.d = a3;
        this.e = a4;
    }

    public d2(a a0, a a1, a a2, a a3, a a4, int v, s s0) {
        if((v & 1) != 0) {
            a0 = c2.INSTANCE.getExtraSmall();
        }
        if((v & 2) != 0) {
            a1 = c2.INSTANCE.getSmall();
        }
        if((v & 4) != 0) {
            a2 = c2.INSTANCE.getMedium();
        }
        if((v & 8) != 0) {
            a3 = c2.INSTANCE.getLarge();
        }
        if((v & 16) != 0) {
            a4 = c2.INSTANCE.getExtraLarge();
        }
        this(a0, a1, a2, a3, a4);
    }

    public final d2 copy(a a0, a a1, a a2, a a3, a a4) {
        return new d2(a0, a1, a2, a3, a4);
    }

    public static d2 copy$default(d2 d20, a a0, a a1, a a2, a a3, a a4, int v, Object object0) {
        if((v & 1) != 0) {
            a0 = d20.a;
        }
        if((v & 2) != 0) {
            a1 = d20.b;
        }
        if((v & 4) != 0) {
            a2 = d20.c;
        }
        if((v & 8) != 0) {
            a3 = d20.d;
        }
        if((v & 16) != 0) {
            a4 = d20.e;
        }
        return d20.copy(a0, a1, a2, a3, a4);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof d2)) {
            return false;
        }
        if(!A.areEqual(this.a, ((d2)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((d2)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((d2)object0).c)) {
            return false;
        }
        return A.areEqual(this.d, ((d2)object0).d) ? A.areEqual(this.e, ((d2)object0).e) : false;
    }

    public final a getExtraLarge() {
        return this.e;
    }

    public final a getExtraSmall() {
        return this.a;
    }

    public final a getLarge() {
        return this.d;
    }

    public final a getMedium() {
        return this.c;
    }

    public final a getSmall() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.e.hashCode() + (this.d.hashCode() + (this.c.hashCode() + (this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F) * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        return "Shapes(extraSmall=" + this.a + ", small=" + this.b + ", medium=" + this.c + ", large=" + this.d + ", extraLarge=" + this.e + ')';
    }
}

