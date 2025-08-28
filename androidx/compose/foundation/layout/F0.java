package androidx.compose.foundation.layout;

import androidx.compose.ui.node.Z0;
import androidx.compose.ui.v;
import g0.e;
import kotlin.jvm.internal.A;

public final class f0 extends v implements Z0 {
    public static final int $stable = 8;
    public float o;

    public f0(float f) {
        super();
        this.o = f;
    }

    public final float getFraction() {
        return this.o;
    }

    public V0 modifyParentData(e e0, Object object0) {
        V0 v00 = object0 instanceof V0 ? ((V0)object0) : null;
        if(v00 == null) {
            v00 = new V0(0.0f, false, null, null, 15, null);
        }
        r0 r00 = v00.getFlowLayoutData();
        if(r00 == null) {
            r00 = new r0(this.o);
        }
        v00.setFlowLayoutData(r00);
        r0 r01 = v00.getFlowLayoutData();
        A.checkNotNull(r01);
        r01.setFillCrossAxisFraction(this.o);
        return v00;
    }

    @Override  // androidx.compose.ui.node.Z0
    public Object modifyParentData(e e0, Object object0) {
        return this.modifyParentData(e0, object0);
    }

    public final void setFraction(float f) {
        this.o = f;
    }
}

