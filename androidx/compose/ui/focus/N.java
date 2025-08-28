package androidx.compose.ui.focus;

import androidx.compose.ui.w;
import kotlin.f;

public abstract class n {
    @f
    public static final w focusModifier(w w0) {
        return n.focusTarget(w0);
    }

    public static final w focusTarget(w w0) {
        return w0.then(FocusTargetNode.FocusTargetElement.INSTANCE);
    }
}

