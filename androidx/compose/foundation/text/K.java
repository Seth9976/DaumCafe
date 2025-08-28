package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.runtime.Y;

public final class k implements Y {
    public final TextFieldSelectionManager a;

    public k(TextFieldSelectionManager textFieldSelectionManager0) {
        this.a = textFieldSelectionManager0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.hideSelectionToolbar$foundation_release();
    }
}

