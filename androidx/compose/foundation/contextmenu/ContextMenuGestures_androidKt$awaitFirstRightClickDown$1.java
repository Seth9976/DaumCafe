package androidx.compose.foundation.contextmenu;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.compose.foundation.contextmenu.ContextMenuGestures_androidKt", f = "ContextMenuGestures.android.kt", i = {0}, l = {66}, m = "awaitFirstRightClickDown", n = {"$this$awaitFirstRightClickDown"}, s = {"L$0"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class ContextMenuGestures_androidKt.awaitFirstRightClickDown.1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public ContextMenuGestures_androidKt.awaitFirstRightClickDown.1(kotlin.coroutines.d d0) {
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return ContextMenuGestures_androidKt.access$awaitFirstRightClickDown(null, this);
    }
}

