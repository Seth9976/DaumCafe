package androidx.compose.ui.node;

import W.a;
import android.view.View;
import androidx.compose.ui.v;
import kotlin.jvm.internal.A;

public abstract class l {
    public static final View requireView(j j0) {
        if(!((v)j0).getNode().isAttached()) {
            a.throwIllegalStateException("Cannot get View because the Modifier node is not currently attached.");
        }
        X0 x00 = a0.requireOwner(k.requireLayoutNode(((v)j0)));
        A.checkNotNull(x00, "null cannot be cast to non-null type android.view.View");
        return (View)x00;
    }
}

