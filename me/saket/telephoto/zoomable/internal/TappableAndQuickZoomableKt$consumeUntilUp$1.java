package me.saket.telephoto.zoomable.internal;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "me.saket.telephoto.zoomable.internal.TappableAndQuickZoomableKt", f = "tappableAndQuickZoomable.kt", i = {0}, l = {0xDF}, m = "consumeUntilUp", n = {"$this$consumeUntilUp"}, s = {"L$0"})
@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class TappableAndQuickZoomableKt.consumeUntilUp.1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public TappableAndQuickZoomableKt.consumeUntilUp.1(kotlin.coroutines.d d0) {
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return TappableAndQuickZoomableKt.access$consumeUntilUp(null, this);
    }
}

