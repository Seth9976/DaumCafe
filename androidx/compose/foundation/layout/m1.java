package androidx.compose.foundation.layout;

import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.ui.unit.LayoutDirection;
import g0.e;
import kotlin.jvm.internal.A;

public final class m1 implements p1 {
    public static final int $stable;
    public final String a;
    public final D0 b;

    public m1(H0 h00, String s) {
        super();
        this.a = s;
        this.b = S1.mutableStateOf$default(h00, null, 2, null);
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return object0 instanceof m1 ? A.areEqual(this.getValue$foundation_layout_release(), ((m1)object0).getValue$foundation_layout_release()) : false;
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getBottom(e e0) {
        return this.getValue$foundation_layout_release().getBottom();
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getLeft(e e0, LayoutDirection layoutDirection0) {
        return this.getValue$foundation_layout_release().getLeft();
    }

    public final String getName() {
        return this.a;
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getRight(e e0, LayoutDirection layoutDirection0) {
        return this.getValue$foundation_layout_release().getRight();
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getTop(e e0) {
        return this.getValue$foundation_layout_release().getTop();
    }

    public final H0 getValue$foundation_layout_release() {
        return (H0)this.b.getValue();
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    public final void setValue$foundation_layout_release(H0 h00) {
        this.b.setValue(h00);
    }

    @Override
    public String toString() {
        return this.a + "(left=" + this.getValue$foundation_layout_release().getLeft() + ", top=" + this.getValue$foundation_layout_release().getTop() + ", right=" + this.getValue$foundation_layout_release().getRight() + ", bottom=" + this.getValue$foundation_layout_release().getBottom() + ')';
    }
}

