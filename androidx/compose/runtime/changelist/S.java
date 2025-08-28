package androidx.compose.runtime.changelist;

import androidx.compose.runtime.C1;
import androidx.compose.runtime.d;
import androidx.compose.runtime.f;
import androidx.compose.runtime.o1;
import androidx.compose.runtime.x1;

public final class s extends N {
    public static final int $stable;
    public static final s INSTANCE;

    static {
        s.INSTANCE = new s(0, 2, 1, null);  // 初始化器: Landroidx/compose/runtime/changelist/N;-><init>(IIILkotlin/jvm/internal/s;)V
    }

    @Override  // androidx.compose.runtime.changelist.N
    public void execute(O o0, f f0, C1 c10, o1 o10) {
        x1 x10 = (x1)((T)o0).getObject-31yXWZQ(1);
        d d0 = (d)((T)o0).getObject-31yXWZQ(0);
        c10.beginInsert();
        c10.moveFrom(x10, d0.toIndexFor(x10), false);
        c10.endInsert();
    }

    public final int getAnchor-HpuvwBQ() {
        return 0;
    }

    public final int getFromSlotTable-HpuvwBQ() {
        return 1;
    }

    @Override  // androidx.compose.runtime.changelist.N
    public String objectParamName-31yXWZQ(int v) {
        if(x.equals-impl0(v, 0)) {
            return "anchor";
        }
        return x.equals-impl0(v, 1) ? "from" : super.objectParamName-31yXWZQ(v);
    }
}

