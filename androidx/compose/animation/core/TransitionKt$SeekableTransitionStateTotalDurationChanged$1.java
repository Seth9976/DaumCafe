package androidx.compose.animation.core;

import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\n\u0010\u0001\u001A\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/core/SeekableTransitionState;", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/animation/core/SeekableTransitionState;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TransitionKt.SeekableTransitionStateTotalDurationChanged.1 extends Lambda implements l {
    public static final TransitionKt.SeekableTransitionStateTotalDurationChanged.1 INSTANCE;

    static {
        TransitionKt.SeekableTransitionStateTotalDurationChanged.1.INSTANCE = new TransitionKt.SeekableTransitionStateTotalDurationChanged.1();
    }

    public TransitionKt.SeekableTransitionStateTotalDurationChanged.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((SeekableTransitionState)object0));
        return L.INSTANCE;
    }

    public final void invoke(SeekableTransitionState seekableTransitionState0) {
        seekableTransitionState0.onTotalDurationChanged$animation_core_release();
    }
}

