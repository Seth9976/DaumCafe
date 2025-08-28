package androidx.compose.foundation.text.input.internal.selection;

import U7.a;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.LongRef;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TextFieldSelectionState.detectSelectionHandleDragGestures.4 extends Lambda implements a {
    final Ref.LongRef $dragBeginPosition;
    final Ref.LongRef $dragTotalDistance;

    public TextFieldSelectionState.detectSelectionHandleDragGestures.4(Ref.LongRef ref$LongRef0, TextFieldSelectionState textFieldSelectionState0, Ref.LongRef ref$LongRef1) {
        this.$dragBeginPosition = ref$LongRef0;
        TextFieldSelectionState.this = textFieldSelectionState0;
        this.$dragTotalDistance = ref$LongRef1;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        TextFieldSelectionState.access$detectSelectionHandleDragGestures$onDragStop$5(this.$dragBeginPosition, TextFieldSelectionState.this, this.$dragTotalDistance);
    }
}

