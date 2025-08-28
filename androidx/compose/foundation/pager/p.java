package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import g0.A;

public abstract class p {
    public static final int getMainAxisViewportSize(o o0) {
        return ((t)o0).getOrientation() == Orientation.Vertical ? A.getHeight-impl(((t)o0).getViewportSize-YbymL2g()) : A.getWidth-impl(((t)o0).getViewportSize-YbymL2g());
    }
}

