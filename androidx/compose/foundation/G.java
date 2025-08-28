package androidx.compose.foundation;

import android.content.Context;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

public abstract class g {
    public static final l0 rememberOverscrollEffect(o o0, int v) {
        Context context0 = (Context)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalContext());
        j0 j00 = (j0)((s)o0).consume(k0.getLocalOverscrollConfiguration());
        if(j00 != null) {
            ((s)o0).startReplaceGroup(1586021609);
            boolean z = ((s)o0).changed(context0);
            boolean z1 = ((s)o0).changed(j00);
            Object object0 = ((s)o0).rememberedValue();
            if((z | z1) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new AndroidEdgeEffectOverscrollEffect(context0, j00);
                ((s)o0).updateRememberedValue(object0);
            }
            ((s)o0).endReplaceGroup();
            return (AndroidEdgeEffectOverscrollEffect)object0;
        }
        ((s)o0).startReplaceGroup(1586120933);
        ((s)o0).endReplaceGroup();
        return i0.INSTANCE;
    }
}

