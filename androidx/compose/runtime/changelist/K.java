package androidx.compose.runtime.changelist;

import androidx.compose.runtime.C1;
import androidx.compose.runtime.f;
import androidx.compose.runtime.internal.d;
import androidx.compose.runtime.o1;
import kotlin.jvm.internal.A;

public final class k extends N {
    public static final int $stable;
    public static final k INSTANCE;

    static {
        k.INSTANCE = new k(0, 2, 1, null);  // 初始化器: Landroidx/compose/runtime/changelist/N;-><init>(IIILkotlin/jvm/internal/s;)V
    }

    @Override  // androidx.compose.runtime.changelist.N
    public void execute(O o0, f f0, C1 c10, o1 o10) {
        d d0 = (d)((T)o0).getObject-31yXWZQ(0);
        androidx.compose.runtime.d d1 = (androidx.compose.runtime.d)((T)o0).getObject-31yXWZQ(1);
        A.checkNotNull(f0, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
        d0.setElement(Q.access$positionToInsert(c10, d1, f0));
    }

    public final int getAnchor-HpuvwBQ() {
        return 1;
    }

    public final int getEffectiveNodeIndexOut-HpuvwBQ() {
        return 0;
    }

    @Override  // androidx.compose.runtime.changelist.N
    public String objectParamName-31yXWZQ(int v) {
        if(x.equals-impl0(v, 0)) {
            return "effectiveNodeIndexOut";
        }
        return x.equals-impl0(v, 1) ? "anchor" : super.objectParamName-31yXWZQ(v);
    }
}

