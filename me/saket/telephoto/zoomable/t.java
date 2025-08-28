package me.saket.telephoto.zoomable;

import androidx.compose.ui.graphics.painter.Painter;
import kotlin.jvm.internal.A;

public final class t implements s {
    public final Painter a;

    public t(Painter painter0) {
        super();
        this.a = painter0;
    }

    public static final t box-impl(Painter painter0) {
        return new t(painter0);
    }

    public static Painter constructor-impl(Painter painter0) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return t.equals-impl(this.a, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(Painter painter0, Object object0) {
        return object0 instanceof t ? A.areEqual(painter0, ((t)object0).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(Painter painter0, Painter painter1) {
        return A.areEqual(painter0, painter1);
    }

    public final Painter getPainter() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return t.hashCode-impl(this.a);
    }

    public static int hashCode-impl(Painter painter0) {
        return painter0 == null ? 0 : painter0.hashCode();
    }

    @Override
    public String toString() {
        return "PainterDelegate(painter=" + this.a + ")";
    }

    public static String toString-impl(Painter painter0) [...] // Inlined contents

    public final Painter unbox-impl() {
        return this.a;
    }
}

