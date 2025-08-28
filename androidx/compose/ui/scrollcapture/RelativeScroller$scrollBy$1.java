package androidx.compose.ui.scrollcapture;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.compose.ui.scrollcapture.RelativeScroller", f = "ComposeScrollCaptureCallback.android.kt", i = {0}, l = {306}, m = "scrollBy", n = {"this"}, s = {"L$0"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class RelativeScroller.scrollBy.1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public RelativeScroller.scrollBy.1(e e0, kotlin.coroutines.d d0) {
        e.this = e0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return e.access$scrollBy(e.this, 0.0f, this);
    }
}

