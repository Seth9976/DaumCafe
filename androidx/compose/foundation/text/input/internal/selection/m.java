package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.text.input.l;
import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.i;

public final class m implements i {
    public final TextFieldSelectionState b;

    public m(TextFieldSelectionState textFieldSelectionState0) {
        super();
        this.b = textFieldSelectionState0;
    }

    public final Object emit(l l0, d d0) {
        TextFieldSelectionState.access$setShowCursorHandle(this.b, false);
        this.b.updateTextToolbarState(TextToolbarState.None);
        return L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((l)object0), d0);
    }
}

