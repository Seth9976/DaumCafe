package androidx.compose.foundation.relocation;

import android.view.View;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.O;
import androidx.compose.ui.node.j;
import androidx.compose.ui.node.l;
import kotlin.L;
import kotlin.coroutines.d;

public final class i implements a {
    public final j b;

    public i(j j0) {
        super();
        this.b = j0;
    }

    @Override  // androidx.compose.foundation.relocation.a
    public final Object bringChildIntoView(N n0, U7.a a0, d d0) {
        View view0 = l.requireView(this.b);
        long v = O.positionInRoot(n0);
        O.l l0 = (O.l)a0.invoke();
        O.l l1 = l0 == null ? null : l0.translate-k-4lQ0M(v);
        if(l1 != null) {
            view0.requestRectangleOnScreen(androidx.compose.foundation.relocation.j.access$toRect(l1), false);
        }
        return L.INSTANCE;
    }
}

