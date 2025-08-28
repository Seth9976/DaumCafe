package androidx.compose.foundation.layout;

import androidx.compose.animation.j0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.e;
import g0.j;
import kotlin.jvm.internal.s;

public final class h0 implements p1 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public h0(float f, float f1, float f2, float f3, s s0) {
        super();
        this.a = f;
        this.b = f1;
        this.c = f2;
        this.d = f3;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof h0 ? j.equals-impl0(this.a, ((h0)object0).a) && j.equals-impl0(this.b, ((h0)object0).b) && j.equals-impl0(this.c, ((h0)object0).c) && j.equals-impl0(this.d, ((h0)object0).d) : false;
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getBottom(e e0) {
        return e0.roundToPx-0680j_4(this.d);
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getLeft(e e0, LayoutDirection layoutDirection0) {
        return e0.roundToPx-0680j_4(this.a);
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getRight(e e0, LayoutDirection layoutDirection0) {
        return e0.roundToPx-0680j_4(this.c);
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getTop(e e0) {
        return e0.roundToPx-0680j_4(this.b);
    }

    @Override
    public int hashCode() {
        return j.hashCode-impl(this.d) + j0.b(this.c, j0.b(this.b, j.hashCode-impl(this.a) * 0x1F, 0x1F), 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Insets(left=");
        j0.w(this.a, ", top=", stringBuilder0);
        j0.w(this.b, ", right=", stringBuilder0);
        j0.w(this.c, ", bottom=", stringBuilder0);
        stringBuilder0.append(j.toString-impl(this.d));
        stringBuilder0.append(')');
        return stringBuilder0.toString();
    }
}

