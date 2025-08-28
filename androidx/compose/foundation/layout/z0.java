package androidx.compose.foundation.layout;

import U7.l;
import g0.e;

public final class Z0 extends b1 {
    public static final int $stable = 8;
    public l o;

    public Z0(l l0) {
        super(null);
        this.o = l0;
    }

    public final l getBlock() {
        return this.o;
    }

    @Override  // androidx.compose.foundation.layout.b1
    public Object modifyParentData(e e0, Object object0) {
        Object object1 = object0 instanceof V0 ? ((V0)object0) : null;
        if(object1 == null) {
            object1 = new V0(0.0f, false, null, null, 15, null);
        }
        d d0 = new d(this.o);
        ((V0)object1).setCrossAxisAlignment(c0.Companion.Relative$foundation_layout_release(d0));
        return object1;
    }

    public final void setBlock(l l0) {
        this.o = l0;
    }
}

