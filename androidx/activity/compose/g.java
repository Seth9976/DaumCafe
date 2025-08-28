package androidx.activity.compose;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.activity.result.n;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.Z0;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

public final class g {
    public static final int $stable;
    public static final g INSTANCE;
    public static final Z0 a;

    static {
        g.INSTANCE = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
        g.a = CompositionLocalKt.compositionLocalOf$default(null, LocalActivityResultRegistryOwner.LocalComposition.1.INSTANCE, 1, null);
    }

    public final n getCurrent(o o0, int v) {
        ((s)o0).startReplaceableGroup(1418020823);
        n n0 = (n)((s)o0).consume(g.a);
        if(n0 == null) {
            Context context0;
            for(context0 = (Context)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalContext()); true; context0 = ((ContextWrapper)context0).getBaseContext()) {
                if(!(context0 instanceof ContextWrapper)) {
                    context0 = null;
                    break;
                }
                if(context0 instanceof n) {
                    break;
                }
            }
            n0 = (n)context0;
        }
        ((s)o0).endReplaceableGroup();
        return n0;
    }

    public final a1 provides(n n0) {
        return g.a.provides(n0);
    }
}

