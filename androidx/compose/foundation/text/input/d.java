package androidx.compose.foundation.text.input;

import androidx.compose.foundation.text.D;
import androidx.compose.ui.semantics.w;

public interface d {
    public static final c Companion;

    static {
        d.Companion = c.a;
    }

    default void applySemantics(w w0) {
    }

    default D getKeyboardOptions() {
        return null;
    }

    void transformInput(k arg1);
}

