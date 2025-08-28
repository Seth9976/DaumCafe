package androidx.compose.ui.graphics;

import android.view.ViewGroup;
import kotlin.jvm.internal.A;

public abstract class k {
    public static final u0 GraphicsContext(ViewGroup viewGroup0) {
        return new j(viewGroup0);
    }

    public static final boolean isLayerManagerInitialized(u0 u00) {
        A.checkNotNull(u00, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidGraphicsContext");
        return ((j)u00).isLayerManagerInitialized();
    }

    public static final boolean isLayerPersistenceEnabled() {
        return false;
    }
}

