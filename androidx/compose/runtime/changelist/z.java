package androidx.compose.runtime.changelist;

import androidx.compose.runtime.C1;
import androidx.compose.runtime.f;
import androidx.compose.runtime.o1;
import androidx.compose.runtime.v;
import androidx.compose.runtime.x0;

public final class z extends N {
    public static final int $stable;
    public static final z INSTANCE;

    static {
        z.INSTANCE = new z(0, 3, 1, null);  // 初始化器: Landroidx/compose/runtime/changelist/N;-><init>(IIILkotlin/jvm/internal/s;)V
    }

    @Override  // androidx.compose.runtime.changelist.N
    public void execute(O o0, f f0, C1 c10, o1 o10) {
        Q.access$releaseMovableGroupAtCurrent(((androidx.compose.runtime.N)((T)o0).getObject-31yXWZQ(0)), ((v)((T)o0).getObject-31yXWZQ(1)), ((x0)((T)o0).getObject-31yXWZQ(2)), c10);
    }

    public final int getComposition-HpuvwBQ() {
        return 0;
    }

    public final int getParentCompositionContext-HpuvwBQ() {
        return 1;
    }

    public final int getReference-HpuvwBQ() {
        return 2;
    }

    @Override  // androidx.compose.runtime.changelist.N
    public String objectParamName-31yXWZQ(int v) {
        if(x.equals-impl0(v, 0)) {
            return "composition";
        }
        if(x.equals-impl0(v, 1)) {
            return "parentCompositionContext";
        }
        return x.equals-impl0(v, 2) ? "reference" : super.objectParamName-31yXWZQ(v);
    }
}

