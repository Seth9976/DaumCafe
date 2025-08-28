package androidx.compose.foundation.text.input.internal.selection;

import U7.a;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.LongRef;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TextFieldSelectionState.detectCursorHandleDragGestures.3 extends Lambda implements a {
    final Ref.LongRef $cursorDragDelta;
    final Ref.LongRef $cursorDragStart;

    public TextFieldSelectionState.detectCursorHandleDragGestures.3(Ref.LongRef ref$LongRef0, Ref.LongRef ref$LongRef1, TextFieldSelectionState textFieldSelectionState0) {
        this.$cursorDragStart = ref$LongRef0;
        this.$cursorDragDelta = ref$LongRef1;
        TextFieldSelectionState.this = textFieldSelectionState0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        TextFieldSelectionState.access$detectCursorHandleDragGestures$onDragStop(this.$cursorDragStart, this.$cursorDragDelta, TextFieldSelectionState.this);
    }
}

