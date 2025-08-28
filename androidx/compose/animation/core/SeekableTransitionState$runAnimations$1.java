package androidx.compose.animation.core;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.compose.animation.core.SeekableTransitionState", f = "Transition.kt", i = {0, 1}, l = {370, 373}, m = "runAnimations", n = {"this", "this"}, s = {"L$0", "L$0"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class SeekableTransitionState.runAnimations.1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public SeekableTransitionState.runAnimations.1(SeekableTransitionState seekableTransitionState0, kotlin.coroutines.d d0) {
        SeekableTransitionState.this = seekableTransitionState0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return SeekableTransitionState.access$runAnimations(SeekableTransitionState.this, this);
    }
}

