package androidx.compose.foundation.gestures;

import O.i;
import O7.d;
import U7.l;
import U7.p;
import androidx.compose.animation.core.H0;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.animation.core.e;
import androidx.compose.animation.core.g;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref.LongRef;
import kotlin.r;

@d(c = "androidx.compose.foundation.gestures.TransformableStateKt$animatePanBy$2", f = "TransformableState.kt", i = {}, l = {0xB6}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/c0;", "Lkotlin/L;", "<anonymous>", "(Landroidx/compose/foundation/gestures/c0;)V"}, k = 3, mv = {1, 8, 0})
final class TransformableStateKt.animatePanBy.2 extends SuspendLambda implements p {
    final e $animationSpec;
    final long $offset;
    final Ref.LongRef $previous;
    private Object L$0;
    int label;

    public TransformableStateKt.animatePanBy.2(Ref.LongRef ref$LongRef0, long v, e e0, kotlin.coroutines.d d0) {
        this.$previous = ref$LongRef0;
        this.$offset = v;
        this.$animationSpec = e0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new TransformableStateKt.animatePanBy.2(this.$previous, this.$offset, this.$animationSpec, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(c0 c00, kotlin.coroutines.d d0) {
        return ((TransformableStateKt.animatePanBy.2)this.create(c00, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((c0)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                c0 c00 = (c0)this.L$0;
                i i0 = i.box-impl(this.$previous.element);
                g g0 = new g(H0.getVectorConverter(i.Companion), i0, null, 0L, 0L, false, 60, null);
                i i1 = i.box-impl(this.$offset);
                androidx.compose.foundation.gestures.TransformableStateKt.animatePanBy.2.1 transformableStateKt$animatePanBy$2$10 = new l(c00) {
                    final c0 $$this$transform;
                    final Ref.LongRef $previous;

                    {
                        this.$previous = ref$LongRef0;
                        this.$$this$transform = c00;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.animation.core.d)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.core.d d0) {
                        long v = i.minus-MK-Hz9U(((i)d0.getValue()).unbox-impl(), this.$previous.element);
                        c0.transformBy-d-4ec7I$default(this.$$this$transform, 0.0f, v, 0.0f, 5, null);
                        this.$previous.element = ((i)d0.getValue()).unbox-impl();
                    }
                };
                this.label = 1;
                return SuspendAnimationKt.animateTo$default(g0, i1, this.$animationSpec, false, transformableStateKt$animatePanBy$2$10, this, 4, null) == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

