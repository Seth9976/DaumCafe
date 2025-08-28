package androidx.compose.runtime.changelist;

import androidx.compose.runtime.C1;
import androidx.compose.runtime.f;
import androidx.compose.runtime.o1;
import kotlin.jvm.internal.A;

public final class o extends N {
    public static final int $stable;
    public static final o INSTANCE;

    static {
        o.INSTANCE = new o(0, 0, 3, null);  // 初始化器: Landroidx/compose/runtime/changelist/N;-><init>(IIILkotlin/jvm/internal/s;)V
    }

    @Override  // androidx.compose.runtime.changelist.N
    public void execute(O o0, f f0, C1 c10, o1 o10) {
        A.checkNotNull(f0, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
        Q.access$positionToParentOf(c10, f0, 0);
        c10.endGroup();
    }
}

