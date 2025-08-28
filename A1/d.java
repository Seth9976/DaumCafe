package a1;

import kotlin.jvm.internal.A;

public final class d {
    public static final int $stable;
    public final String a;

    public d(String s) {
        super();
        this.a = s;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof d && A.areEqual(this.a, ((d)object0).a);
    }

    public final String getName() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    public final e to(Object object0) {
        return new e(this, object0);
    }

    @Override
    public String toString() {
        return this.a;
    }
}

