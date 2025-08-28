package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.node.k1;
import androidx.compose.ui.v;

public final class v0 extends v implements k1 {
    public c0 o;
    public final String p;

    public v0(c0 c00) {
        super();
        this.o = c00;
        this.p = "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode";
    }

    public final c0 getPrefetchState() {
        return this.o;
    }

    @Override  // androidx.compose.ui.node.k1
    public Object getTraverseKey() {
        return this.getTraverseKey();
    }

    public String getTraverseKey() {
        return this.p;
    }

    public final void setPrefetchState(c0 c00) {
        this.o = c00;
    }
}

