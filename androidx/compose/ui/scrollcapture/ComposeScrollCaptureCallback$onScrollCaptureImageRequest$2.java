package androidx.compose.ui.scrollcapture;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback", f = "ComposeScrollCaptureCallback.android.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {0x81, 0x84}, m = "onScrollCaptureImageRequest", n = {"this", "session", "captureArea", "targetMin", "targetMax", "this", "session", "captureArea", "targetMin", "targetMax"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class ComposeScrollCaptureCallback.onScrollCaptureImageRequest.2 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;

    public ComposeScrollCaptureCallback.onScrollCaptureImageRequest.2(ComposeScrollCaptureCallback composeScrollCaptureCallback0, kotlin.coroutines.d d0) {
        ComposeScrollCaptureCallback.this = composeScrollCaptureCallback0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return ComposeScrollCaptureCallback.access$onScrollCaptureImageRequest(ComposeScrollCaptureCallback.this, null, null, this);
    }
}

