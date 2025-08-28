package androidx.compose.foundation.gestures;

import O.i;
import androidx.compose.ui.input.pointer.m;
import androidx.compose.ui.input.pointer.y;
import g0.e;
import java.util.List;

public final class c implements I {
    public static final c INSTANCE;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.foundation.gestures.I
    public long calculateMouseWheelScroll-8xgXZGE(e e0, m m0, long v) {
        List list0 = m0.getChanges();
        i i0 = i.box-impl(i.Companion.getZero-F1C5BW0());
        int v1 = list0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            i0 = i.box-impl(i.plus-MK-Hz9U(i0.unbox-impl(), ((y)list0.get(v2)).getScrollDelta-F1C5BW0()));
        }
        return i.times-tuRUvjQ(i0.unbox-impl(), -e0.toPx-0680j_4(64.0f));
    }
}

