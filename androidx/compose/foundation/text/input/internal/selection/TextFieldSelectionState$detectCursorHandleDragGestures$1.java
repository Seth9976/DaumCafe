package androidx.compose.foundation.text.input.internal.selection;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", f = "TextFieldSelectionState.kt", i = {0, 0, 0}, l = {614}, m = "detectCursorHandleDragGestures", n = {"this", "cursorDragStart", "cursorDragDelta"}, s = {"L$0", "L$1", "L$2"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class TextFieldSelectionState.detectCursorHandleDragGestures.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;

    public TextFieldSelectionState.detectCursorHandleDragGestures.1(TextFieldSelectionState textFieldSelectionState0, kotlin.coroutines.d d0) {
        TextFieldSelectionState.this = textFieldSelectionState0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return TextFieldSelectionState.access$detectCursorHandleDragGestures(TextFieldSelectionState.this, null, this);
    }
}

