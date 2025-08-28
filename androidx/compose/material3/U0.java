package androidx.compose.material3;

import androidx.compose.runtime.a2;

public final class u0 implements a2 {
    public final DrawerState b;

    public u0(DrawerState drawerState0) {
        super();
        this.b = drawerState0;
    }

    public Float getValue() {
        return this.b.getAnchoredDraggableState$material3_release().getOffset();
    }

    @Override  // androidx.compose.runtime.a2
    public Object getValue() {
        return this.getValue();
    }
}

