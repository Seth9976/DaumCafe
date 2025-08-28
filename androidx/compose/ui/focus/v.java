package androidx.compose.ui.focus;

import androidx.compose.ui.node.k;
import androidx.compose.ui.platform.AndroidComposeView;

public abstract class v {
    public static final void invalidateFocusProperties(u u0) {
        ((FocusOwnerImpl)((AndroidComposeView)k.requireOwner(u0)).getFocusOwner()).scheduleInvalidation(u0);
    }
}

