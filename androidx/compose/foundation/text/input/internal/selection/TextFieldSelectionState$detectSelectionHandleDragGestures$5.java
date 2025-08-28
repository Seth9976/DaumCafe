package androidx.compose.foundation.text.input.internal.selection;

import O.i;
import U7.p;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.input.l;
import androidx.compose.foundation.text.selection.t;
import androidx.compose.ui.input.pointer.y;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.h0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.LongRef;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/ui/input/pointer/y;", "<anonymous parameter 0>", "LO/i;", "delta", "Lkotlin/L;", "invoke-Uv8p0NA", "(Landroidx/compose/ui/input/pointer/y;J)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TextFieldSelectionState.detectSelectionHandleDragGestures.5 extends Lambda implements p {
    final Ref.LongRef $dragBeginPosition;
    final Ref.LongRef $dragTotalDistance;
    final Handle $handle;
    final boolean $isStartHandle;

    public TextFieldSelectionState.detectSelectionHandleDragGestures.5(Ref.LongRef ref$LongRef0, TextFieldSelectionState textFieldSelectionState0, Handle handle0, Ref.LongRef ref$LongRef1, boolean z) {
        this.$dragTotalDistance = ref$LongRef0;
        TextFieldSelectionState.this = textFieldSelectionState0;
        this.$handle = handle0;
        this.$dragBeginPosition = ref$LongRef1;
        this.$isStartHandle = z;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke-Uv8p0NA(((y)object0), ((i)object1).unbox-impl());
        return L.INSTANCE;
    }

    public final void invoke-Uv8p0NA(y y0, long v) {
        this.$dragTotalDistance.element = i.plus-MK-Hz9U(this.$dragTotalDistance.element, v);
        a0 a00 = TextFieldSelectionState.access$getTextLayoutState$p(TextFieldSelectionState.this).getLayoutResult();
        if(a00 == null) {
            return;
        }
        TextFieldSelectionState.this.updateHandleDragging-Uv8p0NA(this.$handle, i.plus-MK-Hz9U(this.$dragBeginPosition.element, this.$dragTotalDistance.element));
        int v1 = this.$isStartHandle ? a00.getOffsetForPosition-k-4lQ0M(TextFieldSelectionState.this.getHandleDragPosition-F1C5BW0()) : h0.getStart-impl(TextFieldSelectionState.access$getTextFieldState$p(TextFieldSelectionState.this).getVisualText().getSelection-d9O1mEE());
        int v2 = this.$isStartHandle ? h0.getEnd-impl(TextFieldSelectionState.access$getTextFieldState$p(TextFieldSelectionState.this).getVisualText().getSelection-d9O1mEE()) : a00.getOffsetForPosition-k-4lQ0M(TextFieldSelectionState.this.getHandleDragPosition-F1C5BW0());
        long v3 = TextFieldSelectionState.access$getTextFieldState$p(TextFieldSelectionState.this).getVisualText().getSelection-d9O1mEE();
        l l0 = TextFieldSelectionState.access$getTextFieldState$p(TextFieldSelectionState.this).getVisualText();
        long v4 = TextFieldSelectionState.this.f(l0, v1, v2, this.$isStartHandle, t.Companion.getCharacterWithWordAccelerate(), false, false);
        if(h0.getCollapsed-impl(v3) || !h0.getCollapsed-impl(v4)) {
            TextFieldSelectionState.access$getTextFieldState$p(TextFieldSelectionState.this).selectCharsIn-5zc-tL8(v4);
        }
    }
}

