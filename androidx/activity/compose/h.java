package androidx.activity.compose;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.activity.C;
import androidx.activity.ViewTreeFullyDrawnReporterOwner;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.Z0;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

public final class h {
    public static final int $stable;
    public static final h INSTANCE;
    public static final Z0 a;

    static {
        h.INSTANCE = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
        h.a = CompositionLocalKt.compositionLocalOf$default(null, LocalFullyDrawnReporterOwner.LocalFullyDrawnReporterOwner.1.INSTANCE, 1, null);
    }

    public final C getCurrent(o o0, int v) {
        ((s)o0).startReplaceableGroup(0x20329958);
        C c0 = (C)((s)o0).consume(h.a);
        ((s)o0).startReplaceableGroup(0x5FC124C8);
        if(c0 == null) {
            c0 = ViewTreeFullyDrawnReporterOwner.get(((View)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalView())));
        }
        ((s)o0).endReplaceableGroup();
        if(c0 == null) {
            Context context0;
            for(context0 = (Context)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalContext()); true; context0 = ((ContextWrapper)context0).getBaseContext()) {
                if(!(context0 instanceof ContextWrapper)) {
                    context0 = null;
                    break;
                }
                if(context0 instanceof C) {
                    break;
                }
            }
            c0 = (C)context0;
        }
        ((s)o0).endReplaceableGroup();
        return c0;
    }

    public final a1 provides(C c0) {
        return h.a.provides(c0);
    }
}

