package androidx.compose.runtime.changelist;

import androidx.compose.runtime.C1;
import androidx.compose.runtime.d;
import androidx.compose.runtime.f;
import androidx.compose.runtime.o1;
import androidx.compose.runtime.x1;

public final class t extends N {
    public static final int $stable;
    public static final t INSTANCE;

    static {
        t.INSTANCE = new t(0, 3, 1, null);  // 初始化器: Landroidx/compose/runtime/changelist/N;-><init>(IIILkotlin/jvm/internal/s;)V
    }

    @Override  // androidx.compose.runtime.changelist.N
    public void execute(O o0, f f0, C1 c10, o1 o10) {
        x1 x10 = (x1)((T)o0).getObject-31yXWZQ(1);
        d d0 = (d)((T)o0).getObject-31yXWZQ(0);
        androidx.compose.runtime.changelist.d d1 = (androidx.compose.runtime.changelist.d)((T)o0).getObject-31yXWZQ(2);
        C1 c11 = x10.openWriter();
        try {
            d1.executeAndFlushAllPendingFixups(f0, c11, o10);
        }
        catch(Throwable throwable0) {
            c11.close(false);
            throw throwable0;
        }
        c11.close(true);
        c10.beginInsert();
        c10.moveFrom(x10, d0.toIndexFor(x10), false);
        c10.endInsert();
    }

    public final int getAnchor-HpuvwBQ() {
        return 0;
    }

    public final int getFixups-HpuvwBQ() {
        return 2;
    }

    public final int getFromSlotTable-HpuvwBQ() {
        return 1;
    }

    @Override  // androidx.compose.runtime.changelist.N
    public String objectParamName-31yXWZQ(int v) {
        if(x.equals-impl0(v, 0)) {
            return "anchor";
        }
        if(x.equals-impl0(v, 1)) {
            return "from";
        }
        return x.equals-impl0(v, 2) ? "fixups" : super.objectParamName-31yXWZQ(v);
    }
}

