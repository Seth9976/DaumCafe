package v1;

import kotlin.jvm.internal.A;
import u1.c;

public final class g {
    public final c a;
    public final String b;

    public g(c c0, String s) {
        A.checkNotNullParameter(c0, "buyer");
        A.checkNotNullParameter(s, "name");
        super();
        this.a = c0;
        this.b = s;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof g ? A.areEqual(this.a, ((g)object0).a) && A.areEqual(this.b, ((g)object0).b) : false;
    }

    public final c getBuyer() {
        return this.a;
    }

    public final String getName() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "LeaveCustomAudience: buyer=" + this.a + ", name=" + this.b;
    }
}

