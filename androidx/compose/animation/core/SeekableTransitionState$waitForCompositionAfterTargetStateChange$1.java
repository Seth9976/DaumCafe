package androidx.compose.animation.core;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.compose.animation.core.SeekableTransitionState", f = "Transition.kt", i = {0, 0, 1, 1}, l = {542, 0x88A}, m = "waitForCompositionAfterTargetStateChange", n = {"this", "expectedState", "this", "expectedState"}, s = {"L$0", "L$1", "L$0", "L$1"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class SeekableTransitionState.waitForCompositionAfterTargetStateChange.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;

    public SeekableTransitionState.waitForCompositionAfterTargetStateChange.1(SeekableTransitionState seekableTransitionState0, kotlin.coroutines.d d0) {
        SeekableTransitionState.this = seekableTransitionState0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return SeekableTransitionState.access$waitForCompositionAfterTargetStateChange(SeekableTransitionState.this, this);
    }
}

