package androidx.compose.runtime.changelist;

import androidx.compose.runtime.C1;
import androidx.compose.runtime.F0;
import androidx.compose.runtime.f;
import androidx.compose.runtime.internal.d;
import androidx.compose.runtime.o1;

public final class g extends N {
    public static final int $stable;
    public static final g INSTANCE;

    static {
        g.INSTANCE = new g(0, 2, 1, null);  // 初始化器: Landroidx/compose/runtime/changelist/N;-><init>(IIILkotlin/jvm/internal/s;)V
    }

    @Override  // androidx.compose.runtime.changelist.N
    public void execute(O o0, f f0, C1 c10, o1 o10) {
        d d0 = (d)((T)o0).getObject-31yXWZQ(1);
        int v = d0 == null ? 0 : d0.getElement();
        a a0 = (a)((T)o0).getObject-31yXWZQ(0);
        if(v > 0) {
            f0 = new F0(f0, v);
        }
        a0.executeAndFlushAllPendingChanges(f0, c10, o10);
    }

    public final int getChanges-HpuvwBQ() {
        return 0;
    }

    public final int getEffectiveNodeIndex-HpuvwBQ() {
        return 1;
    }

    @Override  // androidx.compose.runtime.changelist.N
    public String objectParamName-31yXWZQ(int v) {
        if(x.equals-impl0(v, 0)) {
            return "changes";
        }
        return x.equals-impl0(v, 1) ? "effectiveNodeIndex" : super.objectParamName-31yXWZQ(v);
    }
}

