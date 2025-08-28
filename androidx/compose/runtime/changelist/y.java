package androidx.compose.runtime.changelist;

import androidx.compose.runtime.C1;
import androidx.compose.runtime.d;
import androidx.compose.runtime.f;
import androidx.compose.runtime.o1;
import kotlin.jvm.internal.A;

public final class y extends N {
    public static final int $stable;
    public static final y INSTANCE;

    static {
        y.INSTANCE = new y(1, 1, null);  // 初始化器: Landroidx/compose/runtime/changelist/N;-><init>(IILkotlin/jvm/internal/s;)V
    }

    @Override  // androidx.compose.runtime.changelist.N
    public void execute(O o0, f f0, C1 c10, o1 o10) {
        d d0 = (d)((T)o0).getObject-31yXWZQ(0);
        int v = ((T)o0).getInt-w8GmfQM(0);
        f0.up();
        A.checkNotNull(f0, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
        f0.insertBottomUp(v, c10.node(d0));
    }

    public final int getGroupAnchor-HpuvwBQ() {
        return 0;
    }

    public final int getInsertIndex-jn0FJLE() {
        return 0;
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.runtime.changelist.N
    public String intParamName-w8GmfQM(int v) {
        return u.equals-impl0(v, 0) ? "insertIndex" : super.intParamName-w8GmfQM(v);
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.runtime.changelist.N
    public String objectParamName-31yXWZQ(int v) {
        return x.equals-impl0(v, 0) ? "groupAnchor" : super.objectParamName-31yXWZQ(v);
    }
}

