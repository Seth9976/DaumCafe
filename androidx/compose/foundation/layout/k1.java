package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import g0.e;
import kotlin.jvm.internal.A;

public final class k1 implements p1 {
    public final p1 a;
    public final p1 b;

    public k1(p1 p10, p1 p11) {
        super();
        this.a = p10;
        this.b = p11;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof k1 ? A.areEqual(((k1)object0).a, this.a) && A.areEqual(((k1)object0).b, this.b) : false;
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getBottom(e e0) {
        return Math.max(this.a.getBottom(e0), this.b.getBottom(e0));
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getLeft(e e0, LayoutDirection layoutDirection0) {
        return Math.max(this.a.getLeft(e0, layoutDirection0), this.b.getLeft(e0, layoutDirection0));
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getRight(e e0, LayoutDirection layoutDirection0) {
        return Math.max(this.a.getRight(e0, layoutDirection0), this.b.getRight(e0, layoutDirection0));
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getTop(e e0) {
        return Math.max(this.a.getTop(e0), this.b.getTop(e0));
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() * 0x1F + this.a.hashCode();
    }

    @Override
    public String toString() {
        return "(" + this.a + " ∪ " + this.b + ')';
    }
}

