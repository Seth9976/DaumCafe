package kotlin.text;

import Z7.q;
import kotlin.jvm.internal.A;

public final class s {
    public final String a;
    public final q b;

    public s(String s, q q0) {
        A.checkNotNullParameter(s, "value");
        A.checkNotNullParameter(q0, "range");
        super();
        this.a = s;
        this.b = q0;
    }

    public final String component1() {
        return this.a;
    }

    public final q component2() {
        return this.b;
    }

    public final s copy(String s, q q0) {
        A.checkNotNullParameter(s, "value");
        A.checkNotNullParameter(q0, "range");
        return new s(s, q0);
    }

    public static s copy$default(s s0, String s1, q q0, int v, Object object0) {
        if((v & 1) != 0) {
            s1 = s0.a;
        }
        if((v & 2) != 0) {
            q0 = s0.b;
        }
        return s0.copy(s1, q0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof s)) {
            return false;
        }
        return A.areEqual(this.a, ((s)object0).a) ? A.areEqual(this.b, ((s)object0).b) : false;
    }

    public final q getRange() {
        return this.b;
    }

    public final String getValue() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "MatchGroup(value=" + this.a + ", range=" + this.b + ')';
    }
}

