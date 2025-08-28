package androidx.compose.foundation.text.input.internal.selection;

import O.i;
import U7.l;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.selection.y;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.LongRef;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO/i;", "it", "Lkotlin/L;", "invoke-k-4lQ0M", "(J)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TextFieldSelectionState.detectSelectionHandleDragGestures.2 extends Lambda implements l {
    final Ref.LongRef $dragBeginPosition;
    final Ref.LongRef $dragTotalDistance;
    final Handle $handle;
    final boolean $isStartHandle;

    public TextFieldSelectionState.detectSelectionHandleDragGestures.2(Ref.LongRef ref$LongRef0, TextFieldSelectionState textFieldSelectionState0, boolean z, Handle handle0, Ref.LongRef ref$LongRef1) {
        this.$dragBeginPosition = ref$LongRef0;
        TextFieldSelectionState.this = textFieldSelectionState0;
        this.$isStartHandle = z;
        this.$handle = handle0;
        this.$dragTotalDistance = ref$LongRef1;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke-k-4lQ0M(((i)object0).unbox-impl());
        return L.INSTANCE;
    }

    public final void invoke-k-4lQ0M(long v) {
        this.$dragBeginPosition.element = y.getAdjustedCoordinates-k-4lQ0M(TextFieldSelectionState.access$getHandlePosition-tuRUvjQ(TextFieldSelectionState.this, this.$isStartHandle));
        TextFieldSelectionState.this.updateHandleDragging-Uv8p0NA(this.$handle, this.$dragBeginPosition.element);
        this.$dragTotalDistance.element = i.Companion.getZero-F1C5BW0();
        TextFieldSelectionState.access$setPreviousRawDragOffset$p(TextFieldSelectionState.this, -1);
    }
}

