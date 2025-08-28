package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import java.util.List;
import kotlin.collections.f0;

public final class t0 implements n0 {
    public final FlowMeasurePolicy a;

    public t0(FlowMeasurePolicy flowMeasurePolicy0) {
        super();
        this.a = flowMeasurePolicy0;
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicHeight(K k0, List list0, int v) {
        return n0.super.maxIntrinsicHeight(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicWidth(K k0, List list0, int v) {
        return n0.super.maxIntrinsicWidth(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public final o0 measure-3p2s80s(q0 q00, List list0, long v) {
        List list1 = f0.listOf(list0);
        return this.a.measure-3p2s80s(q00, list1, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicHeight(K k0, List list0, int v) {
        return n0.super.minIntrinsicHeight(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicWidth(K k0, List list0, int v) {
        return n0.super.minIntrinsicWidth(k0, list0, v);
    }
}

