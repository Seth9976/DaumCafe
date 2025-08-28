package androidx.compose.animation.core;

import U7.l;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.ui.platform.I0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

public abstract class InfiniteAnimationPolicyKt {
    public static final Object withInfiniteAnimationFrameMillis(l l0, d d0) {
        return InfiniteAnimationPolicyKt.withInfiniteAnimationFrameNanos(new l(l0) {
            final l $onFrame;

            {
                this.$onFrame = l0;
                super(1);
            }

            public final Object invoke(long v) {
                return this.$onFrame.invoke(((long)(v / 1000000L)));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).longValue());
            }
        }, d0);
    }

    public static final Object withInfiniteAnimationFrameNanos(l l0, d d0) {
        if(d0.getContext().get(I0.Key) != null) {
            throw new ClassCastException();
        }
        return MonotonicFrameClockKt.withFrameNanos(l0, d0);

        @O7.d(c = "androidx.compose.animation.core.InfiniteAnimationPolicyKt$withInfiniteAnimationFrameNanos$2", f = "InfiniteAnimationPolicy.kt", i = {}, l = {0x1F}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001A\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\u008A@"}, d2 = {"<anonymous>", "R"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.core.InfiniteAnimationPolicyKt.withInfiniteAnimationFrameNanos.2 extends SuspendLambda implements l {
            final l $onFrame;
            int label;

            public androidx.compose.animation.core.InfiniteAnimationPolicyKt.withInfiniteAnimationFrameNanos.2(l l0, d d0) {
                this.$onFrame = l0;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                return new androidx.compose.animation.core.InfiniteAnimationPolicyKt.withInfiniteAnimationFrameNanos.2(this.$onFrame, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Object invoke(d d0) {
                return ((androidx.compose.animation.core.InfiniteAnimationPolicyKt.withInfiniteAnimationFrameNanos.2)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = MonotonicFrameClockKt.withFrameNanos(this.$onFrame, this);
                        return object0 == object1 ? object1 : object0;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return object0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }

    }
}

