package androidx.lifecycle.viewmodel.compose;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.Z0;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.lifecycle.P0;
import kotlin.jvm.internal.A;

public final class a {
    public static final int $stable;
    public static final a INSTANCE;
    public static final Z0 a;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        a.a = CompositionLocalKt.compositionLocalOf$default(null, LocalViewModelStoreOwner.LocalViewModelStoreOwner.1.INSTANCE, 1, null);
    }

    public final P0 getCurrent(o o0, int v) {
        ((s)o0).startReplaceableGroup(0xDD2E61C8);
        P0 p00 = (P0)((s)o0).consume(a.a);
        if(p00 == null) {
            p00 = b.findViewTreeViewModelStoreOwner(((s)o0), 0);
        }
        ((s)o0).endReplaceableGroup();
        return p00;
    }

    public final a1 provides(P0 p00) {
        A.checkNotNullParameter(p00, "viewModelStoreOwner");
        return a.a.provides(p00);
    }
}

