package androidx.compose.ui.text.font;

import kotlin.jvm.internal.A;

public final class h {
    public final Object a;

    public h(Object object0) {
        super();
        this.a = object0;
    }

    public static final h box-impl(Object object0) {
        return new h(object0);
    }

    public static Object constructor-impl(Object object0) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return h.equals-impl(this.a, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(Object object0, Object object1) {
        return object1 instanceof h ? A.areEqual(object0, ((h)object1).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(Object object0, Object object1) {
        return A.areEqual(object0, object1);
    }

    public final Object getResult() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return h.hashCode-impl(this.a);
    }

    public static int hashCode-impl(Object object0) {
        return object0 == null ? 0 : object0.hashCode();
    }

    public static final boolean isPermanentFailure-impl(Object object0) {
        return object0 == null;
    }

    @Override
    public String toString() {
        return "AsyncTypefaceResult(result=" + this.a + ')';
    }

    public static String toString-impl(Object object0) [...] // Inlined contents

    public final Object unbox-impl() {
        return this.a;
    }
}

