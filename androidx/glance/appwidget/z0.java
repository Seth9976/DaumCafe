package androidx.glance.appwidget;

import java.util.Set;
import kotlin.jvm.internal.A;

public final class z0 implements B0 {
    public static final int $stable = 8;
    public final Set a;

    public z0(Set set0) {
        super();
        this.a = set0;
        if(set0.isEmpty()) {
            throw new IllegalArgumentException("The set of sizes cannot be empty");
        }
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        Class class0 = object0 == null ? null : object0.getClass();
        if(!A.areEqual(z0.class, class0)) {
            return false;
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type androidx.glance.appwidget.SizeMode.Responsive");
        return A.areEqual(this.a, ((z0)object0).a);
    }

    public final Set getSizes() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "SizeMode.Responsive(sizes=" + this.a + ')';
    }
}

