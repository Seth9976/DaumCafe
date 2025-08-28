package androidx.compose.foundation.text.input.internal.selection;

import U7.a;
import androidx.compose.foundation.text.Handle;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000E\n\u0000\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class TextFieldSelectionState.detectSelectionHandleDragGestures.6 extends Lambda implements a {
    final Handle $handle;

    public TextFieldSelectionState.detectSelectionHandleDragGestures.6(TextFieldSelectionState textFieldSelectionState0, Handle handle0) {
        TextFieldSelectionState.this = textFieldSelectionState0;
        this.$handle = handle0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final String invoke() {
        return "Selection Handle drag cancelled for draggingHandle: " + TextFieldSelectionState.this.getDraggingHandle() + " definedOn: " + this.$handle;
    }
}

