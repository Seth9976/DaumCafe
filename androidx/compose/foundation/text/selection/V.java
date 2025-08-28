package androidx.compose.foundation.text.selection;

import androidx.compose.runtime.Y;

public final class v implements Y {
    public final SelectionManager a;

    public v(SelectionManager selectionManager0) {
        this.a = selectionManager0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.onRelease();
        this.a.setHasFocus(false);
    }
}

