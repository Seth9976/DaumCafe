package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import g0.e;
import kotlin.jvm.internal.A;

public final class a implements p1 {
    public final p1 a;
    public final p1 b;

    public a(p1 p10, p1 p11) {
        super();
        this.a = p10;
        this.b = p11;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof a ? A.areEqual(((a)object0).a, this.a) && A.areEqual(((a)object0).b, this.b) : false;
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getBottom(e e0) {
        int v = this.a.getBottom(e0);
        return this.b.getBottom(e0) + v;
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getLeft(e e0, LayoutDirection layoutDirection0) {
        int v = this.a.getLeft(e0, layoutDirection0);
        return this.b.getLeft(e0, layoutDirection0) + v;
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getRight(e e0, LayoutDirection layoutDirection0) {
        int v = this.a.getRight(e0, layoutDirection0);
        return this.b.getRight(e0, layoutDirection0) + v;
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getTop(e e0) {
        int v = this.a.getTop(e0);
        return this.b.getTop(e0) + v;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() * 0x1F + this.a.hashCode();
    }

    @Override
    public String toString() {
        return "(" + this.a + " + " + this.b + ')';
    }
}

