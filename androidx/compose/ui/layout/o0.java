package androidx.compose.ui.layout;

import U7.l;
import androidx.compose.ui.node.X0;
import androidx.compose.ui.node.j0;
import g0.d;

public abstract class O0 {
    public static final l a;
    public static final long b;

    static {
        O0.a = PlaceableKt.DefaultLayerBlock.1.INSTANCE;
        O0.b = d.Constraints$default(0, 0, 0, 0, 15, null);
    }

    public static final M0 PlacementScope(X0 x00) {
        return new H0(x00);
    }

    public static final M0 PlacementScope(j0 j00) {
        return new h0(j00);
    }

    public static final long access$getDefaultConstraints$p() {
        return O0.b;
    }

    public static final l access$getDefaultLayerBlock$p() {
        return O0.a;
    }
}

