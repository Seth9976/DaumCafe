package androidx.compose.ui.node;

import W.a;
import androidx.compose.runtime.B;
import androidx.compose.runtime.internal.g;
import androidx.compose.ui.v;

public abstract class i {
    public static final Object currentValueOf(h h0, B b0) {
        if(!((v)h0).getNode().isAttached()) {
            a.throwIllegalStateException("Cannot read CompositionLocal because the Modifier node is not currently attached.");
        }
        return ((g)k.requireLayoutNode(h0).getCompositionLocalMap()).get(b0);
    }
}

