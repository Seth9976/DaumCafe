package androidx.compose.foundation.layout;

import Z7.B;
import androidx.compose.ui.unit.LayoutDirection;
import g0.e;
import kotlin.jvm.internal.A;

public final class e0 implements p1 {
    public final p1 a;
    public final p1 b;

    public e0(p1 p10, p1 p11) {
        super();
        this.a = p10;
        this.b = p11;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof e0 ? A.areEqual(((e0)object0).a, this.a) && A.areEqual(((e0)object0).b, this.b) : false;
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getBottom(e e0) {
        return B.coerceAtLeast(this.a.getBottom(e0) - this.b.getBottom(e0), 0);
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getLeft(e e0, LayoutDirection layoutDirection0) {
        return B.coerceAtLeast(this.a.getLeft(e0, layoutDirection0) - this.b.getLeft(e0, layoutDirection0), 0);
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getRight(e e0, LayoutDirection layoutDirection0) {
        return B.coerceAtLeast(this.a.getRight(e0, layoutDirection0) - this.b.getRight(e0, layoutDirection0), 0);
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getTop(e e0) {
        return B.coerceAtLeast(this.a.getTop(e0) - this.b.getTop(e0), 0);
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "(" + this.a + " - " + this.b + ')';
    }
}

