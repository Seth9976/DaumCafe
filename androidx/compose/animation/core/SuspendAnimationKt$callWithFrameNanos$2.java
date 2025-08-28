package androidx.compose.animation.core;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u0010\b\u001A\u00028\u0000\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\b\b\u0002\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u0004H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"R", "T", "Landroidx/compose/animation/core/m;", "V", "", "it", "invoke", "(J)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SuspendAnimationKt.callWithFrameNanos.2 extends Lambda implements l {
    final l $onFrame;

    public SuspendAnimationKt.callWithFrameNanos.2(l l0) {
        this.$onFrame = l0;
        super(1);
    }

    public final Object invoke(long v) {
        return this.$onFrame.invoke(v);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((Number)object0).longValue());
    }
}

