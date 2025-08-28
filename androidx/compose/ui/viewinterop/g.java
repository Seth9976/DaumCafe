package androidx.compose.ui.viewinterop;

import androidx.compose.ui.focus.FocusProperties;
import androidx.compose.ui.focus.u;
import androidx.compose.ui.v;

public final class g extends v implements u {
    public g() {
        super();
    }

    @Override  // androidx.compose.ui.focus.u
    public void applyFocusProperties(FocusProperties focusProperties0) {
        focusProperties0.setCanFocus(this.getNode().isAttached() && f.access$getView(this).hasFocusable());
    }
}

