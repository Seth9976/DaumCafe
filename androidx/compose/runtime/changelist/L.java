package androidx.compose.runtime.changelist;

import androidx.compose.runtime.C1;
import androidx.compose.runtime.f;
import androidx.compose.runtime.o1;
import kotlin.jvm.internal.A;

public final class l extends N {
    public static final int $stable;
    public static final l INSTANCE;

    static {
        l.INSTANCE = new l(0, 1, 1, null);  // 初始化器: Landroidx/compose/runtime/changelist/N;-><init>(IIILkotlin/jvm/internal/s;)V
    }

    @Override  // androidx.compose.runtime.changelist.N
    public void execute(O o0, f f0, C1 c10, o1 o10) {
        A.checkNotNull(f0, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
        Object[] arr_object = (Object[])((T)o0).getObject-31yXWZQ(0);
        for(int v = 0; v < arr_object.length; ++v) {
            f0.down(arr_object[v]);
        }
    }

    public final int getNodes-HpuvwBQ() {
        return 0;
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.runtime.changelist.N
    public String objectParamName-31yXWZQ(int v) {
        return x.equals-impl0(v, 0) ? "nodes" : super.objectParamName-31yXWZQ(v);
    }
}

