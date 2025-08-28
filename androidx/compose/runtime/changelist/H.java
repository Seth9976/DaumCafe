package androidx.compose.runtime.changelist;

import androidx.compose.runtime.C1;
import androidx.compose.runtime.f;
import androidx.compose.runtime.internal.d;
import androidx.compose.runtime.o1;
import java.util.List;
import kotlin.jvm.internal.A;

public final class h extends N {
    public static final int $stable;
    public static final h INSTANCE;

    static {
        h.INSTANCE = new h(0, 2, 1, null);  // 初始化器: Landroidx/compose/runtime/changelist/N;-><init>(IIILkotlin/jvm/internal/s;)V
    }

    @Override  // androidx.compose.runtime.changelist.N
    public void execute(O o0, f f0, C1 c10, o1 o10) {
        int v1 = ((d)((T)o0).getObject-31yXWZQ(0)).getElement();
        List list0 = (List)((T)o0).getObject-31yXWZQ(1);
        int v2 = list0.size();
        for(int v = 0; v < v2; ++v) {
            Object object0 = list0.get(v);
            A.checkNotNull(f0, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            int v3 = v1 + v;
            f0.insertBottomUp(v3, object0);
            f0.insertTopDown(v3, object0);
        }
    }

    public final int getEffectiveNodeIndex-HpuvwBQ() {
        return 0;
    }

    public final int getNodes-HpuvwBQ() {
        return 1;
    }

    @Override  // androidx.compose.runtime.changelist.N
    public String objectParamName-31yXWZQ(int v) {
        if(x.equals-impl0(v, 0)) {
            return "effectiveNodeIndex";
        }
        return x.equals-impl0(v, 1) ? "nodes" : super.objectParamName-31yXWZQ(v);
    }
}

