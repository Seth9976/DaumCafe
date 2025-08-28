package androidx.compose.runtime.changelist;

import androidx.compose.runtime.C1;
import androidx.compose.runtime.f;
import androidx.compose.runtime.o1;
import androidx.compose.runtime.t;

public final class j extends N {
    public static final int $stable;
    public static final j INSTANCE;

    static {
        j.INSTANCE = new j(0, 0, 3, null);  // 初始化器: Landroidx/compose/runtime/changelist/N;-><init>(IIILkotlin/jvm/internal/s;)V
    }

    @Override  // androidx.compose.runtime.changelist.N
    public void execute(O o0, f f0, C1 c10, o1 o10) {
        t.deactivateCurrentGroup(c10, o10);
    }
}

