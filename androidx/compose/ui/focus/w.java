package androidx.compose.ui.focus;

import androidx.compose.ui.v;

public final class w extends v implements u {
    public x o;

    public w(x x0) {
        super();
        this.o = x0;
    }

    @Override  // androidx.compose.ui.focus.u
    public void applyFocusProperties(FocusProperties focusProperties0) {
        this.o.apply(focusProperties0);
    }

    public final x getFocusPropertiesScope() {
        return this.o;
    }

    public final void setFocusPropertiesScope(x x0) {
        this.o = x0;
    }
}

