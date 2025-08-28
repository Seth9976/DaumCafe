package a1;

import kotlin.jvm.internal.A;

public final class e {
    public static final int $stable;
    public final d a;
    public final Object b;

    public e(d d0, Object object0) {
        super();
        this.a = d0;
        this.b = object0;
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof e && A.areEqual(this.a, ((e)object0).a) && A.areEqual(this.b, ((e)object0).b);
    }

    public final d getKey$glance_release() {
        return this.a;
    }

    public final Object getValue$glance_release() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override
    public String toString() {
        return "(" + this.a.getName() + ", " + this.b + ')';
    }
}

