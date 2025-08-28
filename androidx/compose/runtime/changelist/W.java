package androidx.compose.runtime.changelist;

import androidx.compose.runtime.C1;
import androidx.compose.runtime.f;
import androidx.compose.runtime.o1;

public final class w extends N {
    public static final int $stable;
    public static final w INSTANCE;

    static {
        w.INSTANCE = new w(3, 0, 2, null);  // 初始化器: Landroidx/compose/runtime/changelist/N;-><init>(IIILkotlin/jvm/internal/s;)V
    }

    @Override  // androidx.compose.runtime.changelist.N
    public void execute(O o0, f f0, C1 c10, o1 o10) {
        f0.move(((T)o0).getInt-w8GmfQM(0), ((T)o0).getInt-w8GmfQM(1), ((T)o0).getInt-w8GmfQM(2));
    }

    public final int getCount-jn0FJLE() {
        return 2;
    }

    public final int getFrom-jn0FJLE() {
        return 0;
    }

    public final int getTo-jn0FJLE() {
        return 1;
    }

    @Override  // androidx.compose.runtime.changelist.N
    public String intParamName-w8GmfQM(int v) {
        if(u.equals-impl0(v, 0)) {
            return "from";
        }
        if(u.equals-impl0(v, 1)) {
            return "to";
        }
        return u.equals-impl0(v, 2) ? "count" : super.intParamName-w8GmfQM(v);
    }
}

