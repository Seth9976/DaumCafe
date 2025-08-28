package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import g0.e;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class M0 implements p1 {
    public final p1 a;
    public final int b;

    public M0(p1 p10, int v, s s0) {
        super();
        this.a = p10;
        this.b = v;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof M0 ? A.areEqual(this.a, ((M0)object0).a) && v1.equals-impl0(this.b, ((M0)object0).b) : false;
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getBottom(e e0) {
        int v = v1.Companion.getBottom-JoeWqyM();
        return v1.hasAny-bkgdKaI$foundation_layout_release(this.b, v) ? this.a.getBottom(e0) : 0;
    }

    public final p1 getInsets() {
        return this.a;
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getLeft(e e0, LayoutDirection layoutDirection0) {
        int v = layoutDirection0 == LayoutDirection.Ltr ? v1.Companion.getAllowLeftInLtr-JoeWqyM$foundation_layout_release() : v1.Companion.getAllowLeftInRtl-JoeWqyM$foundation_layout_release();
        return v1.hasAny-bkgdKaI$foundation_layout_release(this.b, v) ? this.a.getLeft(e0, layoutDirection0) : 0;
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getRight(e e0, LayoutDirection layoutDirection0) {
        int v = layoutDirection0 == LayoutDirection.Ltr ? v1.Companion.getAllowRightInLtr-JoeWqyM$foundation_layout_release() : v1.Companion.getAllowRightInRtl-JoeWqyM$foundation_layout_release();
        return v1.hasAny-bkgdKaI$foundation_layout_release(this.b, v) ? this.a.getRight(e0, layoutDirection0) : 0;
    }

    public final int getSides-JoeWqyM() {
        return this.b;
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getTop(e e0) {
        int v = v1.Companion.getTop-JoeWqyM();
        return v1.hasAny-bkgdKaI$foundation_layout_release(this.b, v) ? this.a.getTop(e0) : 0;
    }

    @Override
    public int hashCode() {
        return v1.hashCode-impl(this.b) + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "(" + this.a + " only " + v1.toString-impl(this.b) + ')';
    }
}

