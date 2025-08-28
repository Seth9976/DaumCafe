package androidx.activity.compose;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.activity.P;
import androidx.activity.ViewTreeOnBackPressedDispatcherOwner;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.Z0;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

public final class i {
    public static final int $stable;
    public static final i INSTANCE;
    public static final Z0 a;

    static {
        i.INSTANCE = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
        i.a = CompositionLocalKt.compositionLocalOf$default(null, LocalOnBackPressedDispatcherOwner.LocalOnBackPressedDispatcherOwner.1.INSTANCE, 1, null);
    }

    public final P getCurrent(o o0, int v) {
        ((s)o0).startReplaceableGroup(-2068013981);
        P p0 = (P)((s)o0).consume(i.a);
        ((s)o0).startReplaceableGroup(0x64249EFD);
        if(p0 == null) {
            p0 = ViewTreeOnBackPressedDispatcherOwner.get(((View)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalView())));
        }
        ((s)o0).endReplaceableGroup();
        if(p0 == null) {
            Context context0;
            for(context0 = (Context)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalContext()); true; context0 = ((ContextWrapper)context0).getBaseContext()) {
                if(!(context0 instanceof ContextWrapper)) {
                    context0 = null;
                    break;
                }
                if(context0 instanceof P) {
                    break;
                }
            }
            p0 = (P)context0;
        }
        ((s)o0).endReplaceableGroup();
        return p0;
    }

    public final a1 provides(P p0) {
        return i.a.provides(p0);
    }
}

