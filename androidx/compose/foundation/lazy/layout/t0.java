package androidx.compose.foundation.lazy.layout;

import android.os.Build;
import android.view.View;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Locale;
import kotlin.jvm.internal.A;

public abstract class t0 {
    public static final s0 a;

    static {
        String s = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        A.checkNotNullExpressionValue(s, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        t0.a = A.areEqual(s, "robolectric") ? new s0() : null;  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final r0 rememberDefaultPrefetchScheduler(o o0, int v) {
        r0 r00 = t0.a;
        if(r00 != null) {
            ((s)o0).startReplaceGroup(0x485A89AF);
            ((s)o0).endReplaceGroup();
            return r00;
        }
        ((s)o0).startReplaceGroup(0x485B21A8);
        View view0 = (View)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalView());
        boolean z = ((s)o0).changed(view0);
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = new c(view0);
            ((s)o0).updateRememberedValue(object0);
        }
        ((s)o0).endReplaceGroup();
        return (c)object0;
    }
}

