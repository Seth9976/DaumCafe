package androidx.compose.runtime.changelist;

import androidx.compose.runtime.C1;
import androidx.compose.runtime.d;
import androidx.compose.runtime.f;
import androidx.compose.runtime.o1;

public final class p extends N {
    public static final int $stable;
    public static final p INSTANCE;

    static {
        p.INSTANCE = new p(0, 1, 1, null);  // 初始化器: Landroidx/compose/runtime/changelist/N;-><init>(IIILkotlin/jvm/internal/s;)V
    }

    @Override  // androidx.compose.runtime.changelist.N
    public void execute(O o0, f f0, C1 c10, o1 o10) {
        c10.ensureStarted(((d)((T)o0).getObject-31yXWZQ(0)));
    }

    public final int getAnchor-HpuvwBQ() {
        return 0;
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.runtime.changelist.N
    public String objectParamName-31yXWZQ(int v) {
        return x.equals-impl0(v, 0) ? "anchor" : super.objectParamName-31yXWZQ(v);
    }
}

