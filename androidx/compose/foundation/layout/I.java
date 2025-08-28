package androidx.compose.foundation.layout;

import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.K1;
import g0.e;
import x0.f;

public final class i implements p1 {
    public static final int $stable;
    public final int a;
    public final String b;
    public final D0 c;
    public final D0 d;

    public i(int v, String s) {
        super();
        this.a = v;
        this.b = s;
        this.c = S1.mutableStateOf$default(f.NONE, null, 2, null);
        this.d = S1.mutableStateOf$default(Boolean.TRUE, null, 2, null);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof i ? this.a == ((i)object0).a : false;
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getBottom(e e0) {
        return this.getInsets$foundation_layout_release().bottom;
    }

    public final f getInsets$foundation_layout_release() {
        return (f)this.c.getValue();
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getLeft(e e0, LayoutDirection layoutDirection0) {
        return this.getInsets$foundation_layout_release().left;
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getRight(e e0, LayoutDirection layoutDirection0) {
        return this.getInsets$foundation_layout_release().right;
    }

    @Override  // androidx.compose.foundation.layout.p1
    public int getTop(e e0) {
        return this.getInsets$foundation_layout_release().top;
    }

    public final int getType$foundation_layout_release() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a;
    }

    public final boolean isVisible() {
        return ((Boolean)this.d.getValue()).booleanValue();
    }

    public final void setInsets$foundation_layout_release(f f0) {
        this.c.setValue(f0);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(this.b);
        stringBuilder0.append('(');
        stringBuilder0.append(this.getInsets$foundation_layout_release().left);
        stringBuilder0.append(", ");
        stringBuilder0.append(this.getInsets$foundation_layout_release().top);
        stringBuilder0.append(", ");
        stringBuilder0.append(this.getInsets$foundation_layout_release().right);
        stringBuilder0.append(", ");
        return B.e.r(stringBuilder0, this.getInsets$foundation_layout_release().bottom, ')');
    }

    public final void update$foundation_layout_release(K1 k10, int v) {
        int v1 = this.a;
        if(v == 0 || (v & v1) != 0) {
            this.setInsets$foundation_layout_release(k10.getInsets(v1));
            Boolean boolean0 = Boolean.valueOf(k10.isVisible(v1));
            this.d.setValue(boolean0);
        }
    }
}

