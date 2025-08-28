package me.saket.telephoto.zoomable.internal;

import android.view.View;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

public abstract class g {
    public static final e rememberHapticFeedbackPerformer(o o0, int v) {
        ((s)o0).startReplaceableGroup(440177427);
        View view0 = (View)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalView());
        ((s)o0).startReplaceableGroup(0x44FAF204);
        boolean z = ((s)o0).changed(view0);
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = new f(view0);
            ((s)o0).updateRememberedValue(object0);
        }
        ((s)o0).endReplaceableGroup();
        ((s)o0).endReplaceableGroup();
        return (f)object0;
    }
}

