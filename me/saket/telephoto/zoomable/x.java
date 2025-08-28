package me.saket.telephoto.zoomable;

import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import kotlin.jvm.internal.A;
import me.saket.telephoto.subsamplingimage.SubSamplingImageState;

public final class x {
    public static final int $stable;
    public final ZoomableState a;
    public final D0 b;
    public final D0 c;
    public final D0 d;

    public x(ZoomableState zoomableState0) {
        A.checkNotNullParameter(zoomableState0, "zoomableState");
        super();
        this.a = zoomableState0;
        this.b = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.c = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.d = S1.mutableStateOf$default(null, null, 2, null);
    }

    public final SubSamplingImageState getSubSamplingState$core_release() {
        return (SubSamplingImageState)this.d.getValue();
    }

    public final ZoomableState getZoomableState() {
        return this.a;
    }

    public final boolean isImageDisplayed() {
        return ((Boolean)this.b.getValue()).booleanValue();
    }

    public final boolean isPlaceholderDisplayed() {
        return ((Boolean)this.c.getValue()).booleanValue();
    }

    public final void setImageDisplayed(boolean z) {
        this.b.setValue(Boolean.valueOf(z));
    }

    public final void setPlaceholderDisplayed(boolean z) {
        this.c.setValue(Boolean.valueOf(z));
    }

    public final void setSubSamplingState$core_release(SubSamplingImageState subSamplingImageState0) {
        this.d.setValue(subSamplingImageState0);
    }
}

