package me.saket.telephoto.zoomable.internal;

import O.i;
import me.saket.telephoto.zoomable.b;
import me.saket.telephoto.zoomable.f;

public abstract class l {
    public static final ZoomableSavedState ZoomableSavedState(f f0) {
        Float float0 = null;
        Float float1 = f0 == null ? null : i.getX-impl(f0.getOffset-F1C5BW0());
        Float float2 = f0 == null ? null : i.getY-impl(f0.getOffset-F1C5BW0());
        if(f0 != null) {
            b b0 = f0.getZoom();
            if(b0 != null) {
                float0 = b0.getUserZoom();
            }
        }
        return new ZoomableSavedState(float1, float2, float0);
    }
}

