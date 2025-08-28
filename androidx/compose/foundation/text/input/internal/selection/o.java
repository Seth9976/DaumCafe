package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.selection.y;

public final class o implements c {
    public final TextFieldSelectionState a;
    public final boolean b;

    public o(TextFieldSelectionState textFieldSelectionState0, boolean z) {
        super();
        this.a = textFieldSelectionState0;
        this.b = z;
    }

    @Override  // androidx.compose.foundation.text.input.internal.selection.c
    public final void onEvent-k-4lQ0M(long v) {
        TextFieldSelectionState.access$markStartContentVisibleOffset(this.a);
        this.a.updateHandleDragging-Uv8p0NA((this.b ? Handle.SelectionStart : Handle.SelectionEnd), y.getAdjustedCoordinates-k-4lQ0M(this.a.c(this.b)));
    }
}

