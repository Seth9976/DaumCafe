package androidx.compose.runtime.changelist;

import U7.l;
import androidx.compose.runtime.C1;
import androidx.compose.runtime.f;
import androidx.compose.runtime.o1;
import androidx.compose.runtime.u;

public final class m extends N {
    public static final int $stable;
    public static final m INSTANCE;

    static {
        m.INSTANCE = new m(0, 2, 1, null);  // 初始化器: Landroidx/compose/runtime/changelist/N;-><init>(IIILkotlin/jvm/internal/s;)V
    }

    @Override  // androidx.compose.runtime.changelist.N
    public void execute(O o0, f f0, C1 c10, o1 o10) {
        ((l)((T)o0).getObject-31yXWZQ(0)).invoke(((u)((T)o0).getObject-31yXWZQ(1)));
    }

    public final int getAction-HpuvwBQ() {
        return 0;
    }

    public final int getComposition-HpuvwBQ() {
        return 1;
    }

    @Override  // androidx.compose.runtime.changelist.N
    public String objectParamName-31yXWZQ(int v) {
        if(x.equals-impl0(v, 0)) {
            return "anchor";
        }
        return x.equals-impl0(v, 1) ? "composition" : super.objectParamName-31yXWZQ(v);
    }
}

