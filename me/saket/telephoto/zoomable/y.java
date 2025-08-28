package me.saket.telephoto.zoomable;

import androidx.compose.runtime.o;
import androidx.compose.runtime.s;

public abstract class y {
    public static final x rememberZoomableImageState(ZoomableState zoomableState0, o o0, int v, int v1) {
        ((s)o0).startReplaceableGroup(-447278043);
        if((v1 & 1) != 0) {
            zoomableState0 = ZoomableStateKt.rememberZoomableState(null, false, ((s)o0), 0, 3);
        }
        ((s)o0).startReplaceableGroup(0x44FAF204);
        boolean z = ((s)o0).changed(zoomableState0);
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = new x(zoomableState0);
            ((s)o0).updateRememberedValue(object0);
        }
        ((s)o0).endReplaceableGroup();
        ((s)o0).endReplaceableGroup();
        return (x)object0;
    }
}

