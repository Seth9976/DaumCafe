package androidx.compose.foundation.text.input.internal.selection;

import O.i;
import R.a;
import R.c;
import R.d;
import U7.p;
import androidx.compose.foundation.text.Handle;
import androidx.compose.ui.input.pointer.y;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.LongRef;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/ui/input/pointer/y;", "change", "LO/i;", "dragAmount", "Lkotlin/L;", "invoke-Uv8p0NA", "(Landroidx/compose/ui/input/pointer/y;J)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TextFieldSelectionState.detectCursorHandleDragGestures.5 extends Lambda implements p {
    final Ref.LongRef $cursorDragDelta;
    final Ref.LongRef $cursorDragStart;

    public TextFieldSelectionState.detectCursorHandleDragGestures.5(Ref.LongRef ref$LongRef0, TextFieldSelectionState textFieldSelectionState0, Ref.LongRef ref$LongRef1) {
        this.$cursorDragDelta = ref$LongRef0;
        TextFieldSelectionState.this = textFieldSelectionState0;
        this.$cursorDragStart = ref$LongRef1;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke-Uv8p0NA(((y)object0), ((i)object1).unbox-impl());
        return L.INSTANCE;
    }

    public final void invoke-Uv8p0NA(y y0, long v) {
        this.$cursorDragDelta.element = i.plus-MK-Hz9U(this.$cursorDragDelta.element, v);
        TextFieldSelectionState.this.updateHandleDragging-Uv8p0NA(Handle.Cursor, i.plus-MK-Hz9U(this.$cursorDragStart.element, this.$cursorDragDelta.element));
        long v1 = TextFieldSelectionState.this.getHandleDragPosition-F1C5BW0();
        if(TextFieldSelectionState.access$placeCursorAtNearestOffset-k-4lQ0M(TextFieldSelectionState.this, v1)) {
            y0.consume();
            a a0 = TextFieldSelectionState.access$getHapticFeedBack$p(TextFieldSelectionState.this);
            if(a0 != null) {
                ((d)a0).performHapticFeedback-CdsT49E(c.Companion.getTextHandleMove-5zf0vsI());
            }
        }
    }
}

