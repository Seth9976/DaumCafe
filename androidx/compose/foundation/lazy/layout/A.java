package androidx.compose.foundation.lazy.layout;

import android.view.Display;
import android.view.View;
import kotlin.jvm.internal.s;

public final class a {
    public a(s s0) {
        super();
    }

    public static final void access$calculateFrameIntervalIfNeeded(a a0, View view0) {
        float f;
        a0.getClass();
        if(c.access$getFrameIntervalNs$cp() == 0L) {
            Display display0 = view0.getDisplay();
            if(view0.isInEditMode() || display0 == null) {
                f = 60.0f;
            }
            else {
                f = display0.getRefreshRate();
                if(f < 30.0f) {
                    f = 60.0f;
                }
            }
            c.access$setFrameIntervalNs$cp(((long)(1000000000.0f / f)));
        }
    }
}

