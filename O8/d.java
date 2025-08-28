package o8;

import kotlin.jvm.internal.A;

public final class d extends f {
    public final String a;
    public final String b;

    public d(String s, String s1) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "desc");
        super(null);
        this.a = s;
        this.b = s1;
    }

    @Override  // o8.f
    public String asString() {
        return this.getName() + ':' + this.getDesc();
    }

    public final String component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof d)) {
            return false;
        }
        return A.areEqual(this.a, ((d)object0).a) ? A.areEqual(this.b, ((d)object0).b) : false;
    }

    @Override  // o8.f
    public String getDesc() {
        return this.b;
    }

    @Override  // o8.f
    public String getName() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }
}

