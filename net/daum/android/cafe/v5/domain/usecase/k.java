package net.daum.android.cafe.v5.domain.usecase;

import kotlin.jvm.internal.A;

public final class k extends m {
    public static final int $stable;
    public final Object a;

    public k(Object object0) {
        A.checkNotNullParameter(object0, "result");
        super(null);
        this.a = object0;
    }

    public final Object component1() {
        return this.a;
    }

    public final k copy(Object object0) {
        A.checkNotNullParameter(object0, "result");
        return new k(object0);
    }

    public static k copy$default(k k0, Object object0, int v, Object object1) {
        if((v & 1) != 0) {
            object0 = k0.a;
        }
        return k0.copy(object0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof k ? A.areEqual(this.a, ((k)object0).a) : false;
    }

    public final Object getResult() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "Complete(result=" + this.a + ")";
    }
}

