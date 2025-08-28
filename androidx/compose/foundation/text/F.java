package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.selection.k;

public final class f implements k {
    public final TextFieldSelectionState b;

    public f(TextFieldSelectionState textFieldSelectionState0) {
        super();
        this.b = textFieldSelectionState0;
    }

    @Override  // androidx.compose.foundation.text.selection.k
    public final long provide-F1C5BW0() {
        return this.b.getSelectionHandleState$foundation_release(true, true).getPosition-F1C5BW0();
    }
}

