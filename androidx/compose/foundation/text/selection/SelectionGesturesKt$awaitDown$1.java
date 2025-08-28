package androidx.compose.foundation.text.selection;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", f = "SelectionGestures.kt", i = {0}, l = {425}, m = "awaitDown", n = {"$this$awaitDown"}, s = {"L$0"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class SelectionGesturesKt.awaitDown.1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public SelectionGesturesKt.awaitDown.1(kotlin.coroutines.d d0) {
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return SelectionGesturesKt.access$awaitDown(null, this);
    }
}

