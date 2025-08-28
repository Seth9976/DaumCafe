package androidx.compose.foundation.lazy.layout;

import kotlin.jvm.internal.A;

public final class u0 {
    public final Object a;

    public u0(Object object0) {
        super();
        this.a = object0;
    }

    public static final u0 box-impl(Object object0) {
        return new u0(object0);
    }

    public static Object constructor-impl(Object object0) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return u0.equals-impl(this.a, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(Object object0, Object object1) {
        return object1 instanceof u0 ? A.areEqual(object0, ((u0)object1).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(Object object0, Object object1) {
        return A.areEqual(object0, object1);
    }

    public final Object getValue() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return u0.hashCode-impl(this.a);
    }

    public static int hashCode-impl(Object object0) {
        return object0 == null ? 0 : object0.hashCode();
    }

    @Override
    public String toString() {
        return "StableValue(value=" + this.a + ')';
    }

    public static String toString-impl(Object object0) [...] // Inlined contents

    public final Object unbox-impl() {
        return this.a;
    }
}

