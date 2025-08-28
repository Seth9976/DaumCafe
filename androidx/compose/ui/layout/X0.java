package androidx.compose.ui.layout;

import androidx.compose.ui.node.q0;
import java.util.List;
import kotlin.jvm.internal.A;

public final class x0 implements n0 {
    public static final int $stable;
    public final w0 a;

    public x0(w0 w00) {
        super();
        this.a = w00;
    }

    public final w0 component1() {
        return this.a;
    }

    public final x0 copy(w0 w00) {
        return new x0(w00);
    }

    public static x0 copy$default(x0 x00, w0 w00, int v, Object object0) {
        if((v & 1) != 0) {
            w00 = x00.a;
        }
        return x00.copy(w00);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof x0 ? A.areEqual(this.a, ((x0)object0).a) : false;
    }

    public final w0 getMeasurePolicy() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicHeight(K k0, List list0, int v) {
        List list1 = q0.getChildrenOfVirtualChildren(k0);
        return this.a.maxIntrinsicHeight(k0, list1, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicWidth(K k0, List list0, int v) {
        List list1 = q0.getChildrenOfVirtualChildren(k0);
        return this.a.maxIntrinsicWidth(k0, list1, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public o0 measure-3p2s80s(androidx.compose.ui.layout.q0 q00, List list0, long v) {
        List list1 = q0.getChildrenOfVirtualChildren(q00);
        return this.a.measure-3p2s80s(q00, list1, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicHeight(K k0, List list0, int v) {
        List list1 = q0.getChildrenOfVirtualChildren(k0);
        return this.a.minIntrinsicHeight(k0, list1, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicWidth(K k0, List list0, int v) {
        List list1 = q0.getChildrenOfVirtualChildren(k0);
        return this.a.minIntrinsicWidth(k0, list1, v);
    }

    @Override
    public String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.a + ')';
    }
}

