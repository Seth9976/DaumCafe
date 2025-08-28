package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.m1;
import androidx.compose.ui.graphics.w1;
import kotlin.jvm.internal.A;

public final class c {
    public static final b Companion;
    public final w1 a;
    public static final w1 b;
    public static final w1 c;

    static {
        c.Companion = new b(null);
        c.b = m1.getRectangleShape();
        c.c = null;
    }

    public c(w1 w10) {
        super();
        this.a = w10;
    }

    public static final w1 access$getRectangle$cp() {
        return c.b;
    }

    public static final w1 access$getUnbounded$cp() {
        return c.c;
    }

    public static final c box-impl(w1 w10) {
        return new c(w10);
    }

    public static w1 constructor-impl(w1 w10) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return c.equals-impl(this.a, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(w1 w10, Object object0) {
        return object0 instanceof c ? A.areEqual(w10, ((c)object0).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(w1 w10, w1 w11) {
        return A.areEqual(w10, w11);
    }

    public final w1 getShape() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return c.hashCode-impl(this.a);
    }

    public static int hashCode-impl(w1 w10) {
        return w10 == null ? 0 : w10.hashCode();
    }

    @Override
    public String toString() {
        return "BlurredEdgeTreatment(shape=" + this.a + ')';
    }

    public static String toString-impl(w1 w10) [...] // Inlined contents

    public final w1 unbox-impl() {
        return this.a;
    }
}

