package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.b;
import g0.e;

public final class a1 extends b1 {
    public static final int $stable = 8;
    public b o;

    public a1(b b0) {
        super(null);
        this.o = b0;
    }

    public final b getAlignmentLine() {
        return this.o;
    }

    @Override  // androidx.compose.foundation.layout.b1
    public Object modifyParentData(e e0, Object object0) {
        Object object1 = object0 instanceof V0 ? ((V0)object0) : null;
        if(object1 == null) {
            object1 = new V0(0.0f, false, null, null, 15, null);
        }
        androidx.compose.foundation.layout.e e1 = new androidx.compose.foundation.layout.e(this.o);
        ((V0)object1).setCrossAxisAlignment(c0.Companion.Relative$foundation_layout_release(e1));
        return object1;
    }

    public final void setAlignmentLine(b b0) {
        this.o = b0;
    }
}

