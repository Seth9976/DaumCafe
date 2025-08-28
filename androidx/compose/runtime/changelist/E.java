package androidx.compose.runtime.changelist;

import androidx.compose.runtime.C1;
import androidx.compose.runtime.f;
import androidx.compose.runtime.o1;

public final class e extends N {
    public static final int $stable;
    public static final e INSTANCE;

    static {
        e.INSTANCE = new e(1, 0, 2, null);  // 初始化器: Landroidx/compose/runtime/changelist/N;-><init>(IIILkotlin/jvm/internal/s;)V
    }

    @Override  // androidx.compose.runtime.changelist.N
    public void execute(O o0, f f0, C1 c10, o1 o10) {
        c10.advanceBy(((T)o0).getInt-w8GmfQM(0));
    }

    public final int getDistance-jn0FJLE() {
        return 0;
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.runtime.changelist.N
    public String intParamName-w8GmfQM(int v) {
        return u.equals-impl0(v, 0) ? "distance" : super.intParamName-w8GmfQM(v);
    }
}

