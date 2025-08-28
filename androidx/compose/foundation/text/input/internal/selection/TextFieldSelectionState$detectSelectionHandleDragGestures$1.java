package androidx.compose.foundation.text.input.internal.selection;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", f = "TextFieldSelectionState.kt", i = {0, 0, 0, 0}, l = {980}, m = "detectSelectionHandleDragGestures", n = {"this", "dragBeginPosition", "dragTotalDistance", "handle"}, s = {"L$0", "L$1", "L$2", "L$3"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class TextFieldSelectionState.detectSelectionHandleDragGestures.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    Object result;

    public TextFieldSelectionState.detectSelectionHandleDragGestures.1(TextFieldSelectionState textFieldSelectionState0, kotlin.coroutines.d d0) {
        TextFieldSelectionState.this = textFieldSelectionState0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return TextFieldSelectionState.access$detectSelectionHandleDragGestures(TextFieldSelectionState.this, null, false, this);
    }
}

