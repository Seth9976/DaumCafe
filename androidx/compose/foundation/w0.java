package androidx.compose.foundation;

import androidx.compose.foundation.gestures.E;
import androidx.compose.foundation.gestures.M;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.Q;
import androidx.compose.foundation.gestures.S;
import androidx.compose.foundation.gestures.g;
import androidx.compose.foundation.interaction.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;

public abstract class w0 {
    public static final w scrollingContainer(w w0, S s0, Orientation orientation0, boolean z, boolean z1, E e0, o o0, g g0, androidx.compose.runtime.o o1, int v, int v1) {
        l0 l00 = M.INSTANCE.overscrollEffect(o1, 6);
        w w1 = m0.overscroll(y.clipScrollableContainer(w0, orientation0), l00);
        LayoutDirection layoutDirection0 = (LayoutDirection)((s)o1).consume(CompositionLocalsKt.getLocalLayoutDirection());
        return Q.scrollable(w1, s0, orientation0, l00, z, M.INSTANCE.reverseDirection(layoutDirection0, orientation0, z1), e0, o0, ((v1 & 0x40) == 0 ? g0 : null));
    }
}

