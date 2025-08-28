package androidx.compose.material3;

import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.i;

public final class h {
    public static final h a;
    public static final i b;

    static {
        h.a = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
        h.b = ListSaverKt.listSaver(BottomAppBarState.Companion.Saver.1.INSTANCE, BottomAppBarState.Companion.Saver.2.INSTANCE);
    }

    public final i getSaver() {
        return h.b;
    }
}

