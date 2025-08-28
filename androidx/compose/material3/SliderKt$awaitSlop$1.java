package androidx.compose.material3;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.compose.material3.SliderKt", f = "Slider.kt", i = {0}, l = {0x592}, m = "awaitSlop-8vUncbI", n = {"initialDelta"}, s = {"L$0"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class SliderKt.awaitSlop.1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public SliderKt.awaitSlop.1(kotlin.coroutines.d d0) {
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return SliderKt.access$awaitSlop-8vUncbI(null, 0L, 0, this);
    }
}

