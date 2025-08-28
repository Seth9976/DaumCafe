package androidx.compose.foundation.text.selection;

import androidx.collection.C;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.Z0;

public abstract class K {
    public static final Z0 a;

    static {
        K.a = CompositionLocalKt.compositionLocalOf$default(null, SelectionRegistrarKt.LocalSelectionRegistrar.1.INSTANCE, 1, null);
    }

    public static final Z0 getLocalSelectionRegistrar() {
        return K.a;
    }

    public static final boolean hasSelection(I i0, long v) {
        if(i0 != null) {
            C c0 = ((SelectionRegistrarImpl)i0).getSubselections();
            return c0 == null ? false : c0.containsKey(v);
        }
        return false;
    }
}

