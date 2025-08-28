package androidx.compose.runtime.changelist;

import androidx.compose.runtime.C1;
import androidx.compose.runtime.d;
import androidx.compose.runtime.o1;
import androidx.compose.runtime.q1;
import androidx.compose.runtime.x;

public final class f extends N {
    public static final int $stable;
    public static final f INSTANCE;

    static {
        f.INSTANCE = new f(0, 2, 1, null);  // 初始化器: Landroidx/compose/runtime/changelist/N;-><init>(IIILkotlin/jvm/internal/s;)V
    }

    @Override  // androidx.compose.runtime.changelist.N
    public void execute(O o0, androidx.compose.runtime.f f0, C1 c10, o1 o10) {
        d d0 = (d)((T)o0).getObject-31yXWZQ(0);
        Object object0 = ((T)o0).getObject-31yXWZQ(1);
        if(object0 instanceof q1) {
            ((x)o10).remembering(((q1)object0).getWrapped());
        }
        c10.appendSlot(d0, object0);
    }

    public final int getAnchor-HpuvwBQ() {
        return 0;
    }

    public final int getValue-HpuvwBQ() {
        return 1;
    }

    @Override  // androidx.compose.runtime.changelist.N
    public String objectParamName-31yXWZQ(int v) {
        if(androidx.compose.runtime.changelist.x.equals-impl0(v, 0)) {
            return "anchor";
        }
        return androidx.compose.runtime.changelist.x.equals-impl0(v, 1) ? "value" : super.objectParamName-31yXWZQ(v);
    }
}

