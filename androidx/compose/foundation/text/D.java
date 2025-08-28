package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.runtime.Y;

public final class d implements Y {
    public final TextFieldSelectionState a;

    public d(TextFieldSelectionState textFieldSelectionState0) {
        this.a = textFieldSelectionState0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.dispose();
    }
}

