package androidx.compose.foundation.layout;

import androidx.compose.ui.f;
import androidx.compose.ui.node.Z0;
import androidx.compose.ui.v;
import g0.e;

public final class n1 extends v implements Z0 {
    public static final int $stable = 8;
    public f o;

    public n1(f f0) {
        super();
        this.o = f0;
    }

    public final f getVertical() {
        return this.o;
    }

    public V0 modifyParentData(e e0, Object object0) {
        V0 v00 = object0 instanceof V0 ? ((V0)object0) : null;
        if(v00 == null) {
            v00 = new V0(0.0f, false, null, null, 15, null);
        }
        v00.setCrossAxisAlignment(c0.Companion.vertical$foundation_layout_release(this.o));
        return v00;
    }

    @Override  // androidx.compose.ui.node.Z0
    public Object modifyParentData(e e0, Object object0) {
        return this.modifyParentData(e0, object0);
    }

    public final void setVertical(f f0) {
        this.o = f0;
    }
}

