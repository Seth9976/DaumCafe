package me.saket.telephoto.subsamplingimage;

import androidx.compose.runtime.Y;
import me.saket.telephoto.zoomable.ZoomableState;

public final class p implements Y {
    public final ZoomableState a;

    public p(ZoomableState zoomableState0) {
        this.a = zoomableState0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.setAutoApplyTransformations(true);
    }
}

